package dji.thirdparty.org.java_websocket.server;

import dji.thirdparty.org.java_websocket.WebSocket;
import dji.thirdparty.org.java_websocket.WebSocketAdapter;
import dji.thirdparty.org.java_websocket.WebSocketImpl;
import dji.thirdparty.org.java_websocket.drafts.Draft;
import java.io.IOException;
import java.net.Socket;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;

public class DefaultWebSocketServerFactory implements WebSocketServerFactory {
    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
        return this.createWebSocket(webSocketAdapter0, list0, socket0);
    }

    @Override  // dji.thirdparty.org.java_websocket.server.WebSocketServer$WebSocketServerFactory
    public WebSocketImpl createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.server.WebSocketServer$WebSocketServerFactory
    public WebSocketImpl createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.server.WebSocketServer$WebSocketServerFactory
    public ByteChannel wrapChannel(SocketChannel socketChannel0, SelectionKey selectionKey0) throws IOException {
    }

    public SocketChannel wrapChannel(SocketChannel socketChannel0, SelectionKey selectionKey0) {
        return socketChannel0;
    }
}

