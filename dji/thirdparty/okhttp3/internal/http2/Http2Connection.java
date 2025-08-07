package dji.thirdparty.okhttp3.internal.http2;

import dji.thirdparty.okhttp3.Protocol;
import dji.thirdparty.okhttp3.internal.NamedRunnable;
import dji.thirdparty.okhttp3.internal.Util;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

public final class Http2Connection implements Closeable {
    public static class Builder {
        boolean client;
        String hostname;
        Listener listener;
        int pingIntervalMillis;
        PushObserver pushObserver;
        BufferedSink sink;
        Socket socket;
        BufferedSource source;

        public Builder(boolean z) {
        }

        public Http2Connection build() {
        }

        public Builder listener(Listener http2Connection$Listener0) {
        }

        public Builder pingIntervalMillis(int v) {
        }

        public Builder pushObserver(PushObserver pushObserver0) {
        }

        public Builder socket(Socket socket0) throws IOException {
            return this.socket(socket0, ((InetSocketAddress)socket0.getRemoteSocketAddress()).getHostName(), Okio.buffer(Okio.source(socket0)), Okio.buffer(Okio.sink(socket0)));
        }

        public Builder socket(Socket socket0, String s, BufferedSource bufferedSource0, BufferedSink bufferedSink0) {
        }
    }

    public static abstract class Listener {
        public static final Listener REFUSE_INCOMING_STREAMS;

        static {
            Listener.REFUSE_INCOMING_STREAMS = new Listener() {
                @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Connection$Listener
                public void onStream(Http2Stream http2Stream0) throws IOException {
                }
            };
        }

        public void onSettings(Http2Connection http2Connection0) {
        }

        public abstract void onStream(Http2Stream arg1) throws IOException;
    }

    final class PingRunnable extends NamedRunnable {
        final int payload1;
        final int payload2;
        final boolean reply;

        PingRunnable(Http2Connection http2Connection0, boolean z, int v, int v1) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
        public void execute() {
        }
    }

    class ReaderRunnable extends NamedRunnable implements Handler {
        final Http2Reader reader;

