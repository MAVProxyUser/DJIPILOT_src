package dji.thirdparty.okhttp3;

import okio.ByteString;

public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket0, int v, String s) {
    }

    public void onClosing(WebSocket webSocket0, int v, String s) {
    }

    public void onFailure(WebSocket webSocket0, Throwable throwable0, Response response0) {
    }

    public void onMessage(WebSocket webSocket0, String s) {
    }

    public void onMessage(WebSocket webSocket0, ByteString byteString0) {
    }

    public void onOpen(WebSocket webSocket0, Response response0) {
    }
}

