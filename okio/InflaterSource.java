package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public final class InflaterSource implements Source {
    private int bufferBytesHeldByInflater;
    private boolean closed;
    private final Inflater inflater;
    private final BufferedSource source;

    InflaterSource(BufferedSource bufferedSource0, Inflater inflater0) {
    }

    public InflaterSource(Source source0, Inflater inflater0) {
    }

    @Override  // okio.Source
    public void close() throws IOException {
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) throws IOException {
        int v1 = Long.compare(v, 0L);
        if(v1 >= 0) {
            if(!this.closed) {
                if(v1 == 0) {
                    return 0L;
                }
                do {
                label_5:
                    boolean z = this.refill();
                    try {
                        Segment segment0 = buffer0.writableSegment(1);
                        int v2 = this.inflater.inflate(segment0.data, segment0.limit, ((int)Math.min(v, 0x2000 - segment0.limit)));
                        if(v2 > 0) {
                            segment0.limit += v2;
                            buffer0.size += (long)v2;
                            return (long)v2;
                        }
                        if(!this.inflater.finished() && !this.inflater.needsDictionary()) {
                            if(!z) {
                                goto label_5;
                            }
                            throw new EOFException("source exhausted prematurely");
                        }
                        this.releaseInflatedBytes();
                        if(segment0.pos != segment0.limit) {
                            return -1L;
                        }
                        buffer0.head = segment0.pop();
                        SegmentPool.recycle(segment0);
                        return -1L;
                    }
                    catch(DataFormatException dataFormatException0) {
                        throw new IOException(dataFormatException0);
                    }
                }
                while(true);
                return -1L;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("byteCount < 0: " + v);
    }

    public final boolean refill() throws IOException {
    }

    private void releaseInflatedBytes() throws IOException {
        int v = this.bufferBytesHeldByInflater;
        if(v == 0) {
            return;
        }
        int v1 = v - this.inflater.getRemaining();
        this.bufferBytesHeldByInflater -= v1;
        this.source.skip(((long)v1));
    }

    @Override  // okio.Source
    public Timeout timeout() {
    }
}

