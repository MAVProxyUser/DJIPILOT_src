package okio;

import java.io.IOException;
import java.security.MessageDigest;
import javax.crypto.Mac;

public final class HashingSink extends ForwardingSink {
    private final Mac mac;
    private final MessageDigest messageDigest;

    private HashingSink(Sink sink0, String s) {
    }

    private HashingSink(Sink sink0, ByteString byteString0, String s) {
    }

    public final ByteString hash() {
    }

    public static HashingSink hmacSha1(Sink sink0, ByteString byteString0) {
    }

    public static HashingSink hmacSha256(Sink sink0, ByteString byteString0) {
    }

    public static HashingSink hmacSha512(Sink sink0, ByteString byteString0) {
    }

    public static HashingSink md5(Sink sink0) {
    }

    public static HashingSink sha1(Sink sink0) {
    }

    public static HashingSink sha256(Sink sink0) {
    }

    public static HashingSink sha512(Sink sink0) {
    }

    @Override  // okio.ForwardingSink
    public void write(Buffer buffer0, long v) throws IOException {
    }
}

