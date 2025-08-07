package dji.thirdparty.org.java_websocket.client;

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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLContext;

public class DefaultSSLWebSocketClientFactory implements WebSocketClientFactory {
    protected ExecutorService exec;
    protected SSLContext sslcontext;

    public DefaultSSLWebSocketClientFactory(SSLContext sSLContext0) {
        this(sSLContext0, Executors.newSingleThreadScheduledExecutor());
    }

    public DefaultSSLWebSocketClientFactory(SSLContext sSLContext0, ExecutorService executorService0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
    }

    public WebSocketImpl createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    public WebSocketImpl createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.client.WebSocketClient$WebSocketClientFactory
    public ByteChannel wrapChannel(SocketChannel socketChannel0, SelectionKey selectionKey0, String s, int v) throws IOException {
    }
}

