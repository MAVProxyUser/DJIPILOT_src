package com.facebook.stetho.websocket;

import java.io.BufferedOutputStream;
import java.io.OutputStream;

class WriteHandler {
    private final BufferedOutputStream mBufferedOutput;

    public WriteHandler(OutputStream outputStream0) {
        this.mBufferedOutput = new BufferedOutputStream(outputStream0, 0x400);
    }

    public void write(Frame frame0, WriteCallback writeCallback0) {
    }
}

