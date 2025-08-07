package okhttp3.internal.http2;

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
    }

    @Override
    public void close() throws IOException {
    }

    public void connectionPreface() throws IOException {
    }

    public void data(boolean z, int v, Buffer buffer0, int v1) throws IOException {
    }

    void dataFrame(int v, byte b, Buffer buffer0, int v1) throws IOException {
    }

    public void flush() throws IOException {
    }

    public void frameHeader(int v, int v1, byte b, byte b1) throws IOException {
    }

    public void goAway(int v, ErrorCode errorCode0, byte[] arr_b) throws IOException {
    }

    public void headers(int v, List list0) throws IOException {
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            this.headers(false, v, list0);
        }
    }

    void headers(boolean z, int v, List list0) throws IOException {
    }

    public int maxDataLength() {
    }

    public void ping(boolean z, int v, int v1) throws IOException {
    }

    public void pushPromise(int v, int v1, List list0) throws IOException {
    }

    public void rstStream(int v, ErrorCode errorCode0) throws IOException {
    }

    public void settings(Settings settings0) throws IOException {
        int v1;
        synchronized(this) {
            if(this.closed) {
                throw new IOException("closed");
            }
            this.frameHeader(0, settings0.size() * 6, 4, 0);
            for(int v = 0; v < 10; ++v) {
                if(settings0.isSet(v)) {
                    switch(v) {
                        case 4: {
                            v1 = 3;
                            break;
                        }
                        case 7: {
                            v1 = 4;
                            break;
                        }
                        default: {
                            v1 = v;
                        }
                    }
                    this.sink.writeShort(v1);
                    int v2 = settings0.get(v);
                    this.sink.writeInt(v2);
                }
            }
            this.sink.flush();
        }
    }

    public void synReply(boolean z, int v, List list0) throws IOException {
    }

    public void synStream(boolean z, int v, int v1, List list0) throws IOException {
    }

    public void windowUpdate(int v, long v1) throws IOException {
    }

    private void writeContinuationFrames(int v, long v1) throws IOException {
        while(v1 > 0L) {
            int v2 = (int)Math.min(this.maxFrameSize, v1);
            v1 -= (long)v2;
            this.frameHeader(v, v2, 9, ((byte)(v1 == 0L ? 4 : 0)));
            this.sink.write(this.hpackBuffer, ((long)v2));
        }
    }

    private static void writeMedium(BufferedSink bufferedSink0, int v) throws IOException {
    }
}

