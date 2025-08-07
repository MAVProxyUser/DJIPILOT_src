package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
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
import okhttp3.Protocol;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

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
        }

        public Builder socket(Socket socket0, String s, BufferedSource bufferedSource0, BufferedSink bufferedSink0) {
        }
    }

    public static abstract class Listener {
        public static final Listener REFUSE_INCOMING_STREAMS;

        static {
        }

        public void onSettings(Http2Connection http2Connection0) {
        }

        public abstract void onStream(Http2Stream arg1) throws IOException;

        class okhttp3.internal.http2.Http2Connection.Listener.1 extends Listener {
            @Override  // okhttp3.internal.http2.Http2Connection$Listener
            public void onStream(Http2Stream http2Stream0) throws IOException {
            }
        }

    }

    final class PingRunnable extends NamedRunnable {
        final int payload1;
        final int payload2;
        final boolean reply;

        PingRunnable(Http2Connection http2Connection0, boolean z, int v, int v1) {
        }

        @Override  // okhttp3.internal.NamedRunnable
        public void execute() {
        }
    }

    class ReaderRunnable extends NamedRunnable implements Handler {
        final Http2Reader reader;

        ReaderRunnable(Http2Connection http2Connection0, Http2Reader http2Reader0) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void ackSettings() {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void alternateService(int v, String s, ByteString byteString0, String s1, int v1, long v2) {
        }

        private void applyAndAckSettings(Settings settings0) {

            class okhttp3.internal.http2.Http2Connection.ReaderRunnable.3 extends NamedRunnable {
                final Settings val$peerSettings;

                okhttp3.internal.http2.Http2Connection.ReaderRunnable.3(ReaderRunnable http2Connection$ReaderRunnable0, String s, Object[] arr_object, Settings settings0) {
                }

                @Override  // okhttp3.internal.NamedRunnable
                public void execute() {
                }
            }

        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void data(boolean z, int v, BufferedSource bufferedSource0, int v1) throws IOException {
        }

        @Override  // okhttp3.internal.NamedRunnable
        public void execute() {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void goAway(int v, ErrorCode errorCode0, ByteString byteString0) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void headers(boolean z, int v, int v1, List list0) {

            class okhttp3.internal.http2.Http2Connection.ReaderRunnable.1 extends NamedRunnable {
                final Http2Stream val$newStream;

                okhttp3.internal.http2.Http2Connection.ReaderRunnable.1(ReaderRunnable http2Connection$ReaderRunnable0, String s, Object[] arr_object, Http2Stream http2Stream0) {
                }

                @Override  // okhttp3.internal.NamedRunnable
                public void execute() {
                }
            }

        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void ping(boolean z, int v, int v1) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void priority(int v, int v1, int v2, boolean z) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void pushPromise(int v, int v1, List list0) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void rstStream(int v, ErrorCode errorCode0) {
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
        public void settings(boolean z, Settings settings0) {
            int v3;
            long v2;
            Http2Stream[] arr_http2Stream;
            Http2Connection http2Connection0 = Http2Connection.this;
            synchronized(http2Connection0) {
                int v = Http2Connection.this.peerSettings.getInitialWindowSize();
                if(z) {
                    Http2Connection.this.peerSettings.clear();
                }
                Http2Connection.this.peerSettings.merge(settings0);
                this.applyAndAckSettings(settings0);
                int v1 = Http2Connection.this.peerSettings.getInitialWindowSize();
                arr_http2Stream = null;
                if(v1 != -1 && v1 != v) {
                    v2 = (long)(v1 - v);
                    if(!Http2Connection.this.receivedInitialPeerSettings) {
                        Http2Connection.this.receivedInitialPeerSettings = true;
                    }
                    if(!Http2Connection.this.streams.isEmpty()) {
                        arr_http2Stream = (Http2Stream[])Http2Connection.this.streams.values().toArray(new Http2Stream[Http2Connection.this.streams.size()]);
                    }
                }
                else {
                    v2 = 0L;
                }
                Object[] arr_object = new Object[1];
                v3 = 0;
                arr_object[0] = Http2Connection.this.hostname;
                Http2Connection.access$100().execute(new NamedRunnable("OkHttp %s settings", arr_object) {
                    @Override  // okhttp3.internal.NamedRunnable
                    public void execute() {
                    }
                });
            }
            if(arr_http2Stream != null && v2 != 0L) {
                while(v3 < arr_http2Stream.length) {
                    Http2Stream http2Stream0 = arr_http2Stream[v3];
                    __monitor_enter(http2Stream0);
                    try {
                        http2Stream0.addBytesToWriteWindow(v2);
                        __monitor_exit(http2Stream0);
                        ++v3;
                        continue;
                    label_35:
                        __monitor_exit(http2Stream0);
                    }
                    catch(Throwable throwable1) {
                        goto label_35;
                    }
                    throw throwable1;
                }
            }
        }

        @Override  // okhttp3.internal.http2.Http2Reader$Handler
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
    }

    Http2Stream getStream(int v) {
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

        class okhttp3.internal.http2.Http2Connection.5 extends NamedRunnable {
            final Buffer val$buffer;
            final int val$byteCount;
            final boolean val$inFinished;
            final int val$streamId;

            okhttp3.internal.http2.Http2Connection.5(Http2Connection http2Connection0, String s, Object[] arr_object, int v, Buffer buffer0, int v1, boolean z) {
            }

            @Override  // okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    private void pushExecutorExecute(NamedRunnable namedRunnable0) {
    }

    void pushHeadersLater(int v, List list0, boolean z) {

        class okhttp3.internal.http2.Http2Connection.4 extends NamedRunnable {
            final boolean val$inFinished;
            final List val$requestHeaders;
            final int val$streamId;

            okhttp3.internal.http2.Http2Connection.4(String s, Object[] arr_object, int v, List list0, boolean z) {
                Http2Connection.this = http2Connection0;
                this.val$streamId = v;
                this.val$requestHeaders = list0;
                this.val$inFinished = z;
                super(s, arr_object);
            }

            @Override  // okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    void pushRequestLater(int v, List list0) {

        class okhttp3.internal.http2.Http2Connection.3 extends NamedRunnable {
            final List val$requestHeaders;
            final int val$streamId;

            okhttp3.internal.http2.Http2Connection.3(String s, Object[] arr_object, int v, List list0) {
                Http2Connection.this = http2Connection0;
                this.val$streamId = v;
                this.val$requestHeaders = list0;
                super(s, arr_object);
            }

            @Override  // okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    void pushResetLater(int v, ErrorCode errorCode0) {

        class okhttp3.internal.http2.Http2Connection.6 extends NamedRunnable {
            final ErrorCode val$errorCode;
            final int val$streamId;

            okhttp3.internal.http2.Http2Connection.6(Http2Connection http2Connection0, String s, Object[] arr_object, int v, ErrorCode errorCode0) {
            }

            @Override  // okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    public Http2Stream pushStream(int v, List list0, boolean z) throws IOException {
    }

    boolean pushedStream(int v) {
    }

    Http2Stream removeStream(int v) {
        Http2Stream http2Stream0;
        synchronized(this) {
            http2Stream0 = (Http2Stream)this.streams.remove(Integer.valueOf(v));
            this.notifyAll();
        }
        return http2Stream0;
    }

    public void setSettings(Settings settings0) throws IOException {
    }

    public void shutdown(ErrorCode errorCode0) throws IOException {
        Http2Writer http2Writer0 = this.writer;
        synchronized(http2Writer0) {
            synchronized(this) {
                if(this.shutdown) {
                    return;
                }
                this.shutdown = true;
            }
            this.writer.goAway(this.lastGoodStreamId, errorCode0, Util.EMPTY_BYTE_ARRAY);
            return;
        }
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
    }

    void writePingAndAwaitPong() throws InterruptedException {
        this.writePing(false, 0x4F4B6F6B, 0xF09F8DA9);
        this.awaitPong();
    }

    void writeSynReply(int v, boolean z, List list0) throws IOException {
    }

    void writeSynReset(int v, ErrorCode errorCode0) throws IOException {
        this.writer.rstStream(v, errorCode0);
    }

    void writeSynResetLater(int v, ErrorCode errorCode0) {

        class okhttp3.internal.http2.Http2Connection.1 extends NamedRunnable {
            final ErrorCode val$errorCode;
            final int val$streamId;

            okhttp3.internal.http2.Http2Connection.1(Http2Connection http2Connection0, String s, Object[] arr_object, int v, ErrorCode errorCode0) {
            }

            @Override  // okhttp3.internal.NamedRunnable
            public void execute() {
            }
        }

    }

    void writeWindowUpdateLater(int v, long v1) {
        try {
            this.writerExecutor.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.hostname, v}, v, v1) {
                final int val$streamId;
                final long val$unacknowledgedBytesRead;

                @Override  // okhttp3.internal.NamedRunnable
                public void execute() {
                    try {
                        Http2Connection.this.writer.windowUpdate(this.val$streamId, this.val$unacknowledgedBytesRead);
                    }
                    catch(IOException unused_ex) {
                        Http2Connection.access$000(Http2Connection.this);
                    }
                }
            });
        }
        catch(RejectedExecutionException unused_ex) {
        }
    }
}

