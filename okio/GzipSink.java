package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

public final class GzipSink implements Sink {
    private boolean closed;
    private final CRC32 crc;
    private final Deflater deflater;
    private final DeflaterSink deflaterSink;
    private final BufferedSink sink;

    public GzipSink(Sink sink0) {
    }

    @Override  // okio.Sink
    public void close() throws IOException {
    }

    public final Deflater deflater() {
        return this.deflater;
    }

    @Override  // okio.Sink
    public void flush() throws IOException {
    }

    @Override  // okio.Sink
    public Timeout timeout() {
    }

    private void updateCrc(Buffer buffer0, long v) {
    }

    @Override  // okio.Sink
    public void write(Buffer buffer0, long v) throws IOException {
    }

    private void writeFooter() throws IOException {
    }

    private void writeHeader() {
    }
}

