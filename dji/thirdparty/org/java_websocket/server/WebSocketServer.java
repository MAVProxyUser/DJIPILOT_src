package dji.thirdparty.org.java_websocket.server;

import dji.thirdparty.org.java_websocket.WebSocket;
import dji.thirdparty.org.java_websocket.WebSocketAdapter;
import dji.thirdparty.org.java_websocket.WebSocketFactory;
import dji.thirdparty.org.java_websocket.WebSocketImpl;
import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class WebSocketServer extends WebSocketAdapter implements Runnable {
    public interface WebSocketServerFactory extends WebSocketFactory {
        WebSocketImpl createWebSocket(WebSocketAdapter arg1, Draft arg2, Socket arg3);

        WebSocketImpl createWebSocket(WebSocketAdapter arg1, List arg2, Socket arg3);

        ByteChannel wrapChannel(SocketChannel arg1, SelectionKey arg2) throws IOException;
    }

    public class WebSocketWorker extends Thread {
        static final boolean $assertionsDisabled;
        private BlockingQueue iqueue;

        static {
        }

        public WebSocketWorker(WebSocketServer webSocketServer0) {

            class dji.thirdparty.org.java_websocket.server.WebSocketServer.WebSocketWorker.1 implements Thread.UncaughtExceptionHandler {
                final WebSocketServer val$this$0;

                dji.thirdparty.org.java_websocket.server.WebSocketServer.WebSocketWorker.1(WebSocketServer webSocketServer0) {
                    WebSocketWorker.this = webSocketServer$WebSocketWorker0;
                    this.val$this$0 = webSocketServer0;
                    super();
                }

                @Override
                public void uncaughtException(Thread thread0, Throwable throwable0) {
                }
            }

        }

        public void put(WebSocketImpl webSocketImpl0) throws InterruptedException {
        }

        @Override
        public void run() {
            ByteBuffer byteBuffer0;
            WebSocketImpl webSocketImpl1;
            WebSocketImpl webSocketImpl0 = null;
            try {
                while(true) {
                    webSocketImpl1 = (WebSocketImpl)this.iqueue.take();
                    goto label_7;
                }
            }
            catch(InterruptedException unused_ex) {
                return;
            }
            catch(RuntimeException runtimeException0) {
            }
            webSocketImpl1 = webSocketImpl0;
            RuntimeException runtimeException1 = runtimeException0;
            goto label_18;
            try {
            label_7:
                byteBuffer0 = (ByteBuffer)webSocketImpl1.inQueue.poll();
            }
            catch(InterruptedException unused_ex) {
                return;
            }
            catch(RuntimeException runtimeException1) {
                goto label_18;
            }
            try {
                webSocketImpl1.decode(byteBuffer0);
                goto label_13;
            }
            catch(Throwable throwable0) {
            }
            try {
                WebSocketServer.access$000(WebSocketServer.this, byteBuffer0);
                throw throwable0;
            label_13:
                WebSocketServer.access$000(WebSocketServer.this, byteBuffer0);
                webSocketImpl0 = webSocketImpl1;
                webSocketImpl1 = (WebSocketImpl)this.iqueue.take();
                goto label_7;
            }
            catch(InterruptedException unused_ex) {
                return;
            }
            catch(RuntimeException runtimeException1) {
            }
        label_18:
            WebSocketServer.this.handleFatal(webSocketImpl1, runtimeException1);
        }
    }

    public static int DECODERS;
    private final InetSocketAddress address;
    private BlockingQueue buffers;
    private final Collection connections;
    private List decoders;
    private List drafts;
    private List iqueue;
    private volatile AtomicBoolean isclosed;
    private int queueinvokes;
    private AtomicInteger queuesize;
    private Selector selector;
    private Thread selectorthread;
    private ServerSocketChannel server;
    private WebSocketServerFactory wsf;

    static {
    }

    public WebSocketServer() throws UnknownHostException {
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress0) {
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress0, int v) {
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress0, int v, List list0) {
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress0, int v, List list0, Collection collection0) {
        this.isclosed = new AtomicBoolean(false);
        this.queueinvokes = 0;
        this.queuesize = new AtomicInteger(0);
        this.wsf = new DefaultWebSocketServerFactory();
        if(inetSocketAddress0 != null && v >= 1 && collection0 != null) {
            this.drafts = list0 == null ? Collections.emptyList() : list0;
            this.address = inetSocketAddress0;
            this.connections = collection0;
            this.iqueue = new LinkedList();
            this.decoders = new ArrayList(v);
            this.buffers = new LinkedBlockingQueue();
            for(int v1 = 0; v1 < v; ++v1) {
                WebSocketWorker webSocketServer$WebSocketWorker0 = new WebSocketWorker(this);
                this.decoders.add(webSocketServer$WebSocketWorker0);
                webSocketServer$WebSocketWorker0.start();
            }
            return;
        }
        throw new IllegalArgumentException("address and connectionscontainer must not be null and you need at least 1 decoder");
    }

    public WebSocketServer(InetSocketAddress inetSocketAddress0, List list0) {
    }

    static void access$000(WebSocketServer webSocketServer0, ByteBuffer byteBuffer0) throws InterruptedException {
    }

    protected boolean addConnection(WebSocket webSocket0) {
    }

    protected void allocateBuffers(WebSocket webSocket0) throws InterruptedException {
    }

    public Collection connections() {
    }

    public ByteBuffer createBuffer() {
        return ByteBuffer.allocate(WebSocketImpl.RCVBUF);
    }

    public InetSocketAddress getAddress() {
    }

    public List getDraft() {
    }

    protected String getFlashSecurityPolicy() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket0) {
    }

    public int getPort() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket0) {
        return (InetSocketAddress)this.getSocket(webSocket0).getRemoteSocketAddress();
    }

    private Socket getSocket(WebSocket webSocket0) {
    }

    public final WebSocketFactory getWebSocketFactory() {
    }

    private void handleFatal(WebSocket webSocket0, Exception exception0) {
    }

    private void handleIOException(SelectionKey selectionKey0, WebSocket webSocket0, IOException iOException0) {
    }

    public abstract void onClose(WebSocket arg1, int arg2, String arg3, boolean arg4);

    public void onCloseInitiated(WebSocket webSocket0, int v, String s) {
    }

    public void onClosing(WebSocket webSocket0, int v, String s, boolean z) {
    }

    protected boolean onConnect(SelectionKey selectionKey0) {
    }

    public abstract void onError(WebSocket arg1, Exception arg2);

    public abstract void onMessage(WebSocket arg1, String arg2);

    public void onMessage(WebSocket webSocket0, ByteBuffer byteBuffer0) {
    }

    public abstract void onOpen(WebSocket arg1, ClientHandshake arg2);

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
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketMessage(WebSocket webSocket0, String s) {
        this.onMessage(webSocket0, s);
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketMessage(WebSocket webSocket0, ByteBuffer byteBuffer0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWebsocketOpen(WebSocket webSocket0, Handshakedata handshakedata0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocketListener
    public final void onWriteDemand(WebSocket webSocket0) {
        WebSocketImpl webSocketImpl0 = (WebSocketImpl)webSocket0;
        try {
            webSocketImpl0.key.interestOps(5);
        }
        catch(CancelledKeyException unused_ex) {
            webSocketImpl0.outQueue.clear();
        }
        this.selector.wakeup();
    }

    private void pushBuffer(ByteBuffer byteBuffer0) throws InterruptedException {
    }

    private void queue(WebSocketImpl webSocketImpl0) throws InterruptedException {
    }

    protected void releaseBuffers(WebSocket webSocket0) throws InterruptedException {
    }

    protected boolean removeConnection(WebSocket webSocket0) {
    }

    @Override
    public void run() {
    }

    public final void setWebSocketFactory(WebSocketServerFactory webSocketServer$WebSocketServerFactory0) {
    }

    public void start() {
    }

    public void stop() throws IOException, InterruptedException {
        this.stop(0);
    }

    public void stop(int v) throws IOException, InterruptedException {
    }

    private ByteBuffer takeBuffer() throws InterruptedException {
        return (ByteBuffer)this.buffers.take();
    }
}

