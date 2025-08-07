package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.List;

public final class Buffer implements Cloneable, ByteChannel, BufferedSink, BufferedSource {
    public static final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public int end;
        public long offset;
        public boolean readWrite;
        private Segment segment;
        public int start;

        @Override
        public void close() {
            if(this.buffer != null) {
                this.buffer = null;
                this.segment = null;
                this.offset = -1L;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final long expandBuffer(int v) {
        }

        public final int next() {
        }

        public final long resizeBuffer(long v) {
        }

        public final int seek(long v) {
            int v1 = Long.compare(v, -1L);
            if(v1 >= 0 && v <= this.buffer.size) {
                if(v1 != 0 && v != this.buffer.size) {
                    long v2 = 0L;
                    long v3 = this.buffer.size;
                    Segment segment0 = this.buffer.head;
                    Segment segment1 = this.buffer.head;
                    Segment segment2 = this.segment;
                    if(segment2 != null) {
                        long v4 = this.offset - ((long)(this.start - segment2.pos));
                        if(v4 > v) {
                            segment1 = this.segment;
                            v3 = v4;
                        }
                        else {
                            segment0 = this.segment;
                            v2 = v4;
                        }
                    }
                    if(v3 - v > v - v2) {
                        while(v >= ((long)(segment0.limit - segment0.pos)) + v2) {
                            v2 += (long)(segment0.limit - segment0.pos);
                            segment0 = segment0.next;
                        }
                    }
                    else {
                        v2 = v3;
                        segment0 = segment1;
                        while(v2 > v) {
                            segment0 = segment0.prev;
                            v2 -= (long)(segment0.limit - segment0.pos);
                        }
                    }
                    if((this.readWrite) && (segment0.shared)) {
                        Segment segment3 = segment0.unsharedCopy();
                        if(this.buffer.head == segment0) {
                            this.buffer.head = segment3;
                        }
                        segment0 = segment0.push(segment3);
                        segment0.prev.pop();
                    }
                    this.segment = segment0;
                    this.offset = v;
                    this.data = segment0.data;
                    this.start = segment0.pos + ((int)(v - v2));
                    this.end = segment0.limit;
                    return this.end - this.start;
                }
                this.segment = null;
                this.offset = v;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", v, ((long)this.buffer.size)));
        }
    }

    private static final byte[] DIGITS;
    static final int REPLACEMENT_CHARACTER;
    Segment head;
    long size;

    static {
    }

    @Override  // okio.BufferedSink, okio.BufferedSource
    public Buffer buffer() {
        return this;
    }

    public final void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public Buffer clone() {
    }

    @Override  // okio.Sink, okio.Source
    public void close() {
    }

    public final long completeSegmentByteCount() {
        long v = this.size;
        if(v == 0L) {
            return 0L;
        }
        Segment segment0 = this.head.prev;
        return segment0.limit >= 0x2000 || !segment0.owner ? v : v - ((long)(segment0.limit - segment0.pos));
    }

    public final Buffer copyTo(OutputStream outputStream0) throws IOException {
    }

    public final Buffer copyTo(OutputStream outputStream0, long v, long v1) throws IOException {
        if(outputStream0 != null) {
            Util.checkOffsetAndCount(this.size, v, v1);
            if(v1 == 0L) {
                return this;
            }
            Segment segment0;
            for(segment0 = this.head; v >= ((long)(segment0.limit - segment0.pos)); segment0 = segment0.next) {
                v -= (long)(segment0.limit - segment0.pos);
            }
            while(v1 > 0L) {
                int v2 = (int)(((long)segment0.pos) + v);
                int v3 = (int)Math.min(segment0.limit - v2, v1);
                outputStream0.write(segment0.data, v2, v3);
                v1 -= (long)v3;
                segment0 = segment0.next;
                v = 0L;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public final Buffer copyTo(Buffer buffer0, long v, long v1) {
    }

    private ByteString digest(String s) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink emit() {
    }

    public Buffer emitCompleteSegments() {
    }

    @Override  // okio.BufferedSink
    public BufferedSink emitCompleteSegments() throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // okio.BufferedSource
    public boolean exhausted() {
    }

    @Override  // okio.BufferedSink
    public void flush() {
    }

    @Override  // okio.BufferedSource
    public Buffer getBuffer() {
    }

    public final byte getByte(long v) {
    }

    @Override
    public int hashCode() {
    }

    private ByteString hmac(String s, ByteString byteString0) {
    }

    public final ByteString hmacSha1(ByteString byteString0) {
    }

    public final ByteString hmacSha256(ByteString byteString0) {
    }

    public final ByteString hmacSha512(ByteString byteString0) {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b) {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b, long v) {
    }

    @Override  // okio.BufferedSource
    public long indexOf(byte b, long v, long v1) {
    }

    @Override  // okio.BufferedSource
    public long indexOf(ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOf(ByteString byteString0, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public long indexOfElement(ByteString byteString0) {
    }

    @Override  // okio.BufferedSource
    public long indexOfElement(ByteString byteString0, long v) {
    }

    @Override  // okio.BufferedSource
    public InputStream inputStream() {
        return new InputStream() {
            @Override
            public int available() {
            }

            @Override
            public void close() {
            }

            @Override
            public int read() {
            }

            @Override
            public int read(byte[] arr_b, int v, int v1) {
            }

            @Override
            public String toString() {
            }
        };
    }

    @Override
    public boolean isOpen() {
    }

    public final ByteString md5() {
    }

    @Override  // okio.BufferedSink
    public OutputStream outputStream() {
        return new OutputStream() {
            @Override
            public void close() {
            }

            @Override
            public void flush() {
            }

            @Override
            public String toString() {
                return Buffer.this + ".outputStream()";
            }

            @Override
            public void write(int v) {
            }

            @Override
            public void write(byte[] arr_b, int v, int v1) {
            }
        };
    }

    @Override  // okio.BufferedSource
    public BufferedSource peek() {
        return Okio.buffer(new PeekSource(this));
    }

    private boolean rangeEquals(Segment segment0, int v, ByteString byteString0, int v1, int v2) {
    }

    @Override  // okio.BufferedSource
    public boolean rangeEquals(long v, ByteString byteString0) {
    }

    @Override  // okio.BufferedSource
    public boolean rangeEquals(long v, ByteString byteString0, int v1, int v2) {
    }

    @Override
    public int read(ByteBuffer byteBuffer0) throws IOException {
        Segment segment0 = this.head;
        if(segment0 == null) {
            return -1;
        }
        int v = Math.min(byteBuffer0.remaining(), segment0.limit - segment0.pos);
        byteBuffer0.put(segment0.data, segment0.pos, v);
        segment0.pos += v;
        this.size -= (long)v;
        if(segment0.pos == segment0.limit) {
            this.head = segment0.pop();
            SegmentPool.recycle(segment0);
        }
        return v;
    }

    @Override  // okio.BufferedSource
    public int read(byte[] arr_b) {
    }

    @Override  // okio.BufferedSource
    public int read(byte[] arr_b, int v, int v1) {
    }

    @Override  // okio.Source
    public long read(Buffer buffer0, long v) {
        if(buffer0 != null) {
            if(v >= 0L) {
                long v1 = this.size;
                if(v1 == 0L) {
                    return -1L;
                }
                if(v > v1) {
                    v = v1;
                }
                buffer0.write(this, v);
                return v;
            }
            throw new IllegalArgumentException("byteCount < 0: " + v);
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override  // okio.BufferedSource
    public long readAll(Sink sink0) throws IOException {
    }

    public final UnsafeCursor readAndWriteUnsafe() {
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor buffer$UnsafeCursor0) {
    }

    @Override  // okio.BufferedSource
    public byte readByte() {
    }

    @Override  // okio.BufferedSource
    public byte[] readByteArray() {
    }

    @Override  // okio.BufferedSource
    public byte[] readByteArray(long v) throws EOFException {
    }

    @Override  // okio.BufferedSource
    public ByteString readByteString() {
    }

    @Override  // okio.BufferedSource
    public ByteString readByteString(long v) throws EOFException {
    }

    @Override  // okio.BufferedSource
    public long readDecimalLong() {
        long v = 0L;
        if(this.size != 0L) {
            int v1 = 0;
            long v2 = -7L;
            int v3 = 0;
            int v4 = 0;
            do {
                Segment segment0 = this.head;
                byte[] arr_b = segment0.data;
                int v5 = segment0.pos;
                int v6 = segment0.limit;
                while(v5 < v6) {
                    int v7 = arr_b[v5];
                    if(v7 >= 0x30 && v7 <= 57) {
                        int v8 = Long.compare(v, -922337203685477580L);
                        if(v8 >= 0 && (v8 != 0 || ((long)(0x30 - v7)) >= v2)) {
                            v = v * 10L + ((long)(0x30 - v7));
                            ++v5;
                            ++v1;
                            continue;
                        }
                        Buffer buffer0 = new Buffer().writeDecimalLong(v).writeByte(v7);
                        if(v3 == 0) {
                            buffer0.readByte();
                        }
                        throw new NumberFormatException("Number too large: ");
                    }
                    if(v7 == 45 && v1 == 0) {
                        --v2;
                        v3 = 1;
                        ++v5;
                        ++v1;
                        continue;
                    }
                    if(v1 != 0) {
                        v4 = 1;
                        break;
                    }
                    throw new NumberFormatException("Expected leading [0-9] or \'-\' character but was 0x" + Integer.toHexString(v7));
                }
                if(v5 == v6) {
                    this.head = segment0.pop();
                    SegmentPool.recycle(segment0);
                }
                else {
                    segment0.pos = v5;
                }
            }
            while(v4 == 0 && this.head != null);
            this.size -= (long)v1;
            return v3 == 0 ? -v : v;
        }
        throw new IllegalStateException("size == 0");
    }

    private void readFrom(InputStream inputStream0, long v, boolean z) throws IOException {
    }

    public final Buffer readFrom(InputStream inputStream0) throws IOException {
    }

    public final Buffer readFrom(InputStream inputStream0, long v) throws IOException {
    }

    @Override  // okio.BufferedSource
    public void readFully(Buffer buffer0, long v) throws EOFException {
    }

    @Override  // okio.BufferedSource
    public void readFully(byte[] arr_b) throws EOFException {
        int v = 0;
        while(v < arr_b.length) {
            int v1 = this.read(arr_b, v, arr_b.length - v);
            if(v1 != -1) {
                v += v1;
                continue;
            }
            throw new EOFException();
        }
    }

    @Override  // okio.BufferedSource
    public long readHexadecimalUnsignedLong() {
    }

    @Override  // okio.BufferedSource
    public int readInt() {
    }

    @Override  // okio.BufferedSource
    public int readIntLe() {
    }

    @Override  // okio.BufferedSource
    public long readLong() {
    }

    @Override  // okio.BufferedSource
    public long readLongLe() {
        return Util.reverseBytesLong(this.readLong());
    }

    @Override  // okio.BufferedSource
    public short readShort() {
    }

    @Override  // okio.BufferedSource
    public short readShortLe() {
        return Util.reverseBytesShort(this.readShort());
    }

    @Override  // okio.BufferedSource
    public String readString(long v, Charset charset0) throws EOFException {
    }

    @Override  // okio.BufferedSource
    public String readString(Charset charset0) {
    }

    public final UnsafeCursor readUnsafe() {
    }

    public final UnsafeCursor readUnsafe(UnsafeCursor buffer$UnsafeCursor0) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    @Override  // okio.BufferedSource
    public String readUtf8() {
    }

    @Override  // okio.BufferedSource
    public String readUtf8(long v) throws EOFException {
        return this.readString(v, Util.UTF_8);
    }

    @Override  // okio.BufferedSource
    public int readUtf8CodePoint() throws EOFException {
        int v4;
        int v3;
        int v2;
        if(this.size != 0L) {
            int v = this.getByte(0L);
            int v1 = 1;
            if((v & 0x80) == 0) {
                v2 = v & 0x7F;
                v3 = 1;
                v4 = 0;
                goto label_22;
            }
            if((v & 0xE0) == 0xC0) {
                v2 = v & 0x1F;
                v3 = 2;
                v4 = 0x80;
                goto label_22;
            }
            if((v & 0xF0) == 0xE0) {
                v2 = v & 15;
                v3 = 3;
                v4 = 0x800;
                goto label_22;
            }
            if((v & 0xF8) == 0xF0) {
                v2 = v & 7;
                v3 = 4;
                v4 = 0x10000;
            label_22:
                if(this.size >= ((long)v3)) {
                    while(v1 < v3) {
                        int v5 = this.getByte(((long)v1));
                        if((v5 & 0xC0) == 0x80) {
                            v2 = v2 << 6 | v5 & 0x3F;
                            ++v1;
                            continue;
                        }
                        this.skip(((long)v1));
                        return 0xFFFD;
                    }
                    this.skip(((long)v3));
                    if(v2 > 0x10FFFF) {
                        return 0xFFFD;
                    }
                    if(v2 >= 0xD800 && v2 <= 0xDFFF) {
                        return 0xFFFD;
                    }
                    return v2 >= v4 ? v2 : 0xFFFD;
                }
                throw new EOFException("size < " + v3 + ": " + this.size + " (to read code point prefixed 0x" + Integer.toHexString(v) + ")");
            }
            this.skip(1L);
            return 0xFFFD;
        }
        throw new EOFException();
    }

    @Override  // okio.BufferedSource
    public String readUtf8Line() throws EOFException {
    }

    String readUtf8Line(long v) throws EOFException {
        if(v > 0L && this.getByte(v - 1L) == 13) {
            String s = this.readUtf8(v - 1L);
            this.skip(2L);
            return s;
        }
        String s1 = this.readUtf8(v);
        this.skip(1L);
        return s1;
    }

    @Override  // okio.BufferedSource
    public String readUtf8LineStrict() throws EOFException {
    }

    @Override  // okio.BufferedSource
    public String readUtf8LineStrict(long v) throws EOFException {
    }

    @Override  // okio.BufferedSource
    public boolean request(long v) {
    }

    @Override  // okio.BufferedSource
    public void require(long v) throws EOFException {
    }

    List segmentSizes() {
    }

    @Override  // okio.BufferedSource
    public int select(Options options0) {
    }

    int selectPrefix(Options options0, boolean z) {
        int v10;
        int v7;
        int v5;
        Segment segment0 = this.head;
        if(segment0 == null) {
            return z ? -2 : options0.indexOf(ByteString.EMPTY);
        }
        int[] arr_v = options0.trie;
        int v = segment0.pos;
        int v1 = segment0.limit;
        int v2 = -1;
        Segment segment1 = segment0;
        byte[] arr_b = segment0.data;
        int v3 = 0;
    alab1:
        while(true) {
            int v4 = arr_v[v3];
            v5 = v3 + 2;
            int v6 = arr_v[v3 + 1];
            if(v6 != -1) {
                v2 = v6;
            }
            if(segment1 == null) {
                return z ? -2 : v2;
            }
            if(v4 < 0) {
                while(true) {
                    v7 = v + 1;
                    if((arr_b[v] & 0xFF) != arr_v[v5]) {
                        return v2;
                    }
                    int v8 = v5 + 1 == v5 + v4 * -1 ? 1 : 0;
                    if(v7 == v1) {
                        Segment segment2 = segment1.next;
                        int v9 = segment2.pos;
                        arr_b = segment2.data;
                        v1 = segment2.limit;
                        if(segment2 == segment0) {
                            if(v8 == 0) {
                                return z ? -2 : v2;
                            }
                            v7 = v9;
                            segment1 = null;
                            goto label_34;
                        }
                        segment1 = segment2;
                        v7 = v9;
                    }
                label_34:
                    if(v8 != 0) {
                        v10 = arr_v[v5 + 1];
                        goto label_56;
                    }
                    v = v7;
                    ++v5;
                }
            }
            int v11 = arr_b[v] & 0xFF;
            while(true) {
            label_41:
                if(v5 == v5 + v4) {
                    return v2;
                }
                if(v11 != arr_v[v5]) {
                    break alab1;
                }
                v10 = arr_v[v5 + v4];
                if(v + 1 == v1) {
                    Segment segment3 = segment1.next;
                    v7 = segment3.pos;
                    v1 = segment3.limit;
                    arr_b = segment3.data;
                    segment1 = segment3 == segment0 ? null : segment3;
                }
                else {
                    v7 = v + 1;
                }
            label_56:
                if(v10 >= 0) {
                    return v10;
                }
                v = v7;
                v3 = -v10;
                break;
            }
        }
        ++v5;
        goto label_41;
    }

    public final ByteString sha1() {
    }

    public final ByteString sha256() {
    }

    public final ByteString sha512() {
    }

    public final long size() {
    }

    @Override  // okio.BufferedSource
    public void skip(long v) throws EOFException {
    }

    public final ByteString snapshot() {
    }

    public final ByteString snapshot(int v) {
    }

    @Override  // okio.Sink, okio.Source
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override
    public String toString() {
    }

    Segment writableSegment(int v) {
    }

    @Override
    public int write(ByteBuffer byteBuffer0) throws IOException {
        if(byteBuffer0 != null) {
            int v = byteBuffer0.remaining();
            int v1 = v;
            while(v1 > 0) {
                Segment segment0 = this.writableSegment(1);
                int v2 = Math.min(v1, 0x2000 - segment0.limit);
                byteBuffer0.get(segment0.data, segment0.limit, v2);
                v1 -= v2;
                segment0.limit += v2;
            }
            this.size += (long)v;
            return v;
        }
        throw new IllegalArgumentException("source == null");
    }

    public Buffer write(ByteString byteString0) {
    }

    public Buffer write(byte[] arr_b) {
    }

    public Buffer write(byte[] arr_b, int v, int v1) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(ByteString byteString0) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(Source source0, long v) throws IOException {
        while(v > 0L) {
            long v1 = source0.read(this, v);
            if(v1 != -1L) {
                v -= v1;
                continue;
            }
            throw new EOFException();
        }
        return this;
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(byte[] arr_b) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink write(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // okio.Sink
    public void write(Buffer buffer0, long v) {
    }

    @Override  // okio.BufferedSink
    public long writeAll(Source source0) throws IOException {
    }

    public Buffer writeByte(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeByte(int v) throws IOException {
    }

    public Buffer writeDecimalLong(long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 == 0) {
            return this.writeByte(0x30);
        }
        int v2 = 0;
        int v3 = 1;
        if(v1 < 0) {
            v = -v;
            if(v < 0L) {
                return this.writeUtf8("-9223372036854775808");
            }
            v2 = 1;
        }
        if(v >= 100000000L) {
            if(v >= 1000000000000L) {
                if(v >= 1000000000000000L) {
                    if(v >= 100000000000000000L) {
                        v3 = v >= 1000000000000000000L ? 19 : 18;
                    }
                    else if(v < 10000000000000000L) {
                        v3 = 16;
                    }
                    else {
                        v3 = 17;
                    }
                }
                else if(v < 10000000000000L) {
                    v3 = 13;
                }
                else if(v < 100000000000000L) {
                    v3 = 14;
                }
                else {
                    v3 = 15;
                }
            }
            else if(v >= 10000000000L) {
                v3 = v < 100000000000L ? 11 : 12;
            }
            else if(v < 1000000000L) {
                v3 = 9;
            }
            else {
                v3 = 10;
            }
        }
        else if(v >= 10000L) {
            if(v >= 1000000L) {
                v3 = v < 10000000L ? 7 : 8;
            }
            else if(v < 100000L) {
                v3 = 5;
            }
            else {
                v3 = 6;
            }
        }
        else if(v >= 100L) {
            v3 = v < 1000L ? 3 : 4;
        }
        else if(v >= 10L) {
            v3 = 2;
        }
        if(v2 != 0) {
            ++v3;
        }
        Segment segment0 = this.writableSegment(v3);
        byte[] arr_b = segment0.data;
        int v4 = segment0.limit + v3;
        while(v != 0L) {
            --v4;
            arr_b[v4] = Buffer.DIGITS[((int)(v % 10L))];
            v /= 10L;
        }
        if(v2 != 0) {
            arr_b[v4 - 1] = 45;
        }
        segment0.limit += v3;
        this.size += (long)v3;
        return this;
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeDecimalLong(long v) throws IOException {
    }

    public Buffer writeHexadecimalUnsignedLong(long v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeHexadecimalUnsignedLong(long v) throws IOException {
    }

    public Buffer writeInt(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeInt(int v) throws IOException {
    }

    public Buffer writeIntLe(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeIntLe(int v) throws IOException {
        return this.writeIntLe(v);
    }

    public Buffer writeLong(long v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeLong(long v) throws IOException {
        return this.writeLong(v);
    }

    public Buffer writeLongLe(long v) {
        return this.writeLong(Util.reverseBytesLong(v));
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeLongLe(long v) throws IOException {
    }

    public Buffer writeShort(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeShort(int v) throws IOException {
    }

    public Buffer writeShortLe(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeShortLe(int v) throws IOException {
    }

    public Buffer writeString(String s, int v, int v1, Charset charset0) {
    }

    public Buffer writeString(String s, Charset charset0) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeString(String s, int v, int v1, Charset charset0) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeString(String s, Charset charset0) throws IOException {
    }

    public final Buffer writeTo(OutputStream outputStream0) throws IOException {
    }

    public final Buffer writeTo(OutputStream outputStream0, long v) throws IOException {
    }

    public Buffer writeUtf8(String s) {
    }

    public Buffer writeUtf8(String s, int v, int v1) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8(String s) throws IOException {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8(String s, int v, int v1) throws IOException {
    }

    public Buffer writeUtf8CodePoint(int v) {
    }

    @Override  // okio.BufferedSink
    public BufferedSink writeUtf8CodePoint(int v) throws IOException {
    }
}

