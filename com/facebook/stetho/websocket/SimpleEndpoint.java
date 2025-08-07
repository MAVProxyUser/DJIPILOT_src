package com.facebook.stetho.websocket;

public interface SimpleEndpoint {
    void onClose(SimpleSession arg1, int arg2, String arg3);

    void onError(SimpleSession arg1, Throwable arg2);

    void onMessage(SimpleSession arg1, String arg2);

    void onMessage(SimpleSession arg1, byte[] arg2, int arg3);

    void onOpen(SimpleSession arg1);
}

