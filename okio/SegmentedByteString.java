package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

final class SegmentedByteString extends ByteString {
    final transient int[] directory;
    final transient byte[][] segments;

    SegmentedByteString(Buffer buffer0, int v) {
    }

    @Override  // okio.ByteString
    public ByteBuffer asByteBuffer() {
    }

    @Override  // okio.ByteString
    public String base64() {
        return this.toByteString().base64();
    }

    @Override  // okio.ByteString
    public String base64Url() {
    }

    @Override  // okio.ByteString
    public boolean equals(Object object0) {
    }

    @Override  // okio.ByteString
    public byte getByte(int v) {
        Util.checkOffsetAndCount(this.directory[this.segments.length - 1], v, 1L);
        int v1 = this.segment(v);
        return v1 == 0 ? this.segments[0][v + this.directory[this.segments.length]] : this.segments[v1][v - this.directory[v1 - 1] + this.directory[this.segments.length + v1]];
    }

    @Override  // okio.ByteString
    public int hashCode() {
    }

    @Override  // okio.ByteString
    public String hex() {
    }

    @Override  // okio.ByteString
    public ByteString hmacSha1(ByteString byteString0) {
    }

    @Override  // okio.ByteString
    public ByteString hmacSha256(ByteString byteString0) {
        return this.toByteString().hmacSha256(byteString0);
    }

    @Override  // okio.ByteString
    public int indexOf(byte[] arr_b, int v) {
    }

    @Override  // okio.ByteString
    byte[] internalArray() {
    }

    @Override  // okio.ByteString
    public int lastIndexOf(byte[] arr_b, int v) {
    }

    @Override  // okio.ByteString
    public ByteString md5() {
    }

    @Override  // okio.ByteString
    public boolean rangeEquals(int v, ByteString byteString0, int v1, int v2) {
    }

    @Override  // okio.ByteString
    public boolean rangeEquals(int v, byte[] arr_b, int v1, int v2) {
    }

    private int segment(int v) {
    }

    @Override  // okio.ByteString
    public ByteString sha1() {
    }

    @Override  // okio.ByteString
    public ByteString sha256() {
        return this.toByteString().sha256();
    }

    @Override  // okio.ByteString
    public int size() {
        return this.directory[this.segments.length - 1];
    }

    @Override  // okio.ByteString
    public String string(Charset charset0) {
    }

    @Override  // okio.ByteString
    public ByteString substring(int v) {
    }

    @Override  // okio.ByteString
    public ByteString substring(int v, int v1) {
    }

    @Override  // okio.ByteString
    public ByteString toAsciiLowercase() {
    }

    @Override  // okio.ByteString
    public ByteString toAsciiUppercase() {
    }

    @Override  // okio.ByteString
    public byte[] toByteArray() {
        byte[] arr_b = new byte[this.directory[this.segments.length - 1]];
        int v = 0;
        for(int v1 = 0; v < this.segments.length; v1 = v3) {
            int v2 = this.directory[this.segments.length + v];
            int v3 = this.directory[v];
            System.arraycopy(this.segments[v], v2, arr_b, v1, v3 - v1);
            ++v;
        }
        return arr_b;
    }

    private ByteString toByteString() {
    }

    @Override  // okio.ByteString
    public String toString() {
        return this.toByteString().toString();
    }

    @Override  // okio.ByteString
    public String utf8() {
    }

    @Override  // okio.ByteString
    public void write(OutputStream outputStream0) throws IOException {
    }

    @Override  // okio.ByteString
    void write(Buffer buffer0) {
    }

    private Object writeReplace() {
    }
}

