package okhttp3.internal.http2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

public final class Http2Stream {
    final class FramingSink implements Sink {
        static final boolean $assertionsDisabled;
        private static final long EMIT_BUFFER_SIZE;
        boolean closed;
        boolean finished;
        private final Buffer sendBuffer;

        static {
        }

        FramingSink(Http2Stream http2Stream0) {
        }

        @Override  // okio.Sink
        public void close() throws IOException {
        }

        private void emitFrame(boolean z) throws IOException {
            long v;
            Http2Stream http2Stream0 = Http2Stream.this;
            synchronized(http2Stream0) {
                Http2Stream.this.writeTimeout.enter();
                try {
                    while(true) {
                        if(Http2Stream.this.bytesLeftInWriteWindow > 0L || (this.finished) || (this.closed) || Http2Stream.this.errorCode != null) {
                            goto label_10;
                        }
                        Http2Stream.this.waitForIo();
                    }
                }
                catch(Throwable throwable1) {
                }
                Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
                throw throwable1;
            label_10:
                Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
                Http2Stream.this.checkOutNotClosed();
                v = Math.min(Http2Stream.this.bytesLeftInWriteWindow, this.sendBuffer.size());
                Http2Stream.this.bytesLeftInWriteWindow -= v;
            }
            Http2Stream.this.writeTimeout.enter();
            try {
                Http2Stream.this.connection.writeData(Http2Stream.this.id, (z) && v == this.sendBuffer.size(), this.sendBuffer, v);
            }
            catch(Throwable throwable2) {
                Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
                throw throwable2;
            }
            Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
        }

        @Override  // okio.Sink
        public Timeout timeout() {
        }

        @Override  // okio.Sink
        public void write(Buffer buffer0, long v) throws IOException {
        }
    }

    final class FramingSource implements Source {
        static final boolean $assertionsDisabled;
        boolean closed;
        boolean finished;
        private final long maxByteCount;
        private final Buffer readBuffer;
        private final Buffer receiveBuffer;

        static {
        }

        FramingSource(Http2Stream http2Stream0, long v) {
        }

        @Override  // okio.Source
        public void close() throws IOException {
            Listener header$Listener0;
            long v;
            Http2Stream http2Stream0 = Http2Stream.this;
            synchronized(http2Stream0) {
                this.closed = true;
                v = this.readBuffer.size();
                this.readBuffer.clear();
                ArrayList arrayList0 = null;
                if(!Http2Stream.access$000(Http2Stream.this).isEmpty() && Http2Stream.access$100(Http2Stream.this) != null) {
                    arrayList0 = new ArrayList(Http2Stream.access$000(Http2Stream.this));
                    Http2Stream.access$000(Http2Stream.this).clear();
                    header$Listener0 = Http2Stream.access$100(Http2Stream.this);
                }
                else {
                    header$Listener0 = null;
                }
                Http2Stream.this.notifyAll();
            }
            if(v > 0L) {
                this.updateConnectionFlowControl(v);
            }
            Http2Stream.this.cancelStreamIfNecessary();
            if(header$Listener0 != null) {
                for(Object object0: arrayList0) {
                    header$Listener0.onHeaders(((Headers)object0));
                }
            }
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
            long v1;
            Listener header$Listener0;
            Headers headers0;
            ErrorCode errorCode0;
            Http2Stream http2Stream0;
            if(v >= 0L) {
                while(true) {
                label_1:
                    http2Stream0 = Http2Stream.this;
                    __monitor_enter(http2Stream0);
                    try {
                        Http2Stream.this.readTimeout.enter();
                    }
                    catch(Throwable throwable0) {
                        goto label_44;
                    }
                    try {
                        errorCode0 = Http2Stream.this.errorCode == null ? null : Http2Stream.this.errorCode;
                        if(this.closed) {
                            throw new IOException("stream closed");
                        }
                        if(!Http2Stream.access$000(Http2Stream.this).isEmpty() && Http2Stream.access$100(Http2Stream.this) != null) {
                            headers0 = (Headers)Http2Stream.access$000(Http2Stream.this).removeFirst();
                            header$Listener0 = Http2Stream.access$100(Http2Stream.this);
                            v1 = -1L;
                            goto label_28;
                        }
                        if(this.readBuffer.size() <= 0L) {
                            goto label_20;
                        }
                        v1 = this.readBuffer.read(buffer0, Math.min(v, this.readBuffer.size()));
                        Http2Stream.this.unacknowledgedBytesRead += v1;
                        if(errorCode0 == null) {
                            long v2 = (long)(Http2Stream.this.connection.okHttpSettings.getInitialWindowSize() / 2);
                            if(Http2Stream.this.unacknowledgedBytesRead >= v2) {
                                Http2Stream.this.connection.writeWindowUpdateLater(Http2Stream.this.id, Http2Stream.this.unacknowledgedBytesRead);
                                Http2Stream.this.unacknowledgedBytesRead = 0L;
                                goto label_26;
                            label_20:
                                if((this.finished) || errorCode0 != null) {
                                    goto label_25;
                                }
                                Http2Stream.this.waitForIo();
                                goto label_22;
                            }
                        }
                        goto label_26;
                    }
                    catch(Throwable throwable1) {
                        goto label_41;
                    }
                    try {
                    label_22:
                        Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                        __monitor_exit(http2Stream0);
                        goto label_1;
                    label_25:
                        v1 = -1L;
                    label_26:
                        headers0 = null;
                        header$Listener0 = null;
                    label_28:
                        Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                        __monitor_exit(http2Stream0);
                    }
                    catch(Throwable throwable0) {
                        goto label_44;
                    }
                    if(headers0 == null || header$Listener0 == null) {
                        break;
                    }
                    header$Listener0.onHeaders(headers0);
                }
                if(v1 != -1L) {
                    this.updateConnectionFlowControl(v1);
                    return v1;
                }
                if(errorCode0 == null) {
                    return -1L;
                }
                throw new StreamResetException(errorCode0);
                try {
                    throw new IOException("stream closed");
                }
                catch(Throwable throwable1) {
                }
                try {
                label_41:
                    Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                    throw throwable1;
                label_44:
                    __monitor_exit(http2Stream0);
                }
                catch(Throwable throwable0) {
                    goto label_44;
                }
                throw throwable0;
            }
            throw new IllegalArgumentException("byteCount < 0: " + v);
        }

