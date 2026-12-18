package com.tencent.mars.webserver;

import com.tencent.mars.logicserver.AuthService;
import com.tencent.mars.sample.chat.proto.Auth;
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
 * Login. An unknown user is registered by its first login; the response carries an access token.
 */
@Path("/mars/auth")
public class AuthCgi {

    Logger logger = Logger.getLogger(AuthCgi.class.getName());

    @POST()
    @Consumes("application/octet-stream")
    @Produces("application/octet-stream")
    public Response auth(InputStream is) {
        try {
            final Auth.AuthRequest request = Auth.AuthRequest.parseFrom(is);
            final AuthService.Result result = AuthService.getInstance().login(request.getUser(), request.getPassword());

            // The password is never logged.
            logger.info(LogUtils.format("auth user=%s, code=%d", request.getUser(), result.code));

            Auth.AuthResponse.Builder builder = Auth.AuthResponse.newBuilder()
                    .setErrCode(result.code)
                    .setErrMsg(result.message)
                    .setRegistered(result.registered);
            if (result.token != null) {
                builder.setAccessToken(result.token);
            }
            final Auth.AuthResponse response = builder.build();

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
