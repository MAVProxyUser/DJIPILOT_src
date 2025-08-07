package com.facebook.stetho.websocket;

import com.facebook.stetho.server.SocketLike;
import com.facebook.stetho.server.http.HttpHandler;
import com.facebook.stetho.server.http.LightHttpBody;
import com.facebook.stetho.server.http.LightHttpMessage;
import com.facebook.stetho.server.http.LightHttpRequest;
import com.facebook.stetho.server.http.LightHttpResponse;
import java.io.IOException;

public class WebSocketHandler implements HttpHandler {
    private static final String HEADER_CONNECTION;
    private static final String HEADER_CONNECTION_UPGRADE;
    private static final String HEADER_SEC_WEBSOCKET_ACCEPT;
    private static final String HEADER_SEC_WEBSOCKET_KEY;
    private static final String HEADER_SEC_WEBSOCKET_PROTOCOL;
    private static final String HEADER_SEC_WEBSOCKET_VERSION;
    private static final String HEADER_SEC_WEBSOCKET_VERSION_13;
    private static final String HEADER_UPGRADE;
    private static final String HEADER_UPGRADE_WEBSOCKET;
    private static final String SERVER_KEY_GUID;
    private final SimpleEndpoint mEndpoint;

    public WebSocketHandler(SimpleEndpoint simpleEndpoint0) {
    }

    private void doUpgrade(SocketLike socketLike0, LightHttpRequest lightHttpRequest0, LightHttpResponse lightHttpResponse0) throws IOException {
    }

    private static String generateServerKey(String s) {
    }

    private static String getFirstHeaderValue(LightHttpMessage lightHttpMessage0, String s) {
    }

    @Override  // com.facebook.stetho.server.http.HttpHandler
    public boolean handleRequest(SocketLike socketLike0, LightHttpRequest lightHttpRequest0, LightHttpResponse lightHttpResponse0) throws IOException {
        if(!WebSocketHandler.isSupportableUpgradeRequest(lightHttpRequest0)) {
            lightHttpResponse0.code = 501;
            lightHttpResponse0.reasonPhrase = "Not Implemented";
            lightHttpResponse0.body = LightHttpBody.create("Not a supported WebSocket upgrade request\n", "text/plain");
            return true;
        }
        this.doUpgrade(socketLike0, lightHttpRequest0, lightHttpResponse0);
        return false;
    }

    private static boolean isSupportableUpgradeRequest(LightHttpRequest lightHttpRequest0) {
    }
}