        void receive(BufferedSource bufferedSource0, long v) throws IOException {
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }

        private void updateConnectionFlowControl(long v) {
        }
    }

    class StreamTimeout extends AsyncTimeout {
        StreamTimeout(Http2Stream http2Stream0) {
        }

        public void exitAndThrowIfTimedOut() throws IOException {
        }

        @Override  // okio.AsyncTimeout
        public IOException newTimeoutException(IOException iOException0) {
        }

        @Override  // okio.AsyncTimeout
        public void timedOut() {
        }
    }

    static final boolean $assertionsDisabled;
    long bytesLeftInWriteWindow;
    final Http2Connection connection;
    ErrorCode errorCode;
    private boolean hasResponseHeaders;
    private Listener headersListener;
    private final Deque headersQueue;
    final int id;
    final StreamTimeout readTimeout;
    final FramingSink sink;
    private final FramingSource source;
    long unacknowledgedBytesRead;
    final StreamTimeout writeTimeout;

    static {
    }

    Http2Stream(int v, Http2Connection http2Connection0, boolean z, boolean z1, Headers headers0) {
    }

    static Deque access$000(Http2Stream http2Stream0) {
    }

    static Listener access$100(Http2Stream http2Stream0) {
    }

    void addBytesToWriteWindow(long v) {
    }

    void cancelStreamIfNecessary() throws IOException {
    }

    void checkOutNotClosed() throws IOException {
        if(!this.sink.closed) {
            if(!this.sink.finished) {
                ErrorCode errorCode0 = this.errorCode;
                if(errorCode0 == null) {
                    return;
                }
                throw new StreamResetException(errorCode0);
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public void close(ErrorCode errorCode0) throws IOException {
    }

    private boolean closeInternal(ErrorCode errorCode0) {
        synchronized(this) {
            if(this.errorCode != null) {
                return false;
            }
            if((this.source.finished) && (this.sink.finished)) {
                return false;
            }
            this.errorCode = errorCode0;
            this.notifyAll();
        }
        this.connection.removeStream(this.id);
        return true;
    }

    public void closeLater(ErrorCode errorCode0) {
    }

    public Http2Connection getConnection() {
    }

    public ErrorCode getErrorCode() {
    }

    public int getId() {
    }

    public Sink getSink() {
    }

    public Source getSource() {
    }

    public boolean isLocallyInitiated() {
    }

    public boolean isOpen() {
    }

    public Timeout readTimeout() {
        return this.readTimeout;
    }

    void receiveData(BufferedSource bufferedSource0, int v) throws IOException {
    }

    void receiveFin() {
    }

    void receiveHeaders(List list0) {
        synchronized(this) {
            this.hasResponseHeaders = true;
            Headers headers0 = Util.toHeaders(list0);
            this.headersQueue.add(headers0);
            boolean z = this.isOpen();
            this.notifyAll();
        }
        if(!z) {
            this.connection.removeStream(this.id);
        }
    }

    void receiveRstStream(ErrorCode errorCode0) {
        synchronized(this) {
            if(this.errorCode == null) {
                this.errorCode = errorCode0;
                this.notifyAll();
            }
        }
    }

    public void setHeadersListener(Listener header$Listener0) {
    }

    public Headers takeHeaders() throws IOException {
    }

    void waitForIo() throws InterruptedIOException {
        try {
            this.wait();
            return;
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public void writeHeaders(List list0, boolean z) throws IOException {
    }

    public Timeout writeTimeout() {
    }
}

