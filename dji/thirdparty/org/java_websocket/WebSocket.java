package dji.thirdparty.org.java_websocket;

import dji.thirdparty.org.java_websocket.drafts.Draft;
import dji.thirdparty.org.java_websocket.framing.Framedata;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.NotYetConnectedException;

public interface WebSocket {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class READYSTATE extends Enum {
        private static final READYSTATE[] $VALUES;
        public static final enum READYSTATE CLOSED;
        public static final enum READYSTATE CLOSING;
        public static final enum READYSTATE CONNECTING;
        public static final enum READYSTATE NOT_YET_CONNECTED;
        public static final enum READYSTATE OPEN;

        static {
        }

        private READYSTATE(String s, int v) {
        }

        public static READYSTATE valueOf(String s) {
            return (READYSTATE)Enum.valueOf(READYSTATE.class, s);
        }

        public static READYSTATE[] values() {
            return (READYSTATE[])READYSTATE.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Role extends Enum {
        private static final Role[] $VALUES;
        public static final enum Role CLIENT;
        public static final enum Role SERVER;

        static {
        }

        private Role(String s, int v) {
        }

        public static Role valueOf(String s) {
        }

        public static Role[] values() {
            return (Role[])Role.$VALUES.clone();
        }
    }

    public static final int DEFAULT_PORT;
    public static final int DEFAULT_WSS_PORT;

    void close();

    void close(int arg1);

    void close(int arg1, String arg2);

    void closeConnection(int arg1, String arg2);

    Draft getDraft();

    InetSocketAddress getLocalSocketAddress();

    READYSTATE getReadyState();

    InetSocketAddress getRemoteSocketAddress();

    boolean hasBufferedData();

    boolean isClosed();

    boolean isClosing();

    boolean isConnecting();

    boolean isFlushAndClose();

    boolean isOpen();

    void send(String arg1) throws NotYetConnectedException;

    void send(ByteBuffer arg1) throws IllegalArgumentException, NotYetConnectedException;

    void send(byte[] arg1) throws IllegalArgumentException, NotYetConnectedException;

    void sendFrame(Framedata arg1);
}

