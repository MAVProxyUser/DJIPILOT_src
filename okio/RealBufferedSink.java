package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

final class RealBufferedSink implements BufferedSink {
    public final Buffer buffer;
    boolean closed;
    public final Sink sink;

    RealBufferedSink(Sink sink0) {
        this.buffer = new Buffer();
        if(sink0 != null) {
            this.sink = sink0;
            return;
        }
        throw new NullPointerException("sink == null");
    }

    @Override  // okio.BufferedSink
    public Buffer buffer() {
        return this.buffer;
    }

    @Override  // okio.Sink
    public void close() throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink emit() throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink emitCompleteSegments() throws IOException {
        if(!this.closed) {
            long v = this.buffer.completeSegmentByteCount();
            if(v > 0L) {
                this.sink.write(this.buffer, v);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override  // okio.BufferedSink
    public void flush() throws IOException {
    }

    @Override
    public boolean isOpen() {
    }

    @Override  // okio.BufferedSink
    public OutputStream outputStream() {

        class okio.RealBufferedSink.1 extends OutputStream {
            okio.RealBufferedSink.1() {
                RealBufferedSink.this = realBufferedSink0;
                super();
            }

            @Override
            public void close() throws IOException {
            }

            @Override
            public void flush() throws IOException {
            }

            @Override
            public String toString() {
            }

            @Override
            public void write(int v) throws IOException {
                if(!RealBufferedSink.this.closed) {
                    RealBufferedSink.this.buffer.writeByte(((int)(((byte)v))));
                    RealBufferedSink.this.emitCompleteSegments();
                    return;
                }
                throw new IOException("closed");
            }

            @Override
            public void write(byte[] arr_b, int v, int v1) throws IOException {
            }
        }

    }

    @Override  // okio.Sink
    public Timeout timeout() {
    }

    @Override
    public String toString() {
    }

    @Override
    public int write(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(Source source0, long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(byte[] arr_b) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // okio.Sink
    public void write(Buffer buffer0, long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public long writeAll(Source source0) throws IOException {
        if(source0 != null) {
            long v = 0L;
            while(true) {
                long v1 = source0.read(this.buffer, 0x2000L);
                if(v1 == -1L) {
                    return v;
                }
                v += v1;
                this.emitCompleteSegments();
            }
            return v;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeByte(int v) throws IOException {
        if(!this.closed) {
            this.buffer.writeByte(v);
            return this.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeDecimalLong(long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeHexadecimalUnsignedLong(long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeInt(int v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeIntLe(int v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeLong(long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeLongLe(long v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeShort(int v) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeShortLe(int v) throws IOException {
        if(!this.closed) {
            this.buffer.writeShortLe(v);
            return this.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeString(String s, int v, int v1, Charset charset0) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeString(String s, Charset charset0) throws IOException {
        if(!this.closed) {
            this.buffer.writeString(s, charset0);
            return this.emitCompleteSegments();
        }
        throw new IllegalStateException("closed");
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8(String s) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8(String s, int v, int v1) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8CodePoint(int v) throws IOException {
    }
}

