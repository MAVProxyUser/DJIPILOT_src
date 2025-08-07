package dji.thirdparty.org.java_websocket.client;

import dji.thirdparty.org.java_websocket.WebSocket.READYSTATE;
import dji.thirdparty.org.java_websocket.WebSocket;
import dji.thirdparty.org.java_websocket.WebSocketAdapter;
import dji.thirdparty.org.java_websocket.WebSocketFactory;
import dji.thirdparty.org.java_websocket.WebSocketImpl;
import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.handshake.ServerHandshake;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.NotYetConnectedException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public abstract class WebSocketClient extends WebSocketAdapter implements Runnable {
    public class DefaultClientProxyChannel extends AbstractClientProxyChannel {
        public DefaultClientProxyChannel(WebSocketClient webSocketClient0, ByteChannel byteChannel0) {
        }

        @Override  // dji.thirdparty.org.java_websocket.client.AbstractClientProxyChannel
        public String buildHandShake() {
            String s = WebSocketClient.this.uri.getHost();
            return "CONNECT " + s + ":" + WebSocketClient.access$100(WebSocketClient.this) + " HTTP/1.1\n" + "Host: " + s + "\n";
        }
    }

    public interface WebSocketClientFactory extends WebSocketFactory {
        ByteChannel wrapChannel(SocketChannel arg1, SelectionKey arg2, String arg3, int arg4) throws IOException;
    }

    class WebsocketWriteThread implements Runnable {
        private WebsocketWriteThread() {
        }

        WebsocketWriteThread(WebSocketClient webSocketClient0, dji.thirdparty.org.java_websocket.client.WebSocketClient.1 webSocketClient$10) {
        }

        @Override
        public void run() {
        }
    }

    static final boolean $assertionsDisabled;
    private SocketChannel channel;
    private CountDownLatch closeLatch;
    private WebSocketImpl conn;
    private CountDownLatch connectLatch;
    private Draft draft;
    private Map headers;
    private InetSocketAddress proxyAddress;
    private Thread readthread;
    private int timeout;
    protected URI uri;
    private ByteChannel wrappedchannel;
    private Thread writethread;
    private WebSocketClientFactory wsfactory;

    static {
    }

    public WebSocketClient(URI uRI0) {
    }

    public WebSocketClient(URI uRI0, Draft draft0) {
    }

    public WebSocketClient(URI uRI0, Draft draft0, Map map0, int v) {
    }

    static int access$100(WebSocketClient webSocketClient0) {
    }

    static WebSocketImpl access$200(WebSocketClient webSocketClient0) {
    }

    static ByteChannel access$300(WebSocketClient webSocketClient0) {
    }

    public void close() {
    }

    public void closeBlocking() throws InterruptedException {
    }

    public void connect() {
    }

    public boolean connectBlocking() throws InterruptedException {
        this.connect();
        this.connectLatch.await();
        return this.conn.isOpen();
    }

    public ByteChannel createProxyChannel(ByteChannel byteChannel0) {
    }

    public WebSocket getConnection() {
        return this.conn;
    }

    public Draft getDraft() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket0) {
        return this.channel == null ? null : ((InetSocketAddress)this.channel.socket().getLocalSocketAddress());
    }

    private int getPort() {
    }

    public READYSTATE getReadyState() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket0) {
    }

    public URI getURI() {
    }

    public final WebSocketFactory getWebSocketFactory() {
    }

    private final void interruptableRun() {
    }

    public abstract void onClose(int arg1, String arg2, boolean arg3);

    public void onCloseInitiated(int v, String s) {
    }

    public void onClosing(int v, String s, boolean z) {
    }

    public abstract void onError(Exception arg1);

    public abstract void onMessage(String arg1);

    public void onMessage(ByteBuffer byteBuffer0) {
    }

    public abstract void onOpen(ServerHandshake arg1);

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketClose(WebSocket webSocket0, int v, String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketCloseInitiated(WebSocket webSocket0, int v, String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public void onWebsocketClosing(WebSocket webSocket0, int v, String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketError(WebSocket webSocket0, Exception exception0) {
        this.onError(exception0);
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketMessage(WebSocket webSocket0, String s) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketMessage(WebSocket webSocket0, ByteBuffer byteBuffer0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketOpen(WebSocket webSocket0, Handshakedata handshakedata0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWriteDemand(WebSocket webSocket0) {
    }

    @Override
    public void run() {
    }

    public void send(String s) throws NotYetConnectedException {
    }

    public void send(byte[] arr_b) throws NotYetConnectedException {
    }

    private void sendHandshake() throws InvalidHandshakeException {
    }

    public void setProxy(InetSocketAddress inetSocketAddress0) {
    }

    public final void setWebSocketFactory(WebSocketClientFactory webSocketClient$WebSocketClientFactory0) {
    }

    class dji.thirdparty.org.java_websocket.client.WebSocketClient.1 {
    }

}

