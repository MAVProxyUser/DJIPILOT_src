package dji.thirdparty.okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSink;

final class Http2Writer implements Closeable {
    private final boolean client;
    private boolean closed;
    private final Buffer hpackBuffer;
    final Writer hpackWriter;
    private static final Logger logger;
    private int maxFrameSize;
    private final BufferedSink sink;

    static {
    }

    Http2Writer(BufferedSink bufferedSink0, boolean z) {
    }

    public void applyAndAckSettings(Settings settings0) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = settings0.getMaxFrameSize(this.maxFrameSize);
            if(settings0.getHeaderTableSize() != -1) {
                int v = settings0.getHeaderTableSize();
                this.hpackWriter.setHeaderTableSizeSetting(v);
            }
            this.frameHeader(0, 0, 4, 1);
            this.sink.flush();
        }
    }

    @Override
    public void close() throws IOException {
        synchronized(this) {
            this.closed = true;
            this.sink.close();
        }
    }

    public void connectionPreface() throws IOException {
    }

    public void data(boolean z, int v, Buffer buffer0, int v1) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            int v2 = 0;
            if(z) {
                v2 = 1;
            }
            this.dataFrame(v, ((byte)v2), buffer0, v1);
        }
    }

    void dataFrame(int v, byte b, Buffer buffer0, int v1) throws IOException {
        this.frameHeader(v, v1, 0, b);
        if(v1 > 0) {
            this.sink.write(buffer0, ((long)v1));
        }
    }

    public void flush() throws IOException {
    }

    public void frameHeader(int v, int v1, byte b, byte b1) throws IOException {
    }

    public void goAway(int v, ErrorCode errorCode0, byte[] arr_b) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            if(errorCode0.httpCode == -1) {
                throw Http2.illegalArgument("errorCode.httpCode == -1", new Object[0]);
            }
            this.frameHeader(0, arr_b.length + 8, 7, 0);
            this.sink.writeInt(v);
            this.sink.writeInt(errorCode0.httpCode);
            if(arr_b.length > 0) {
                this.sink.write(arr_b);
            }
            this.sink.flush();
        }
    }

    public void headers(int v, List list0) throws IOException {
    }

    void headers(boolean z, int v, List list0) throws IOException {
    }

    public int maxDataLength() {
    }

    public void ping(boolean z, int v, int v1) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            this.frameHeader(0, 8, 6, ((byte)(z ? 1 : 0)));
            this.sink.writeInt(v);
            this.sink.writeInt(v1);
            this.sink.flush();
        }
    }

    public void pushPromise(int v, int v1, List list0) throws IOException {
    }

    public void rstStream(int v, ErrorCode errorCode0) throws IOException {
    }

    public void settings(Settings settings0) throws IOException {
    }

    public void synReply(boolean z, int v, List list0) throws IOException {
    }

    public void synStream(boolean z, int v, int v1, List list0) throws IOException {
    }

    public void windowUpdate(int v, long v1) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            if(v1 == 0L || v1 > 0x7FFFFFFFL) {
                throw Http2.illegalArgument("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{v1});
            }
            this.frameHeader(v, 4, 8, 0);
            this.sink.writeInt(((int)v1));
            this.sink.flush();
        }
    }

    private void writeContinuationFrames(int v, long v1) throws IOException {
    }

    private static void writeMedium(BufferedSink bufferedSink0, int v) throws IOException {
    }
}

