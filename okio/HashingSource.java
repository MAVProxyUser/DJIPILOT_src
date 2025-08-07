package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;

public final class HashingSource extends ForwardingSource {
    private final Mac mac;
    private final MessageDigest messageDigest;

    private HashingSource(Source source0, String s) {
    }

    private HashingSource(Source source0, ByteString byteString0, String s) {
    }

    public final ByteString hash() {
    }

    public static HashingSource hmacSha1(Source source0, ByteString byteString0) {
    }

    public static HashingSource hmacSha256(Source source0, ByteString byteString0) {
    }

    public static HashingSource md5(Source source0) {
    }

    @Override  // okio.ForwardingSource
    public long read(Buffer buffer0, long v) throws IOException {
    }

    public static HashingSource sha1(Source source0) {
        return new HashingSource(source0, "SHA-1");
    }

    public static HashingSource sha256(Source source0) {
        return new HashingSource(source0, "SHA-256");
    }
}

