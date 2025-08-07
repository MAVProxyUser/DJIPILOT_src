package okhttp3.internal.http2;

import java.io.IOException;
import okio.ByteString;

public final class Http2 {
    static final String[] BINARY;
    static final ByteString CONNECTION_PREFACE;
    static final String[] FLAGS;
    static final byte FLAG_ACK;
    static final byte FLAG_COMPRESSED;
    static final byte FLAG_END_HEADERS;
    static final byte FLAG_END_PUSH_PROMISE;
    static final byte FLAG_END_STREAM;
    static final byte FLAG_NONE;
    static final byte FLAG_PADDED;
    static final byte FLAG_PRIORITY;
    private static final String[] FRAME_NAMES;
    static final int INITIAL_MAX_FRAME_SIZE;
    static final byte TYPE_CONTINUATION;
    static final byte TYPE_DATA;
    static final byte TYPE_GOAWAY;
    static final byte TYPE_HEADERS;
    static final byte TYPE_PING;
    static final byte TYPE_PRIORITY;
    static final byte TYPE_PUSH_PROMISE;
    static final byte TYPE_RST_STREAM;
    static final byte TYPE_SETTINGS;
    static final byte TYPE_WINDOW_UPDATE;

    static {
    }

    static String formatFlags(byte b, byte b1) {
    }

    static String frameLog(boolean z, int v, int v1, byte b, byte b1) {
    }

    static IllegalArgumentException illegalArgument(String s, Object[] arr_object) {
    }

    static IOException ioException(String s, Object[] arr_object) throws IOException {
    }
}

