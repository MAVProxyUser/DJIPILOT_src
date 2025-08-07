package com.facebook.stetho.inspector.network;

import java.io.IOException;

public class DefaultResponseHandler implements ResponseHandler {
    private int mBytesRead;
    private int mDecodedBytesRead;
    private final NetworkEventReporter mEventReporter;
    private final String mRequestId;

    public DefaultResponseHandler(NetworkEventReporter networkEventReporter0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.network.ResponseHandler
    public void onEOF() {
    }

    @Override  // com.facebook.stetho.inspector.network.ResponseHandler
    public void onError(IOException iOException0) {
    }

    @Override  // com.facebook.stetho.inspector.network.ResponseHandler
    public void onRead(int v) {
    }

    @Override  // com.facebook.stetho.inspector.network.ResponseHandler
    public void onReadDecoded(int v) {
    }

    private void reportDataReceived() {
    }
}

