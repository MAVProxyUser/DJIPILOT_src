package dji.thirdparty.okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

final class Http2Reader implements Closeable {
    static final class ContinuationSource implements Source {
        byte flags;
        int left;
        int length;
        short padding;
        private final BufferedSource source;
        int streamId;

        ContinuationSource(BufferedSource bufferedSource0) {
        }

        @Override  // okio.Source
        public void close() throws IOException {
        }

        @Override  // okio.Source
        public long read(Buffer buffer0, long v) throws IOException {
        }

        private void readContinuationHeader() throws IOException {
            int v = this.streamId;
            int v1 = Http2Reader.readMedium(this.source);
            this.left = v1;
            this.length = v1;
            int v2 = (byte)(this.source.readByte() & 0xFF);
            this.flags = (byte)(this.source.readByte() & 0xFF);
            if(Http2Reader.logger.isLoggable(Level.FINE)) {
                String s = Http2.frameLog(true, this.streamId, this.length, ((byte)v2), this.flags);
                Http2Reader.logger.fine(s);
            }
            this.streamId = this.source.readInt() & 0x7FFFFFFF;
            if(v2 == 9) {
                if(this.streamId == v) {
                    return;
                }
                throw Http2.ioException("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
            throw Http2.ioException("%s != TYPE_CONTINUATION", new Object[]{((byte)v2)});
        }

        @Override  // okio.Source
        public Timeout timeout() {
        }
    }

    interface Handler {
        void ackSettings();

        void alternateService(int arg1, String arg2, ByteString arg3, String arg4, int arg5, long arg6);

        void data(boolean arg1, int arg2, BufferedSource arg3, int arg4) throws IOException;

        void goAway(int arg1, ErrorCode arg2, ByteString arg3);

        void headers(boolean arg1, int arg2, int arg3, List arg4);

        void ping(boolean arg1, int arg2, int arg3);

        void priority(int arg1, int arg2, int arg3, boolean arg4);

        void pushPromise(int arg1, int arg2, List arg3) throws IOException;

        void rstStream(int arg1, ErrorCode arg2);

        void settings(boolean arg1, Settings arg2);

        void windowUpdate(int arg1, long arg2);
    }

    private final boolean client;
    private final ContinuationSource continuation;
    final Reader hpackReader;
    static final Logger logger;
    private final BufferedSource source;

    static {
    }

    Http2Reader(BufferedSource bufferedSource0, boolean z) {
    }

    @Override
    public void close() throws IOException {
    }

    static int lengthWithoutPadding(int v, byte b, short v1) throws IOException {
    }

    public boolean nextFrame(boolean z, Handler http2Reader$Handler0) throws IOException {
    }

    public void readConnectionPreface(Handler http2Reader$Handler0) throws IOException {
    }

    private void readData(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readGoAway(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private List readHeaderBlock(int v, short v1, byte b, int v2) throws IOException {
    }

    private void readHeaders(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
        int v2 = 0;
        if(v1 != 0) {
            if((b & 8) != 0) {
                v2 = (short)(this.source.readByte() & 0xFF);
            }
            if((b & 0x20) != 0) {
                this.readPriority(http2Reader$Handler0, v1);
                v += -5;
            }
            http2Reader$Handler0.headers((b & 1) != 0, v1, -1, this.readHeaderBlock(Http2Reader.lengthWithoutPadding(v, b, ((short)v2)), ((short)v2), b, v1));
            return;
        }
        throw Http2.ioException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    static int readMedium(BufferedSource bufferedSource0) throws IOException {
    }

    private void readPing(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readPriority(Handler http2Reader$Handler0, int v) throws IOException {
    }

    private void readPriority(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
        if(v == 5) {
            if(v1 != 0) {
                this.readPriority(http2Reader$Handler0, v1);
                return;
            }
            throw Http2.ioException("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        throw Http2.ioException("TYPE_PRIORITY length: %d != 5", new Object[]{v});
    }

    private void readPushPromise(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readRstStream(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readSettings(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readWindowUpdate(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }
}

