package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

public final class RealWebSocket implements WebSocket, FrameCallback {
    final class CancelRunnable implements Runnable {
        CancelRunnable(RealWebSocket realWebSocket0) {
        }

        @Override
        public void run() {
        }
    }

    static final class Close {
        final long cancelAfterCloseMillis;
        final int code;
        final ByteString reason;

        Close(int v, ByteString byteString0, long v1) {
        }
    }

    static final class Message {
        final ByteString data;
        final int formatOpcode;

        Message(int v, ByteString byteString0) {
        }
    }

    final class PingRunnable implements Runnable {
        @Override
        public void run() {
            RealWebSocket.this.writePingFrame();
        }
    }

    public static abstract class Streams implements Closeable {
        public final boolean client;
        public final BufferedSink sink;
        public final BufferedSource source;

        public Streams(boolean z, BufferedSource bufferedSource0, BufferedSink bufferedSink0) {
        }
    }

    static final boolean $assertionsDisabled;
    private static final long CANCEL_AFTER_CLOSE_MILLIS;
    private static final long MAX_QUEUE_SIZE;
    private static final List ONLY_HTTP1;
    private boolean awaitingPong;
    private Call call;
    private ScheduledFuture cancelFuture;
    private boolean enqueuedClose;
    private ScheduledExecutorService executor;
    private boolean failed;
    private final String key;
    final WebSocketListener listener;
    private final ArrayDeque messageAndCloseQueue;
    private final Request originalRequest;
    private final long pingIntervalMillis;
    private final ArrayDeque pongQueue;
    private long queueSize;
    private final Random random;
    private WebSocketReader reader;
    private int receivedCloseCode;
    private String receivedCloseReason;
    private int receivedPingCount;
    private int receivedPongCount;
    private int sentPingCount;
    private Streams streams;
    private WebSocketWriter writer;
    private final Runnable writerRunnable;

    static {
    }

    public RealWebSocket(Request request0, WebSocketListener webSocketListener0, Random random0, long v) {

        class okhttp3.internal.ws.RealWebSocket.1 implements Runnable {
            okhttp3.internal.ws.RealWebSocket.1() {
                RealWebSocket.this = realWebSocket0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    void awaitTermination(int v, TimeUnit timeUnit0) throws InterruptedException {
    }

    @Override  // okhttp3.WebSocket
    public void cancel() {
    }

    void checkResponse(Response response0) throws ProtocolException {
    }

    @Override  // okhttp3.WebSocket
    public boolean close(int v, String s) {
        return this.close(v, s, 60000L);
    }

    boolean close(int v, String s, long v1) {
        synchronized(this) {
            WebSocketProtocol.validateCloseCode(v);
            ByteString byteString0 = null;
            if(s != null) {
                byteString0 = ByteString.encodeUtf8(s);
                if(((long)byteString0.size()) > 0x7BL) {
                    throw new IllegalArgumentException("reason.size() > 123: " + s);
                }
            }
            if(!this.failed && !this.enqueuedClose) {
                this.enqueuedClose = true;
                Close realWebSocket$Close0 = new Close(v, byteString0, v1);
                this.messageAndCloseQueue.add(realWebSocket$Close0);
                this.runWriter();
                return true;
            }
            return false;
        }
        return true;
    }

    public void connect(OkHttpClient okHttpClient0) {

        class okhttp3.internal.ws.RealWebSocket.2 implements Callback {
            final Request val$request;

            okhttp3.internal.ws.RealWebSocket.2(RealWebSocket realWebSocket0, Request request0) {
            }

            @Override  // okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // okhttp3.Callback
            public void onResponse(Call call0, Response response0) {
            }
        }

    }

    public void failWebSocket(Exception exception0, Response response0) {
    }

    public void initReaderAndWriter(String s, Streams realWebSocket$Streams0) throws IOException {
    }

    public void loopReader() throws IOException {
    }

    @Override  // okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadClose(int v, String s) {
        Streams realWebSocket$Streams0;
        if(v != -1) {
            __monitor_enter(this);
            try {
                if(this.receivedCloseCode != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.receivedCloseCode = v;
                this.receivedCloseReason = s;
                if((this.enqueuedClose) && (this.messageAndCloseQueue.isEmpty())) {
                    realWebSocket$Streams0 = this.streams;
                    this.streams = null;
                    if(this.cancelFuture != null) {
                        this.cancelFuture.cancel(false);
                    }
                    this.executor.shutdown();
                }
                else {
                    realWebSocket$Streams0 = null;
                }
                __monitor_exit(this);
            }
            catch(Throwable throwable0) {
                goto label_18;
            }
            Util.closeQuietly(realWebSocket$Streams0);
            return;
            try {
                throw new IllegalStateException("already closed");
            label_18:
                __monitor_exit(this);
            }
            catch(Throwable throwable0) {
                goto label_18;
            }
            throw throwable0;
        }
        throw new IllegalArgumentException();
    }

    @Override  // okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadMessage(String s) throws IOException {
    }

    @Override  // okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadMessage(ByteString byteString0) throws IOException {
    }

    @Override  // okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadPing(ByteString byteString0) {
    }

    @Override  // okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadPong(ByteString byteString0) {
    }

    boolean pong(ByteString byteString0) {
    }

    boolean processNextFrame() throws IOException {
    }

    @Override  // okhttp3.WebSocket
    public long queueSize() {
    }

    int receivedPingCount() {
    }

    int receivedPongCount() {
    }

    @Override  // okhttp3.WebSocket
    public Request request() {
    }

    private void runWriter() {
    }

    private boolean send(ByteString byteString0, int v) {
    }

    @Override  // okhttp3.WebSocket
    public boolean send(String s) {
    }

    @Override  // okhttp3.WebSocket
    public boolean send(ByteString byteString0) {
    }

    int sentPingCount() {
    }

    void tearDown() throws InterruptedException {
    }

    boolean writeOneFrame() throws IOException {
    }

    void writePingFrame() {
    }
}

