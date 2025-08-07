package dji.midware.wsbridge;

import dji.log.DJILog;
import dji.thirdparty.org.java_websocket.client.WebSocketClient;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;

public class DJIWebSocketClient extends WebSocketClient {
    private static final int MAX_BUFFER_SIZE;
    private ByteBuffer mLast;
    private LinkedBlockingDeque mQueue;

    public DJIWebSocketClient(URI uRI0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient
    public void onClose(int v, String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient
    public void onError(Exception exception0) {
        DJILog.d("WSOCKET", "onError " + exception0, new Object[0]);
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient
    public void onMessage(String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient
    public void onMessage(ByteBuffer byteBuffer0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient
    public void onOpen(ServerHandshake serverHandshake0) {
    }

    public ByteBuffer read() {
    }
}

