package com.tencent.mars.webserver;

import com.tencent.mars.logicserver.AuthService;
import com.tencent.mars.logicserver.TopicCatalog;
import com.tencent.mars.sample.chat.proto.Topic;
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
 * Validates join/leave requests. The subscription itself belongs to a long-link connection, so the
 * Netty proxy applies it after this interface answers OK.
 */
@Path("/mars")
public class TopicCgi {

    Logger logger = Logger.getLogger(TopicCgi.class.getName());

    @POST()
    @Path("/jointopic")
    @Consumes("application/octet-stream")
    @Produces("application/octet-stream")
    public Response join(InputStream is) {
        return validate(is, "join");
    }

    @POST()
    @Path("/lefttopic")
    @Consumes("application/octet-stream")
    @Produces("application/octet-stream")
    public Response left(InputStream is) {
        return validate(is, "leave");
    }

    private Response validate(InputStream is, String action) {
        try {
            final Topic.TopicRequest request = Topic.TopicRequest.parseFrom(is);

            int code = Topic.TopicResponse.Error.ERR_OK_VALUE;
            String message = "ok";

            String user = AuthService.getInstance().userOf(request.getAccessToken());
            if (user == null) {
                code = Topic.TopicResponse.Error.ERR_AUTH_VALUE;
                message = "login required";
            } else if (!isKnownTopic(request.getTopic())) {
                code = Topic.TopicResponse.Error.ERR_NO_TOPIC_VALUE;
                message = "no such topic: " + request.getTopic();
            } else {
                message = user + " " + action + " " + request.getTopic();
            }

            logger.info(LogUtils.format("%s topic=%s, code=%d", action, request.getTopic(), code));

            final Topic.TopicResponse response = Topic.TopicResponse.newBuilder()
                    .setErrCode(code)
                    .setErrMsg(message)
                    .build();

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

    private static boolean isKnownTopic(String id) {
        for (TopicCatalog.Topic topic : TopicCatalog.all()) {
            if (topic.id.equals(id)) {
                return true;
            }
        }
        return false;
    }
}
