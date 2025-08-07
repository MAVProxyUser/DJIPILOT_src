package dji.thirdparty.okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.List;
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

        FramingSink() {
            this.sendBuffer = new Buffer();
        }

        @Override  // okio.Sink
        public void close() throws IOException {
        }

        private void emitFrame(boolean z) throws IOException {
        }

        @Override  // okio.Sink
        public void flush() throws IOException {
            Http2Stream http2Stream0 = Http2Stream.this;
            synchronized(http2Stream0) {
                Http2Stream.this.checkOutNotClosed();
            }
            while(this.sendBuffer.size() > 0L) {
                this.emitFrame(false);
                Http2Stream.this.connection.flush();
            }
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

        FramingSource(long v) {
            this.receiveBuffer = new Buffer();
            this.readBuffer = new Buffer();
            this.maxByteCount = v;
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
        }

        void receive(BufferedSource bufferedSource0, long v) throws IOException {
            int v1;
            while(v > 0L) {
                Http2Stream http2Stream0 = Http2Stream.this;
                synchronized(http2Stream0) {
                    boolean z = this.finished;
                    v1 = 1;
                    int v2 = this.readBuffer.size() + v <= this.maxByteCount ? 0 : 1;
                }
                if(v2 != 0) {
                    bufferedSource0.skip(v);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if(z) {
                    bufferedSource0.skip(v);
                    return;
                }
                long v3 = bufferedSource0.read(this.receiveBuffer, v);
                if(v3 != -1L) {
                    v -= v3;
                    Http2Stream http2Stream1 = Http2Stream.this;
                    synchronized(http2Stream1) {
                        if(this.readBuffer.size() != 0L) {
                            v1 = 0;
                        }
                        this.readBuffer.writeAll(this.receiveBuffer);
                        if(v1 != 0) {
                            Http2Stream.this.notifyAll();
                        }
                        continue;
                    }
                }
                throw new EOFException();
            }
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }

        private void updateConnectionFlowControl(long v) {
        }

        private void waitUntilReadable() throws IOException {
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
    final int id;
    final StreamTimeout readTimeout;
    private final List requestHeaders;
    private List responseHeaders;
    final FramingSink sink;
    private final FramingSource source;
    long unacknowledgedBytesRead;
    final StreamTimeout writeTimeout;

    static {
    }

    Http2Stream(int v, Http2Connection http2Connection0, boolean z, boolean z1, List list0) {
    }

    void addBytesToWriteWindow(long v) {
        this.bytesLeftInWriteWindow += v;
        if(v > 0L) {
            this.notifyAll();
        }
    }

    void cancelStreamIfNecessary() throws IOException {
    }

    void checkOutNotClosed() throws IOException {
    }

    public void close(ErrorCode errorCode0) throws IOException {
        if(!this.closeInternal(errorCode0)) {
            return;
        }
        this.connection.writeSynReset(this.id, errorCode0);
    }

    private boolean closeInternal(ErrorCode errorCode0) {
    }

    public void closeLater(ErrorCode errorCode0) {
    }

    public Http2Connection getConnection() {
    }

    public ErrorCode getErrorCode() {
    }

    public int getId() {
    }

    public List getRequestHeaders() {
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
    }

    void receiveData(BufferedSource bufferedSource0, int v) throws IOException {
    }

    void receiveFin() {
    }

    void receiveHeaders(List list0) {
    }

    void receiveRstStream(ErrorCode errorCode0) {
    }

    public void sendResponseHeaders(List list0, boolean z) throws IOException {
    }

    public List takeResponseHeaders() throws IOException {
    }

    void waitForIo() throws InterruptedIOException {
    }

    public Timeout writeTimeout() {
    }
}

