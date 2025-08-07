package dji.thirdparty.okhttp3.internal.http2;

import okio.ByteString;

public final class Header {
    public static final ByteString PSEUDO_PREFIX;
    public static final ByteString RESPONSE_STATUS;
    public static final ByteString TARGET_AUTHORITY;
    public static final ByteString TARGET_METHOD;
    public static final ByteString TARGET_PATH;
    public static final ByteString TARGET_SCHEME;
    final int hpackSize;
    public final ByteString name;
    public final ByteString value;

    static {
        Header.PSEUDO_PREFIX = ByteString.encodeUtf8(":");
        Header.RESPONSE_STATUS = ByteString.encodeUtf8(":status");
        Header.TARGET_METHOD = ByteString.encodeUtf8(":method");
        Header.TARGET_PATH = ByteString.encodeUtf8(":path");
        Header.TARGET_SCHEME = ByteString.encodeUtf8(":scheme");
        Header.TARGET_AUTHORITY = ByteString.encodeUtf8(":authority");
    }

    public Header(String s, String s1) {
    }

    public Header(ByteString byteString0, String s) {
        this(byteString0, ByteString.encodeUtf8(s));
    }

    public Header(ByteString byteString0, ByteString byteString1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

