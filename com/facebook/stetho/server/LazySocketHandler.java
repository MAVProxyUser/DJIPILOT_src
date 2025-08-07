package com.facebook.stetho.server;

import android.net.LocalSocket;
import java.io.IOException;

public class LazySocketHandler implements SocketHandler {
    private SocketHandler mSocketHandler;
    private final SocketHandlerFactory mSocketHandlerFactory;

    public LazySocketHandler(SocketHandlerFactory socketHandlerFactory0) {
    }

    private SocketHandler getSocketHandler() {
    }

    @Override  // com.facebook.stetho.server.SocketHandler
    public void onAccepted(LocalSocket localSocket0) throws IOException {
    }
}

