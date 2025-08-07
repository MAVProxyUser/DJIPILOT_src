package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

final class RealBufferedSource implements BufferedSource {
    public final Buffer buffer;
    boolean closed;
    public final Source source;

    RealBufferedSource(Source source0) {
    }

    @Override  // okio.BufferedSource
    public Buffer buffer() {
    }

    @Override  // okio.Source
    public void close() throws IOException {
        if(this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.buffer.clear();
    }

    @Override  // okio.BufferedSource
    public boolean exhausted() throws IOException {
    }

    @Override  // okio.BufferedSource
    public Buffer getBuffer() {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b, long v, long v1) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOf(ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOf(ByteString byteString0, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOfElement(ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOfElement(ByteString byteString0, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public InputStream inputStream() {

        class okio.RealBufferedSource.1 extends InputStream {
            okio.RealBufferedSource.1(RealBufferedSource realBufferedSource0) {
            }

            @Override
            public int available() throws IOException {
            }

            @Override
            public void close() throws IOException {
                RealBufferedSource.this.close();
            }

            @Override
            public int read() throws IOException {
            }

            @Override
            public int read(byte[] arr_b, int v, int v1) throws IOException {
            }

            @Override
            public String toString() {
            }
        }

    }

    @Override
    public boolean isOpen() {
    }

    @Override  // okio.BufferedSource
    public BufferedSource peek() {
    }

    @Override  // okio.BufferedSource
    public boolean rangeEquals(long v, ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public boolean rangeEquals(long v, ByteString byteString0, int v1, int v2) throws IOException {
    }

    @Override
    public int read(ByteBuffer byteBuffer0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public int read(byte[] arr_b) throws IOException {
    }

    @Override  // okio.BufferedSource
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long readAll(Sink sink0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public byte readByte() throws IOException {
    }

    @Override  // okio.BufferedSource
    public byte[] readByteArray() throws IOException {
    }

    @Override  // okio.BufferedSource
    public byte[] readByteArray(long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public ByteString readByteString() throws IOException {
    }

    @Override  // okio.BufferedSource
    public ByteString readByteString(long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long readDecimalLong() throws IOException {
    }

    @Override  // okio.BufferedSource
    public void readFully(Buffer buffer0, long v) throws IOException {
        try {
            this.require(v);
        }
        catch(EOFException eOFException0) {
            buffer0.writeAll(this.buffer);
            throw eOFException0;
        }
        this.buffer.readFully(buffer0, v);
    }

    @Override  // okio.BufferedSource
    public void readFully(byte[] arr_b) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long readHexadecimalUnsignedLong() throws IOException {
    }

    @Override  // okio.BufferedSource
    public int readInt() throws IOException {
    }

    @Override  // okio.BufferedSource
    public int readIntLe() throws IOException {
    }

    @Override  // okio.BufferedSource
    public long readLong() throws IOException {
    }

    @Override  // okio.BufferedSource
    public long readLongLe() throws IOException {
    }

    @Override  // okio.BufferedSource
    public short readShort() throws IOException {
    }

    @Override  // okio.BufferedSource
    public short readShortLe() throws IOException {
        this.require(2L);
        return this.buffer.readShortLe();
    }

    @Override  // okio.BufferedSource
    public String readString(long v, Charset charset0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public String readString(Charset charset0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public String readUtf8() throws IOException {
    }

    @Override  // okio.BufferedSource
    public String readUtf8(long v) throws IOException {
        this.require(v);
        return this.buffer.readUtf8(v);
    }

    @Override  // okio.BufferedSource
    public int readUtf8CodePoint() throws IOException {
    }

    @Override  // okio.BufferedSource
    public String readUtf8Line() throws IOException {
    }

    @Override  // okio.BufferedSource
    public String readUtf8LineStrict() throws IOException {
        return this.readUtf8LineStrict(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // okio.BufferedSource
    public String readUtf8LineStrict(long v) throws IOException {
        if(v >= 0L) {
            long v1 = v == 0x7FFFFFFFFFFFFFFFL ? 0x7FFFFFFFFFFFFFFFL : v + 1L;
            long v2 = this.indexOf(10, 0L, v1);
            if(v2 != -1L) {
                return this.buffer.readUtf8Line(v2);
            }
            if(v1 < 0x7FFFFFFFFFFFFFFFL && (this.request(v1)) && this.buffer.getByte(v1 - 1L) == 13 && (this.request(1L + v1)) && this.buffer.getByte(v1) == 10) {
                return this.buffer.readUtf8Line(v1);
            }
            Buffer buffer0 = new Buffer();
            this.buffer.copyTo(buffer0, 0L, Math.min(0x20L, this.buffer.size()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.buffer.size(), v) + " content=" + buffer0.readByteString().hex() + '…');
        }
        throw new IllegalArgumentException("limit < 0: " + v);
    }

    @Override  // okio.BufferedSource
    public boolean request(long v) throws IOException {
        if(v >= 0L) {
            if(!this.closed) {
                while(this.buffer.size < v) {
                    if(this.source.read(this.buffer, 0x2000L) != -1L) {
                        continue;
                    }
                    return false;
                }
                return true;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("byteCount < 0: " + v);
    }

    @Override  // okio.BufferedSource
    public void require(long v) throws IOException {
        if(this.request(v)) {
            return;
        }
        throw new EOFException();
    }

    @Override  // okio.BufferedSource
    public int select(Options options0) throws IOException {
        if(!this.closed) {
            do {
                int v = this.buffer.selectPrefix(options0, true);
                if(v == -1) {
                    return -1;
                }
                if(v != -2) {
                    this.buffer.skip(((long)options0.byteStrings[v].size()));
                    return v;
                }
            }
            while(this.source.read(this.buffer, 0x2000L) != -1L);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override  // okio.BufferedSource
    public void skip(long v) throws IOException {
    }

    @Override  // okio.Source
    public Timeout timeout() {
    }

    @Override
    public String toString() {
    }
}

