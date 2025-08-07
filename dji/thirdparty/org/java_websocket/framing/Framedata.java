package dji.thirdparty.org.java_websocket.framing;

import dji.thirdparty.org.java_websocket.exceptions.InvalidFrameException;
import java.nio.ByteBuffer;

public interface Framedata {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Opcode extends Enum {
        private static final Opcode[] $VALUES;
        public static final enum Opcode BINARY;
        public static final enum Opcode CLOSING;
        public static final enum Opcode CONTINUOUS;
        public static final enum Opcode PING;
        public static final enum Opcode PONG;
        public static final enum Opcode TEXT;

        static {
        }

        private Opcode(String s, int v) {
        }

        public static Opcode valueOf(String s) {
        }

        public static Opcode[] values() {
        }
    }

    void append(Framedata arg1) throws InvalidFrameException;

    Opcode getOpcode();

    ByteBuffer getPayloadData();

    boolean getTransfereMasked();

    boolean isFin();
}

