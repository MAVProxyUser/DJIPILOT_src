package okhttp3.internal.http2;

import okhttp3.Headers;
import okio.ByteString;

public final class Header {
    interface Listener {
        void onHeaders(Headers arg1);
    }

    public static final ByteString PSEUDO_PREFIX;
    public static final ByteString RESPONSE_STATUS;
    public static final String RESPONSE_STATUS_UTF8;
    public static final ByteString TARGET_AUTHORITY;
    public static final String TARGET_AUTHORITY_UTF8;
    public static final ByteString TARGET_METHOD;
    public static final String TARGET_METHOD_UTF8;
    public static final ByteString TARGET_PATH;
    public static final String TARGET_PATH_UTF8;
    public static final ByteString TARGET_SCHEME;
    public static final String TARGET_SCHEME_UTF8;
    final int hpackSize;
    public final ByteString name;
    public final ByteString value;

    static {
    }

    public Header(String s, String s1) {
    }

    public Header(ByteString byteString0, String s) {
    }

    public Header(ByteString byteString0, ByteString byteString1) {
        this.name = byteString0;
        this.value = byteString1;
        this.hpackSize = byteString0.size() + 0x20 + byteString1.size();
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return (0x20F + this.name.hashCode()) * 0x1F + this.value.hashCode();
    }

    @Override
    public String toString() {
    }
}

