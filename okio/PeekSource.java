package okio;

import java.io.IOException;

final class PeekSource implements Source {
    private final Buffer buffer;
    private boolean closed;
    private int expectedPos;
    private Segment expectedSegment;
    private long pos;
    private final BufferedSource upstream;

    PeekSource(BufferedSource bufferedSource0) {
    }

    @Override  // okio.Source
    public void close() throws IOException {
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) throws IOException {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(!this.closed) {
                if(this.expectedSegment != null && (this.expectedSegment != this.buffer.head || this.expectedPos != this.buffer.head.pos)) {
                    throw new IllegalStateException("Peek source is invalid because upstream source was used");
                }
                if(v1 == 0) {
                    return 0L;
                }
                if(!this.upstream.request(this.pos + 1L)) {
                    return -1L;
                }
                if(this.expectedSegment == null && this.buffer.head != null) {
                    this.expectedSegment = this.buffer.head;
                    this.expectedPos = this.buffer.head.pos;
                }
                long v2 = Math.min(v, this.buffer.size - this.pos);
                this.buffer.copyTo(buffer0, this.pos, v2);
                this.pos += v2;
                return v2;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("byteCount < 0: " + v);
    }

    @Override  // okio.Source
    public Timeout timeout() {
    }
}

