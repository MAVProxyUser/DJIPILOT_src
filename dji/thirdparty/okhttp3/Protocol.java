package dji.thirdparty.okhttp3;

import java.io.IOException;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class Protocol extends Enum {
    private static final Protocol[] $VALUES;
    public static final enum Protocol H2_PRIOR_KNOWLEDGE;
    public static final enum Protocol HTTP_1_0;
    public static final enum Protocol HTTP_1_1;
    public static final enum Protocol HTTP_2;
    public static final enum Protocol QUIC;
    public static final enum Protocol SPDY_3;
    private final String protocol;

    static {
    }

    private Protocol(String s, int v, String s1) {
    }

    public static Protocol get(String s) throws IOException {
    }

    @Override
    public String toString() {
        return this.protocol;
    }

    public static Protocol valueOf(String s) {
        return (Protocol)Enum.valueOf(Protocol.class, s);
    }

    public static Protocol[] values() {
    }
}

