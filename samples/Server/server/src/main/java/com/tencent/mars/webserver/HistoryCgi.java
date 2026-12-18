package com.tencent.mars.webserver;

import com.tencent.mars.logicserver.AuthService;
import com.tencent.mars.logicserver.HistoryStore;
import com.tencent.mars.sample.chat.proto.Chat;
import com.tencent.mars.utils.LogUtils;

import org.apache.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;

/**
 * Pull stored messages after a given id, so a reinstalled app can restore its chat records.
 */
@Path("/mars/history")
public class HistoryCgi {

    Logger logger = Logger.getLogger(HistoryCgi.class.getName());

    @POST()
    @Consumes("application/octet-stream")
    @Produces("application/octet-stream")
    public Response history(InputStream is) {
        try {
            final Chat.HistoryRequest request = Chat.HistoryRequest.parseFrom(is);
            final Chat.HistoryResponse.Builder builder = Chat.HistoryResponse.newBuilder();

            String user = AuthService.getInstance().userOf(request.getAccessToken());
            if (user == null) {
                builder.setErrCode(Chat.SendMessageResponse.Error.ERR_AUTH_VALUE);
            } else {
                HistoryStore.Page page = HistoryStore.getInstance()
                        .query(request.getTopic(), request.getAfterId(), request.getLimit());
                for (HistoryStore.Entry e : page.entries) {
                    builder.addList(Chat.HistoryMessage.newBuilder()
                            .setId(e.id).setTopic(e.topic).setFrom(e.from).setText(e.text).setTime(e.time));
                }
                builder.setErrCode(0).setHasMore(page.hasMore);
                logger.info(LogUtils.format("history user=%s topic=%s after=%d -> %d messages, more=%b",
                        user, request.getTopic(), request.getAfterId(), page.entries.size(), page.hasMore));
            }

            final Chat.HistoryResponse response = builder.build();
            final StreamingOutput stream = new StreamingOutput() {
                public void write(OutputStream os) throws IOException {
                    response.writeTo(os);
                }
            };
            return Response.ok(stream).build();

        } catch (Exception e) {
            logger.info(LogUtils.format("%s", e));
        }

        return null;
    }
}
