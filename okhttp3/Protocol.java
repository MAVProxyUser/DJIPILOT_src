package okhttp3;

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
        Protocol.HTTP_1_0 = new Protocol("HTTP_1_0", 0, "http/1.0");
        Protocol.HTTP_1_1 = new Protocol("HTTP_1_1", 1, "http/1.1");
        Protocol.SPDY_3 = new Protocol("SPDY_3", 2, "spdy/3.1");
        Protocol.HTTP_2 = new Protocol("HTTP_2", 3, "h2");
        Protocol.H2_PRIOR_KNOWLEDGE = new Protocol("H2_PRIOR_KNOWLEDGE", 4, "h2_prior_knowledge");
        Protocol.QUIC = new Protocol("QUIC", 5, "quic");
        Protocol.$VALUES = new Protocol[]{Protocol.HTTP_1_0, Protocol.HTTP_1_1, Protocol.SPDY_3, Protocol.HTTP_2, Protocol.H2_PRIOR_KNOWLEDGE, Protocol.QUIC};
    }

    private Protocol(String s, int v, String s1) {
    }

    public static Protocol get(String s) throws IOException {
    }

    @Override
    public String toString() {
    }

    public static Protocol valueOf(String s) {
        return (Protocol)Enum.valueOf(Protocol.class, s);
    }

    public static Protocol[] values() {
    }
}

