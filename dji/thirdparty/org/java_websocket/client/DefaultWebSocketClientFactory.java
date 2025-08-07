package dji.thirdparty.org.java_websocket.client;

import dji.thirdparty.org.java_websocket.WebSocket;
import dji.thirdparty.org.java_websocket.WebSocketAdapter;
import dji.thirdparty.org.java_websocket.drafts.Draft;
import java.net.Socket;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;

public class DefaultWebSocketClientFactory implements WebSocketClientFactory {
    private final WebSocketClient webSocketClient;

    public DefaultWebSocketClientFactory(WebSocketClient webSocketClient0) {
        this.webSocketClient = webSocketClient0;
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient$WebSocketClientFactory
    public ByteChannel wrapChannel(SocketChannel socketChannel0, SelectionKey selectionKey0, String s, int v) {
    }
}

