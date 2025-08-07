package com.facebook.stetho.websocket;

public interface SimpleSession {
    void close(int arg1, String arg2);

    boolean isOpen();

    void sendBinary(byte[] arg1);

    void sendText(String arg1);
}

