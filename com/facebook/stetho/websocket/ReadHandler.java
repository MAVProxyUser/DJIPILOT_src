package com.facebook.stetho.websocket;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

class ReadHandler {
    private final BufferedInputStream mBufferedInput;
    private final ByteArrayOutputStream mCurrentPayload;
    private final SimpleEndpoint mEndpoint;

    public ReadHandler(InputStream inputStream0, SimpleEndpoint simpleEndpoint0) {
    }

    public void readLoop(ReadCallback readCallback0) throws IOException {
    }
}

