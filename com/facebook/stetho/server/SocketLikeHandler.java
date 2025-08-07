package com.facebook.stetho.server;

import java.io.IOException;

public interface SocketLikeHandler {
    void onAccepted(SocketLike arg1) throws IOException;
}

