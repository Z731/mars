package com.tencent.mars.sample;

import android.support.test.runner.AndroidJUnit4;

import com.tencent.mars.stn.StnLogic;

import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class StnJniCompatibilityTest {
    private void verifyCallback(final boolean sequenceAware) throws Exception {
        Class<?> callbackType = sequenceAware ? StnLogic.ISequenceCallBack.class : StnLogic.ICallBack.class;
        StnLogic.ICallBack callback = (StnLogic.ICallBack) Proxy.newProxyInstance(
                callbackType.getClassLoader(), new Class<?>[]{callbackType}, new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) {
                        if ("req2Buf".equals(method.getName())) {
                            assertEquals(sequenceAware ? 7 : 6, args.length);
                            if (sequenceAware) {
                                assertEquals(123, args[6]);
                            }
                            return true;
                        }
                        if ("buf2Resp".equals(method.getName())) {
                            assertEquals(sequenceAware ? 6 : 5, args.length);
                            if (sequenceAware) {
                                ((int[]) args[5])[0] = 456;
                            }
                            return 7;
                        }
                        throw new AssertionError(method.getName());
                    }
                });
        StnLogic.setCallBack(callback);
        try {
            Method encode = StnLogic.class.getDeclaredMethod("req2Buf", int.class, Object.class,
                    ByteArrayOutputStream.class, int[].class, int.class, String.class, int.class);
            Method decode = StnLogic.class.getDeclaredMethod("buf2Resp", int.class, Object.class,
                    byte[].class, int[].class, int.class, int[].class);
            encode.setAccessible(true);
            decode.setAccessible(true);
            int[] sequence = {0};
            assertTrue((Boolean) encode.invoke(null, 1, null, new ByteArrayOutputStream(), new int[1], 1, "host", 123));
            assertEquals(7, decode.invoke(null, 1, null, new byte[0], new int[1], 1, sequence));
            assertEquals(sequenceAware ? 456 : 0, sequence[0]);
        } finally {
            StnLogic.setCallBack(null);
        }
    }

    @Test
    public void legacyCallbackRemainsSupported() throws Exception {
        verifyCallback(false);
    }

    @Test
    public void sequenceCallbackReceivesSequenceIds() throws Exception {
        verifyCallback(true);
    }
}
