package com.facebook.stetho.dumpapp;

import com.facebook.stetho.server.SocketLike;
import com.facebook.stetho.server.SocketLikeHandler;
import com.facebook.stetho.server.http.HttpHandler;
import com.facebook.stetho.server.http.LightHttpRequest;
import com.facebook.stetho.server.http.LightHttpResponse;
import com.facebook.stetho.server.http.LightHttpServer;
import java.io.IOException;

public class DumpappHttpSocketLikeHandler implements SocketLikeHandler {
    static class DumpappLegacyHttpHandler implements HttpHandler {
        private static final String CONTENT_TYPE;
        private static final String QUERY_PARAM_ARGV;
        private static final String RESPONSE_HEADER_ALLOW_ORIGIN;
        private final Dumper mDumper;

        public DumpappLegacyHttpHandler(Dumper dumper0) {
        }

        @Override  // com.facebook.stetho.server.http.HttpHandler
        public boolean handleRequest(SocketLike socketLike0, LightHttpRequest lightHttpRequest0, LightHttpResponse lightHttpResponse0) throws IOException {
        }
    }

    private final LightHttpServer mServer;

    public DumpappHttpSocketLikeHandler(Dumper dumper0) {
    }

    @Override  // com.facebook.stetho.server.SocketLikeHandler
    public void onAccepted(SocketLike socketLike0) throws IOException {
    }
}

