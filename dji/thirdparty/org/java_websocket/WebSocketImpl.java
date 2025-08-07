package dji.thirdparty.org.java_websocket;

import dji.thirdparty.org.java_websocket.drafts.Draft.HandshakeState;
import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.exceptions.IncompleteHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidDataException;
import dji.thirdparty.org.java_websocket.exceptions.InvalidHandshakeException;
import dji.thirdparty.org.java_websocket.exceptions.WebsocketNotConnectedException;
import dji.thirdparty.org.java_websocket.framing.Framedata.Opcode;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshake;
import dji.thirdparty.org.java_websocket.handshake.ClientHandshakeBuilder;
import dji.thirdparty.org.java_websocket.handshake.Handshakedata;
import dji.thirdparty.org.java_websocket.server.WebSocketServer.WebSocketWorker;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class WebSocketImpl implements WebSocket {
    static final boolean $assertionsDisabled;
    public static boolean DEBUG;
    public static int RCVBUF;
    public ByteChannel channel;
    private Integer closecode;
    private Boolean closedremotely;
    private String closemessage;
    private Opcode current_continuous_frame_opcode;
    public static final List defaultdraftlist;
    private Draft draft;
    private volatile boolean flushandclosestate;
    private ClientHandshake handshakerequest;
    public final BlockingQueue inQueue;
    public SelectionKey key;
    private List knownDrafts;
    public final BlockingQueue outQueue;
    private READYSTATE readystate;
    private Role role;
    private ByteBuffer tmpHandshakeBytes;
    public volatile WebSocketWorker workerThread;
    private final WebSocketListener wsl;

    static {
    }

    public WebSocketImpl(WebSocketListener webSocketListener0, Draft draft0) {
        this.flushandclosestate = false;
        this.readystate = READYSTATE.NOT_YET_CONNECTED;
        this.draft = null;
        this.current_continuous_frame_opcode = null;
        this.handshakerequest = null;
        this.closemessage = null;
        this.closecode = null;
        this.closedremotely = null;
        if(webSocketListener0 != null && (draft0 != null || this.role != Role.SERVER)) {
            this.outQueue = new LinkedBlockingQueue();
            this.inQueue = new LinkedBlockingQueue();
            this.wsl = webSocketListener0;
            this.role = Role.CLIENT;
            if(draft0 != null) {
                this.draft = draft0.copyInstance();
            }
            return;
        }
        throw new IllegalArgumentException("parameters must not be null");
    }

    @Deprecated
    public WebSocketImpl(WebSocketListener webSocketListener0, Draft draft0, Socket socket0) {
        this(webSocketListener0, draft0);
    }

    public WebSocketImpl(WebSocketListener webSocketListener0, List list0) {
    }

    public WebSocketImpl(WebSocketListener webSocketListener0, List list0, Socket socket0) {
    }

    private void close(int v, String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void close() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void close(int v) {
        this.close(v, "", false);
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void close(int v, String s) {
    }

    public void close(InvalidDataException invalidDataException0) {
    }

    public void closeConnection() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void closeConnection(int v, String s) {
        this.closeConnection(v, s, false);
    }

    protected void closeConnection(int v, String s, boolean z) {
    }

    protected void closeConnection(int v, boolean z) {
    }

    public void decode(ByteBuffer byteBuffer0) {
    }

    private void decodeFrames(ByteBuffer byteBuffer0) {
    }

    private boolean decodeHandshake(ByteBuffer byteBuffer0) {
    }

    public void eot() {
    }

    protected void flushAndClose(int v, String s, boolean z) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public Draft getDraft() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public InetSocketAddress getLocalSocketAddress() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public READYSTATE getReadyState() {
        return this.readystate;
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public InetSocketAddress getRemoteSocketAddress() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean hasBufferedData() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean isClosed() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean isClosing() {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean isConnecting() {
    }

    private HandshakeState isFlashEdgeCase(ByteBuffer byteBuffer0) throws IncompleteHandshakeException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean isFlushAndClose() {
        return this.flushandclosestate;
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public boolean isOpen() {
    }

    private void open(Handshakedata handshakedata0) {
    }

    private void send(Collection collection0) {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void send(String s) throws WebsocketNotConnectedException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void send(ByteBuffer byteBuffer0) throws IllegalArgumentException, WebsocketNotConnectedException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void send(byte[] arr_b) throws IllegalArgumentException, WebsocketNotConnectedException {
    }

    @Override  // dji.thirdparty.org.java_websocket.WebSocket
    public void sendFrame(Framedata framedata0) {
        if(WebSocketImpl.DEBUG) {
            System.out.println("send frame: " + framedata0);
        }
        this.write(this.draft.createBinaryFrame(framedata0));
    }

    public void startHandshake(ClientHandshakeBuilder clientHandshakeBuilder0) throws InvalidHandshakeException {
        this.handshakerequest = this.draft.postProcessHandshakeRequestAsClient(clientHandshakeBuilder0);
        try {
            this.wsl.onWebsocketHandshakeSentAsClient(this, this.handshakerequest);
        }
        catch(InvalidDataException unused_ex) {
            throw new InvalidHandshakeException("Handshake data rejected by client.");
        }
        catch(RuntimeException runtimeException0) {
            this.wsl.onWebsocketError(this, runtimeException0);
            throw new InvalidHandshakeException("rejected because of" + runtimeException0);
        }
        this.write(this.draft.createHandshake(this.handshakerequest, this.role));
    }

    @Override
    public String toString() {
        return super.toString();
    }

    private void write(ByteBuffer byteBuffer0) {
        if(WebSocketImpl.DEBUG) {
            System.out.println("write(" + byteBuffer0.remaining() + "): {" + (byteBuffer0.remaining() <= 1000 ? new String(byteBuffer0.array()) : "too big to display") + "}");
        }
        this.outQueue.add(byteBuffer0);
        this.wsl.onWriteDemand(this);
    }

    private void write(List list0) {
    }
}

