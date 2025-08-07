package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public final class GzipSource implements Source {
    private static final byte FCOMMENT;
    private static final byte FEXTRA;
    private static final byte FHCRC;
    private static final byte FNAME;
    private static final byte SECTION_BODY;
    private static final byte SECTION_DONE;
    private static final byte SECTION_HEADER;
    private static final byte SECTION_TRAILER;
    private final CRC32 crc;
    private final Inflater inflater;
    private final InflaterSource inflaterSource;
    private int section;
    private final BufferedSource source;

    public GzipSource(Source source0) {
    }

    private void checkEqual(String s, int v, int v1) throws IOException {
    }

    @Override  // okio.Source
    public void close() throws IOException {
    }

    private void consumeHeader() throws IOException {
    }

    private void consumeTrailer() throws IOException {
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) throws IOException {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(v1 == 0) {
                return 0L;
            }
            if(this.section == 0) {
                this.consumeHeader();
                this.section = 1;
            }
            if(this.section == 1) {
                long v2 = buffer0.size;
                long v3 = this.inflaterSource.read(buffer0, v);
                if(v3 != -1L) {
                    this.updateCrc(buffer0, v2, v3);
                    return v3;
                }
                this.section = 2;
            }
            if(this.section == 2) {
                this.consumeTrailer();
                this.section = 3;
                if(this.source.exhausted()) {
                    return -1L;
                }
                throw new IOException("gzip finished without exhausting source");
            }
            return -1L;
        }
        throw new IllegalArgumentException("byteCount < 0: " + v);
    }

    @Override  // okio.Source
    public Timeout timeout() {
    }

    private void updateCrc(Buffer buffer0, long v, long v1) {
    }
}

