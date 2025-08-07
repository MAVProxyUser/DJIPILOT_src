package okhttp3.internal.ws;

import java.io.IOException;
import java.util.Random;
import okio.Buffer.UnsafeCursor;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Sink;
import okio.Timeout;

final class WebSocketWriter {
    final class FrameSink implements Sink {
        boolean closed;
        long contentLength;
        int formatOpcode;
        boolean isFirstFrame;

        FrameSink(WebSocketWriter webSocketWriter0) {
        }

        @Override  // okio.Sink
        public void close() throws IOException {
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

    boolean activeWriter;
    final Buffer buffer;
    final FrameSink frameSink;
    final boolean isClient;
    private final UnsafeCursor maskCursor;
    private final byte[] maskKey;
    final Random random;
    final BufferedSink sink;
    final Buffer sinkBuffer;
    boolean writerClosed;

    WebSocketWriter(boolean z, BufferedSink bufferedSink0, Random random0) {
    }

    Sink newMessageSink(int v, long v1) {
    }

    void writeClose(int v, ByteString byteString0) throws IOException {
    }

    private void writeControlFrame(int v, ByteString byteString0) throws IOException {
    }

    void writeMessageFrame(int v, long v1, boolean z, boolean z1) throws IOException {
    }

    void writePing(ByteString byteString0) throws IOException {
        this.writeControlFrame(9, byteString0);
    }

    void writePong(ByteString byteString0) throws IOException {
    }
}

