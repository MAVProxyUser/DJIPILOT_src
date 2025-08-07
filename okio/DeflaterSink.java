package okio;

import java.io.IOException;
import java.util.zip.Deflater;

public final class DeflaterSink implements Sink {
    private boolean closed;
    private final Deflater deflater;
    private final BufferedSink sink;

    DeflaterSink(BufferedSink bufferedSink0, Deflater deflater0) {
    }

    public DeflaterSink(Sink sink0, Deflater deflater0) {
        this(Okio.buffer(sink0), deflater0);
    }

    @Override  // okio.Sink
    public void close() throws IOException {
    }

    private void deflate(boolean z) throws IOException {
    }

    void finishDeflate() throws IOException {
    }

    @Override  // okio.Sink
    public void flush() throws IOException {
        this.deflate(true);
        this.sink.flush();
    }

    @Override  // okio.Sink
    public Timeout timeout() {
    }

    @Override
    public String toString() {
    }

    @Override  // okio.Sink
    public void write(Buffer buffer0, long v) throws IOException {
    }
}

