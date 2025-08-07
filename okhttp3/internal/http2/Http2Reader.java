package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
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
        Http2Reader.logger = Logger.getLogger(Http2.class.getName());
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
    }

    static int readMedium(BufferedSource bufferedSource0) throws IOException {
    }

    private void readPing(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readPriority(Handler http2Reader$Handler0, int v) throws IOException {
        int v1 = this.source.readInt();
        http2Reader$Handler0.priority(v, v1 & 0x7FFFFFFF, (this.source.readByte() & 0xFF) + 1, (0x80000000 & v1) != 0);
    }

    private void readPriority(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readPushPromise(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
        int v2 = 0;
        if(v1 != 0) {
            if((b & 8) != 0) {
                v2 = (short)(this.source.readByte() & 0xFF);
            }
            http2Reader$Handler0.pushPromise(v1, this.source.readInt() & 0x7FFFFFFF, this.readHeaderBlock(Http2Reader.lengthWithoutPadding(v - 4, b, ((short)v2)), ((short)v2), b, v1));
            return;
        }
        throw Http2.ioException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    private void readRstStream(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readSettings(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }

    private void readWindowUpdate(Handler http2Reader$Handler0, int v, byte b, int v1) throws IOException {
    }
}

