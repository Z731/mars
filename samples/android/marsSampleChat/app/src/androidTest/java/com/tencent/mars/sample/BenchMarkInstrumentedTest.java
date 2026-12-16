package com.tencent.mars.sample;

import android.support.test.filters.LargeTest;
import android.support.test.runner.AndroidJUnit4;
import android.util.Log;

import com.tencent.mars.sample.proto.Main;
import com.tencent.mars.sample.wrapper.remote.MarsServiceProxy;
import com.tencent.mars.sample.wrapper.remote.NanoMarsTaskWrapper;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Ports samples/benchmark/BenchMarkTest.java to the local protobuf-lite sample and server.
 * Mars resolves marsopen.cn to 127.0.0.1 (debug IP); OkHttp reaches the same server via adb reverse.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class BenchMarkInstrumentedTest {

    private static final String TAG = "Mars.Sample.BenchMark";
    private static final String MARS_HOST = "marsopen.cn";
    private static final String CGI_PATH = "/mars/hello2";
    private static final String HTTP_URL = "http://127.0.0.1:8080" + CGI_PATH;
    private static final int TARGET_SUCCESS = 500;
    private static final int MAX_ATTEMPTS = 1000;

    private final CountDownLatch marsDone = new CountDownLatch(1);
    private volatile long marsStart;
    private volatile long marsTaskTime;
    private volatile long marsCount;
    private volatile long marsSuccess;
    private volatile long marsSuccessTime;

    private class HelloTaskWrapper
            extends NanoMarsTaskWrapper<Main.HelloRequest.Builder, Main.HelloResponse.Builder> {

        HelloTaskWrapper() {
            super(Main.HelloRequest.newBuilder(), Main.HelloResponse.newBuilder());
            request.setUser("mars");
            request.setText(Long.toString(marsCount));

            setLongChannelSupport(false);
            setShortChannelSupport(true);
        }

        @Override
        public void onPreEncode(Main.HelloRequest.Builder req) {
        }

        @Override
        public void onPostDecode(Main.HelloResponse.Builder resp) {
        }

        @Override
        public void onTaskEnd(int errType, int errCode) {
            long now = System.currentTimeMillis();
            marsCount++;

            if (errType == 0 && errCode == 0 && response.getRetcode() == 0) {
                marsSuccess++;
                marsSuccessTime += now - marsTaskTime;
            } else {
                Log.e(TAG, "mars fail cost:" + (now - marsTaskTime) + ", errType:" + errType
                        + ", errCode:" + errCode + ", count:" + marsCount);
            }

            if (marsSuccess > 0 && marsSuccess % 50 == 0) {
                Log.e(TAG, "mars total:" + (now - marsStart) + ", avg:" + marsSuccessTime / (double) marsSuccess
                        + ", rate:" + marsSuccess / (double) marsCount + ", count:" + marsCount
                        + ", task suc:" + marsSuccess);
            }

            if (marsSuccess < TARGET_SUCCESS && marsCount < MAX_ATTEMPTS) {
                sendMarsTask();
            } else {
                Log.e(TAG, "final mars total:" + (now - marsStart) + ", avg:"
                        + (marsSuccess == 0 ? 0 : marsSuccessTime / (double) marsSuccess)
                        + ", rate:" + marsSuccess / (double) marsCount + ", count:" + marsCount
                        + ", suc:" + marsSuccess);
                marsDone.countDown();
            }
        }
    }

    private void sendMarsTask() {
        HelloTaskWrapper task = new HelloTaskWrapper();
        marsTaskTime = System.currentTimeMillis();
        MarsServiceProxy.send(task.setHttpRequest(MARS_HOST, CGI_PATH).setCmdID(8));
    }

    @Test
    public void marsShortLinkBenchmark() throws Exception {
        Log.i(TAG, "start mars");
        marsStart = marsTaskTime = System.currentTimeMillis();
        sendMarsTask();

        assertTrue("Mars benchmark did not finish", marsDone.await(5, TimeUnit.MINUTES));
        assertEquals(TARGET_SUCCESS, marsSuccess);
    }

    @Test
    public void okHttpBenchmark() throws Exception {
        Log.i(TAG, "start okhttp");
        OkHttpClient client = new OkHttpClient();
        long start = System.currentTimeMillis();
        long count = 0;
        long success = 0;
        long successTime = 0;

        while (success < TARGET_SUCCESS && count < MAX_ATTEMPTS) {
            count++;
            byte[] body = Main.HelloRequest.newBuilder()
                    .setUser("okhttp")
                    .setText(Long.toString(count))
                    .build()
                    .toByteArray();
            Request request = new Request.Builder()
                    .url(HTTP_URL)
                    .addHeader("Cache-Control", "no-cache")
                    .addHeader("Connection", "close")
                    .addHeader("Accept", "*/*")
                    .post(RequestBody.create(MediaType.parse("application/octet-stream"), body))
                    .build();

            long taskTime = System.currentTimeMillis();
            try {
                Response response = client.newCall(request).execute();
                try {
                    Main.HelloResponse resp = Main.HelloResponse.parseFrom(response.body().bytes());
                    if (response.isSuccessful() && resp.getRetcode() == 0) {
                        success++;
                        successTime += System.currentTimeMillis() - taskTime;
                    }
                } finally {
                    response.close();
                }
            } catch (Exception e) {
                Log.e(TAG, "http fail cost:" + (System.currentTimeMillis() - taskTime) + ", count:" + count, e);
            }

            if (success > 0 && success % 50 == 0 && successTime > 0) {
                Log.e(TAG, "http total:" + (System.currentTimeMillis() - start) + ", avg:"
                        + successTime / (double) success + ", rate:" + success / (double) count
                        + ", count:" + count + ", suc count:" + success);
            }
        }

        Log.e(TAG, "final http total:" + (System.currentTimeMillis() - start) + ", avg:"
                + (success == 0 ? 0 : successTime / (double) success) + ", rate:" + success / (double) count
                + ", count:" + count + ", suc:" + success);
        assertEquals(TARGET_SUCCESS, success);
    }
}
