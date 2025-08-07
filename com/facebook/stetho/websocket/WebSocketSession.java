package com.facebook.stetho.websocket;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;

class WebSocketSession implements SimpleSession {
    private final SimpleEndpoint mEndpoint;
    private final WriteCallback mErrorForwardingWriteCallback;
    private AtomicBoolean mIsOpen;
    private final ReadCallback mReadCallback;
    private final ReadHandler mReadHandler;
    private volatile boolean mSentClose;
    private final WriteHandler mWriteHandler;

    public WebSocketSession(InputStream inputStream0, OutputStream outputStream0, SimpleEndpoint simpleEndpoint0) {
        this.mIsOpen = new AtomicBoolean(false);
        this.mReadCallback = new ReadCallback() {
            private void handleBinaryFrame(byte[] arr_b, int v) {
            }

            private void handleClose(byte[] arr_b, int v) {
            }

            private void handlePing(byte[] arr_b, int v) {
            }

            private void handlePong(byte[] arr_b, int v) {
            }

            private void handleTextFrame(byte[] arr_b, int v) {
            }

            @Override  // com.facebook.stetho.websocket.ReadCallback
            public void onCompleteFrame(byte b, byte[] arr_b, int v) {
            }
        };
        this.mErrorForwardingWriteCallback = new WriteCallback() {
            @Override  // com.facebook.stetho.websocket.WriteCallback
            public void onFailure(IOException iOException0) {
            }

            @Override  // com.facebook.stetho.websocket.WriteCallback
            public void onSuccess() {
            }
        };
        this.mReadHandler = new ReadHandler(inputStream0, simpleEndpoint0);
        this.mWriteHandler = new WriteHandler(outputStream0);
        this.mEndpoint = simpleEndpoint0;
    }

    static void access$000(WebSocketSession webSocketSession0, IOException iOException0) {
    }

    static boolean access$100(WebSocketSession webSocketSession0) {
    }

    static void access$200(WebSocketSession webSocketSession0, int v, String s) {
        webSocketSession0.sendClose(v, s);
    }

    static void access$300(WebSocketSession webSocketSession0, Frame frame0) {
    }

    static SimpleEndpoint access$400(WebSocketSession webSocketSession0) {
        return webSocketSession0.mEndpoint;
    }

    @Override  // com.facebook.stetho.websocket.SimpleSession
    public void close(int v, String s) {
    }

    private void doWrite(Frame frame0) {
    }

    public void handle() throws IOException {
    }

    @Override  // com.facebook.stetho.websocket.SimpleSession
    public boolean isOpen() {
        return this.mIsOpen.get();
    }

    void markAndSignalClosed(int v, String s) {
    }

    void markAndSignalOpen() {
    }

    void markSentClose() {
    }

    @Override  // com.facebook.stetho.websocket.SimpleSession
    public void sendBinary(byte[] arr_b) {
    }

    private void sendClose(int v, String s) {
    }

    @Override  // com.facebook.stetho.websocket.SimpleSession
    public void sendText(String s) {
    }

    private void signalError(IOException iOException0) {
    }

    private boolean signalErrorIfNotOpen() {
    }
}