        ReaderRunnable(Http2Connection http2Connection0, Http2Reader http2Reader0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void ackSettings() {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void alternateService(int v, String s, ByteString byteString0, String s1, int v1, long v2) {
        }

        private void applyAndAckSettings(Settings settings0) {

            class dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.3 extends NamedRunnable {
                final Settings val$peerSettings;

                dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.3(ReaderRunnable http2Connection$ReaderRunnable0, String s, Object[] arr_object, Settings settings0) {
                }

                @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
                public void execute() {
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void data(boolean z, int v, BufferedSource bufferedSource0, int v1) throws IOException {
        }

        @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
        public void execute() {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void goAway(int v, ErrorCode errorCode0, ByteString byteString0) {
            Http2Stream[] arr_http2Stream;
            byteString0.size();
            Http2Connection http2Connection0 = Http2Connection.this;
            synchronized(http2Connection0) {
                arr_http2Stream = (Http2Stream[])Http2Connection.this.streams.values().toArray(new Http2Stream[Http2Connection.this.streams.size()]);
                Http2Connection.this.shutdown = true;
            }
            for(int v1 = 0; v1 < arr_http2Stream.length; ++v1) {
                Http2Stream http2Stream0 = arr_http2Stream[v1];
                if(http2Stream0.getId() > v && (http2Stream0.isLocallyInitiated())) {
                    http2Stream0.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.removeStream(http2Stream0.getId());
                }
            }
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void headers(boolean z, int v, int v1, List list0) {

            class dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.1 extends NamedRunnable {
                final Http2Stream val$newStream;

                dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.1(ReaderRunnable http2Connection$ReaderRunnable0, String s, Object[] arr_object, Http2Stream http2Stream0) {
                }

                @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
                public void execute() {
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void ping(boolean z, int v, int v1) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void priority(int v, int v1, int v2, boolean z) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void pushPromise(int v, int v1, List list0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void rstStream(int v, ErrorCode errorCode0) {
        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void settings(boolean z, Settings settings0) {

            class dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.2 extends NamedRunnable {
                dji.thirdparty.okhttp3.internal.http2.Http2Connection.ReaderRunnable.2(ReaderRunnable http2Connection$ReaderRunnable0, String s, Object[] arr_object) {
                }

                @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
                public void execute() {
                }
            }

        }

        @Override  // dji.thirdparty.okhttp3.internal.http2.Http2Reader$Handler
        public void windowUpdate(int v, long v1) {
        }
    }

    static final boolean $assertionsDisabled;
    static final int OKHTTP_CLIENT_WINDOW_SIZE;
    private boolean awaitingPong;
    long bytesLeftInWriteWindow;
    final boolean client;
    final Set currentPushRequests;
    final String hostname;
    int lastGoodStreamId;
    final Listener listener;
    private static final ExecutorService listenerExecutor;
    int nextStreamId;
    Settings okHttpSettings;
    final Settings peerSettings;
    private final ExecutorService pushExecutor;
    final PushObserver pushObserver;
    final ReaderRunnable readerRunnable;
    boolean receivedInitialPeerSettings;
    boolean shutdown;
    final Socket socket;
    final Map streams;
    long unacknowledgedBytesRead;
    final Http2Writer writer;
    private final ScheduledExecutorService writerExecutor;

    static {
    }

    Http2Connection(Builder http2Connection$Builder0) {
        this.streams = new LinkedHashMap();
        this.unacknowledgedBytesRead = 0L;
        this.okHttpSettings = new Settings();
        this.peerSettings = new Settings();
        this.receivedInitialPeerSettings = false;
        this.currentPushRequests = new LinkedHashSet();
        this.pushObserver = http2Connection$Builder0.pushObserver;
        this.client = http2Connection$Builder0.client;
        this.listener = http2Connection$Builder0.listener;
        this.nextStreamId = http2Connection$Builder0.client ? 1 : 2;
        if(http2Connection$Builder0.client) {
            this.nextStreamId += 2;
        }
        if(http2Connection$Builder0.client) {
            this.okHttpSettings.set(7, 0x1000000);
        }
        this.hostname = http2Connection$Builder0.hostname;
        this.writerExecutor = new ScheduledThreadPoolExecutor(1, Util.threadFactory(Util.format("OkHttp %s Writer", new Object[]{this.hostname}), false));
        if(http2Connection$Builder0.pingIntervalMillis != 0) {
            PingRunnable http2Connection$PingRunnable0 = new PingRunnable(this, false, 0, 0);
            this.writerExecutor.scheduleAtFixedRate(http2Connection$PingRunnable0, ((long)http2Connection$Builder0.pingIntervalMillis), ((long)http2Connection$Builder0.pingIntervalMillis), TimeUnit.MILLISECONDS);
        }
        this.pushExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.threadFactory(Util.format("OkHttp %s Push Observer", new Object[]{this.hostname}), true));
        this.peerSettings.set(7, 0xFFFF);
        this.peerSettings.set(5, 0x4000);
        this.bytesLeftInWriteWindow = (long)this.peerSettings.getInitialWindowSize();
        this.socket = http2Connection$Builder0.socket;
        this.writer = new Http2Writer(http2Connection$Builder0.sink, this.client);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(http2Connection$Builder0.source, this.client));
    }

    static void access$000(Http2Connection http2Connection0) {
        http2Connection0.failConnection();
    }

    static ExecutorService access$100() {
    }

    static ScheduledExecutorService access$200(Http2Connection http2Connection0) {
    }

    static boolean access$302(Http2Connection http2Connection0, boolean z) {
    }

    void awaitPong() throws InterruptedException {
    }

    @Override
    public void close() throws IOException {
    }

    void close(ErrorCode errorCode0, ErrorCode errorCode1) throws IOException {
    }

    private void failConnection() {
    }

    public void flush() throws IOException {
    }

    public Protocol getProtocol() {
        return Protocol.HTTP_2;
    }

    Http2Stream getStream(int v) {
        Http2Stream http2Stream0;
        synchronized(this) {
            http2Stream0 = (Http2Stream)this.streams.get(Integer.valueOf(v));
        }
        return http2Stream0;
    }

    public boolean isShutdown() {
    }

    public int maxConcurrentStreams() {
    }

    private Http2Stream newStream(int v, List list0, boolean z) throws IOException {
    }

    public Http2Stream newStream(List list0, boolean z) throws IOException {
    }

    public int openStreamCount() {
    }

    void pushDataLater(int v, BufferedSource bufferedSource0, int v1, boolean z) throws IOException {

        class dji.thirdparty.okhttp3.internal.http2.Http2Connection.5 extends NamedRunnable {
            final Buffer val$buffer;
            final int val$byteCount;
            final boolean val$inFinished;
            final int val$streamId;

            dji.thirdparty.okhttp3.internal.http2.Http2Connection.5(Http2Connection http2Connection0, String s, Object[] arr_object, int v, Buffer buffer0, int v1, boolean z) {
            }

            @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    private void pushExecutorExecute(NamedRunnable namedRunnable0) {
        synchronized(this) {
            if(!this.isShutdown()) {
                this.pushExecutor.execute(namedRunnable0);
            }
        }
    }

    void pushHeadersLater(int v, List list0, boolean z) {

        class dji.thirdparty.okhttp3.internal.http2.Http2Connection.4 extends NamedRunnable {
            final boolean val$inFinished;
            final List val$requestHeaders;
            final int val$streamId;

            dji.thirdparty.okhttp3.internal.http2.Http2Connection.4(Http2Connection http2Connection0, String s, Object[] arr_object, int v, List list0, boolean z) {
            }

            @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    void pushRequestLater(int v, List list0) {

        class dji.thirdparty.okhttp3.internal.http2.Http2Connection.3 extends NamedRunnable {
            final List val$requestHeaders;
            final int val$streamId;

            dji.thirdparty.okhttp3.internal.http2.Http2Connection.3(String s, Object[] arr_object, int v, List list0) {
                Http2Connection.this = http2Connection0;
                this.val$streamId = v;
                this.val$requestHeaders = list0;
                super(s, arr_object);
            }

            @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    void pushResetLater(int v, ErrorCode errorCode0) {

        class dji.thirdparty.okhttp3.internal.http2.Http2Connection.6 extends NamedRunnable {
            final ErrorCode val$errorCode;
            final int val$streamId;

            dji.thirdparty.okhttp3.internal.http2.Http2Connection.6(Http2Connection http2Connection0, String s, Object[] arr_object, int v, ErrorCode errorCode0) {
            }

            @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    public Http2Stream pushStream(int v, List list0, boolean z) throws IOException {
    }

    boolean pushedStream(int v) {
    }

    Http2Stream removeStream(int v) {
    }

    public void setSettings(Settings settings0) throws IOException {
        Http2Writer http2Writer0 = this.writer;
        __monitor_enter(http2Writer0);
        try {
            __monitor_enter(this);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        try {
            if(this.shutdown) {
                throw new ConnectionShutdownException();
            }
            this.okHttpSettings.merge(settings0);
            __monitor_exit(this);
        }
        catch(Throwable throwable1) {
            goto label_11;
        }
        try {
            this.writer.settings(settings0);
            __monitor_exit(http2Writer0);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        return;
        try {
            throw new ConnectionShutdownException();
        label_11:
            __monitor_exit(this);
        }
        catch(Throwable throwable1) {
            goto label_11;
        }
        try {
            throw throwable1;
        label_14:
            __monitor_exit(http2Writer0);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        throw throwable0;
    }

    public void shutdown(ErrorCode errorCode0) throws IOException {
    }

    public void start() throws IOException {
    }

    void start(boolean z) throws IOException {
    }

    void updateConnectionFlowControl(long v) {
    }

    public void writeData(int v, boolean z, Buffer buffer0, long v1) throws IOException {
    }

    void writePing(boolean z, int v, int v1) {
        if(z) {
            goto label_12;
        }
        synchronized(this) {
            boolean z1 = this.awaitingPong;
            this.awaitingPong = true;
        }
        if(z1) {
            this.failConnection();
            return;
        }
        try {
        label_12:
            this.writer.ping(z, v, v1);
            return;
        }
        catch(IOException unused_ex) {
        }
        this.failConnection();
    }

    void writePingAndAwaitPong() throws InterruptedException {
    }

    void writeSynReply(int v, boolean z, List list0) throws IOException {
    }

    void writeSynReset(int v, ErrorCode errorCode0) throws IOException {
    }

    void writeSynResetLater(int v, ErrorCode errorCode0) {
        try {
            this.writerExecutor.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.hostname, v}, v, errorCode0) {
                final ErrorCode val$errorCode;
                final int val$streamId;

                {
                    Http2Connection.this = http2Connection0;
                    this.val$streamId = v;
                    this.val$errorCode = errorCode0;
                    super(s, arr_object);
                }

                @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
                public void execute() {
                }
            });
        }
        catch(RejectedExecutionException unused_ex) {
        }
    }

    void writeWindowUpdateLater(int v, long v1) {

        class dji.thirdparty.okhttp3.internal.http2.Http2Connection.2 extends NamedRunnable {
            final int val$streamId;
            final long val$unacknowledgedBytesRead;

            dji.thirdparty.okhttp3.internal.http2.Http2Connection.2(Http2Connection http2Connection0, String s, Object[] arr_object, int v, long v1) {
            }

            @Override  // dji.thirdparty.okhttp3.internal.NamedRunnable
            public void execute() {
                try {
                    Http2Connection.this.writer.windowUpdate(this.val$streamId, this.val$unacknowledgedBytesRead);
                }
                catch(IOException unused_ex) {
                    Http2Connection.access$000(Http2Connection.this);
                }
            }
        }

    }
}

