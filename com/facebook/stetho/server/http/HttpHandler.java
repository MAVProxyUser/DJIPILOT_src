package com.facebook.stetho.server.http;

import com.facebook.stetho.server.SocketLike;
import java.io.IOException;

public interface HttpHandler {
    boolean handleRequest(SocketLike arg1, LightHttpRequest arg2, LightHttpResponse arg3) throws IOException;
}

