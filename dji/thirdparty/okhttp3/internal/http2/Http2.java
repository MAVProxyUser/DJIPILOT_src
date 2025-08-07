package dji.thirdparty.okhttp3.internal.http2;

import dji.thirdparty.okhttp3.internal.Util;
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
        Http2.CONNECTION_PREFACE = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        Http2.FRAME_NAMES = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        Http2.FLAGS = new String[0x40];
        Http2.BINARY = new String[0x100];
        for(int v1 = 0; true; ++v1) {
            String[] arr_s = Http2.BINARY;
            if(v1 >= arr_s.length) {
                break;
            }
            arr_s[v1] = "11111111";
        }
        Http2.FLAGS[0] = "";
        Http2.FLAGS[1] = "END_STREAM";
        int[] arr_v = {1};
        Http2.FLAGS[8] = "PADDED";
        for(int v2 = 0; v2 < 1; ++v2) {
            int v3 = arr_v[v2];
            Http2.FLAGS[v3 | 8] = Http2.FLAGS[v3] + "|PADDED";
        }
        Http2.FLAGS[4] = "END_HEADERS";
        Http2.FLAGS[0x20] = "PRIORITY";
        Http2.FLAGS[36] = "END_HEADERS|PRIORITY";
        for(int v4 = 0; v4 < 3; ++v4) {
            int v5 = new int[]{4, 0x20, 36}[v4];
            for(int v6 = 0; v6 < 1; ++v6) {
                int v7 = arr_v[v6];
                int v8 = v7 | v5;
                Http2.FLAGS[v8] = Http2.FLAGS[v7] + '|' + Http2.FLAGS[v5];
                Http2.FLAGS[v8 | 8] = Http2.FLAGS[v7] + '|' + Http2.FLAGS[v5] + "|PADDED";
            }
        }
        for(int v = 0; true; ++v) {
            String[] arr_s1 = Http2.FLAGS;
            if(v >= arr_s1.length) {
                return;
            }
            if(arr_s1[v] == null) {
                arr_s1[v] = Http2.BINARY[v];
            }
        }
    }

    static String formatFlags(byte b, byte b1) {
        if(b1 == 0) {
            return "";
        }
        switch(b) {
            case 4: 
            case 6: {
                return b1 == 1 ? "ACK" : Http2.BINARY[b1];
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                return Http2.BINARY[b1];
            }
            default: {
                String s = b1 >= Http2.FLAGS.length ? Http2.BINARY[b1] : Http2.FLAGS[b1];
                if(b == 5 && (b1 & 4) != 0) {
                    return s.replace("HEADERS", "PUSH_PROMISE");
                }
                return b != 0 || (b1 & 0x20) == 0 ? s : s.replace("PRIORITY", "COMPRESSED");
            }
        }
    }

    static String frameLog(boolean z, int v, int v1, byte b, byte b1) {
        String s = Http2.formatFlags(b, b1);
        return Util.format("%s 0x%08x %5d %-13s %s", new Object[]{(z ? "<<" : ">>"), v, v1, (b >= Http2.FRAME_NAMES.length ? Util.format("0x%02x", new Object[]{b}) : Http2.FRAME_NAMES[b]), s});
    }

    static IllegalArgumentException illegalArgument(String s, Object[] arr_object) {
    }

    static IOException ioException(String s, Object[] arr_object) throws IOException {
    }
}

