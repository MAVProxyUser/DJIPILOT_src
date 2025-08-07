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
import java.util.concurrent.ExecutorService;
import javax.net.ssl.SSLContext;

public class DefaultSSLWebSocketServerFactory implements WebSocketServerFactory {
    protected ExecutorService exec;
    protected SSLContext sslcontext;

    public DefaultSSLWebSocketServerFactory(SSLContext sSLContext0) {
    }

    public DefaultSSLWebSocketServerFactory(SSLContext sSLContext0, ExecutorService executorService0) {
        if(sSLContext0 != null && executorService0 != null) {
            this.sslcontext = sSLContext0;
            this.exec = executorService0;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, Draft draft0, Socket socket0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketFactory
    public WebSocket createWebSocket(WebSocketAdapter webSocketAdapter0, List list0, Socket socket0) {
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
}

