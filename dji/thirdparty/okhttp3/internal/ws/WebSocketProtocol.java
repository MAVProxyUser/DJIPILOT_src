package dji.thirdparty.okhttp3.internal.ws;

import okio.Buffer.UnsafeCursor;

public final class WebSocketProtocol {
    static final String ACCEPT_MAGIC;
    static final int B0_FLAG_FIN;
    static final int B0_FLAG_RSV1;
    static final int B0_FLAG_RSV2;
    static final int B0_FLAG_RSV3;
    static final int B0_MASK_OPCODE;
    static final int B1_FLAG_MASK;
    static final int B1_MASK_LENGTH;
    static final int CLOSE_CLIENT_GOING_AWAY;
    static final long CLOSE_MESSAGE_MAX;
    static final int CLOSE_NO_STATUS_CODE;
    static final int OPCODE_BINARY;
    static final int OPCODE_CONTINUATION;
    static final int OPCODE_CONTROL_CLOSE;
    static final int OPCODE_CONTROL_PING;
    static final int OPCODE_CONTROL_PONG;
    static final int OPCODE_FLAG_CONTROL;
    static final int OPCODE_TEXT;
    static final long PAYLOAD_BYTE_MAX;
    static final int PAYLOAD_LONG;
    static final int PAYLOAD_SHORT;
    static final long PAYLOAD_SHORT_MAX;

    public static String acceptHeader(String s) {
    }

    static String closeCodeExceptionMessage(int v) {
    }

    static void toggleMask(UnsafeCursor buffer$UnsafeCursor0, byte[] arr_b) {
    }

    static void validateCloseCode(int v) {
    }
}

