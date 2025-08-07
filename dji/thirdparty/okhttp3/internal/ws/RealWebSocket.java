package dji.thirdparty.okhttp3.internal.ws;

import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Request;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.okhttp3.WebSocket;
import dji.thirdparty.okhttp3.WebSocketListener;
import dji.thirdparty.okhttp3.internal.Internal;
import dji.thirdparty.okhttp3.internal.Util;
import dji.thirdparty.okhttp3.internal.connection.StreamAllocation;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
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
        PingRunnable(RealWebSocket realWebSocket0) {
        }

        @Override
        public void run() {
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

        class dji.thirdparty.okhttp3.internal.ws.RealWebSocket.1 implements Runnable {
            dji.thirdparty.okhttp3.internal.ws.RealWebSocket.1(RealWebSocket realWebSocket0) {
            }

            @Override
            public void run() {
            }
        }

    }

    void awaitTermination(int v, TimeUnit timeUnit0) throws InterruptedException {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public void cancel() {
    }

    void checkResponse(Response response0) throws ProtocolException {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public boolean close(int v, String s) {
        return this.close(v, s, 60000L);
    }

    boolean close(int v, String s, long v1) {
    }

    public void connect(OkHttpClient okHttpClient0) {

        class dji.thirdparty.okhttp3.internal.ws.RealWebSocket.2 implements Callback {
            final Request val$request;

            dji.thirdparty.okhttp3.internal.ws.RealWebSocket.2(RealWebSocket realWebSocket0, Request request0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) {
                try {
                    RealWebSocket.this.checkResponse(response0);
                }
                catch(ProtocolException protocolException0) {
                    RealWebSocket.this.failWebSocket(protocolException0, response0);
                    Util.closeQuietly(response0);
                    return;
                }
                StreamAllocation streamAllocation0 = Internal.instance.streamAllocation(call0);
                streamAllocation0.noNewStreams();
                Streams realWebSocket$Streams0 = streamAllocation0.connection().newWebSocketStreams(streamAllocation0);
                try {
                    RealWebSocket.this.initReaderAndWriter("OkHttp WebSocket " + this.val$request.url().redact(), realWebSocket$Streams0);
                    streamAllocation0.connection().socket().setSoTimeout(0);
                    RealWebSocket.this.loopReader();
                }
                catch(Exception exception0) {
                    RealWebSocket.this.failWebSocket(exception0, null);
                }
            }
        }

    }

    public void failWebSocket(Exception exception0, Response response0) {
    }

    public void initReaderAndWriter(String s, Streams realWebSocket$Streams0) throws IOException {
        synchronized(this) {
            this.streams = realWebSocket$Streams0;
            this.writer = new WebSocketWriter(realWebSocket$Streams0.client, realWebSocket$Streams0.sink, this.random);
            this.executor = new ScheduledThreadPoolExecutor(1, Util.threadFactory(s, false));
            if(this.pingIntervalMillis != 0L) {
                this.executor.scheduleAtFixedRate(new PingRunnable(this), this.pingIntervalMillis, this.pingIntervalMillis, TimeUnit.MILLISECONDS);
            }
            if(!this.messageAndCloseQueue.isEmpty()) {
                this.runWriter();
            }
        }
        this.reader = new WebSocketReader(realWebSocket$Streams0.client, realWebSocket$Streams0.source, this);
    }

    public void loopReader() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadClose(int v, String s) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadMessage(String s) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadMessage(ByteString byteString0) throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadPing(ByteString byteString0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.ws.WebSocketReader$FrameCallback
    public void onReadPong(ByteString byteString0) {
    }

    boolean pong(ByteString byteString0) {
    }

    boolean processNextFrame() throws IOException {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public long queueSize() {
    }

    int receivedPingCount() {
    }

    int receivedPongCount() {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public Request request() {
    }

    private void runWriter() {
    }

    private boolean send(ByteString byteString0, int v) {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public boolean send(String s) {
    }

    @Override  // dji.thirdparty.okhttp3.WebSocket
    public boolean send(ByteString byteString0) {
        if(byteString0 != null) {
            return this.send(byteString0, 2);
        }
        throw new NullPointerException("bytes == null");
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

