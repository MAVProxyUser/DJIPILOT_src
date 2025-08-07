package kotlin.io;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.jvm.internal.Intrinsics;

public final class LineReader {
    private static final int BUFFER_SIZE;
    private static final byte[] bytes;
    private static final char[] chars;
    private static CharsetDecoder decoder;
    private static boolean nyL;
    private static final ByteBuffer nyM;
    private static final CharBuffer nyN;
    public static final LineReader nyO;
    private static final StringBuilder sb;

    static {
    }

    public final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, Charset charset0) {
        String s;
        int v4;
        int v3;
        int v2;
        int v1;
        int v;
        synchronized(this) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(inputStream0, "inputStream");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(charset0, "charset");
            v = 1;
            if(LineReader.decoder == null) {
            label_9:
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charset0);
            }
            else {
                CharsetDecoder charsetDecoder0 = LineReader.decoder;
                if(charsetDecoder0 == null) {
                    Intrinsics.Dn("decoder");
                }
                if((Intrinsics.areEqual(charsetDecoder0.charset(), charset0) ^ 1) == 0) {
                    goto label_10;
                }
                goto label_9;
            }
        label_10:
            v1 = 0;
            v2 = 0;
            while(true) {
            label_12:
                v3 = inputStream0.read();
                if(v3 != -1) {
                    goto label_19;
                }
                if(LineReader.sb.length() != 0 || v1 != 0 || v2 != 0) {
                    v4 = this.er(v1, v2);
                    goto label_29;
                }
                break;
            }
        }
        return null;
        try {
            v4 = this.er(v1, v2);
            goto label_29;
        label_19:
            LineReader.bytes[v1] = (byte)v3;
            if(v3 != 10 && v1 + 1 != 0x20 && (LineReader.nyL)) {
                ++v1;
                goto label_12;
            }
            LineReader.nyM.limit(v1 + 1);
            LineReader.nyN.position(v2);
            int v5 = this.xw(false);
            if(v5 <= 0 || LineReader.chars[v5 - 1] != 10) {
                v2 = v5;
                v1 = this.eqj();
                goto label_12;
            }
            LineReader.nyM.position(0);
            v4 = v5;
        label_29:
            if(v4 > 0 && LineReader.chars[v4 - 1] == 10) {
                --v4;
                if(v4 > 0 && LineReader.chars[v4 - 1] == 13) {
                    --v4;
                }
            }
            if(LineReader.sb.length() != 0) {
                v = 0;
            }
            if(v == 0) {
                goto label_39;
            }
            s = new String(LineReader.chars, 0, v4);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return s;
        try {
        label_39:
            LineReader.sb.append(LineReader.chars, 0, v4);
            if(LineReader.sb.length() > 0x20) {
                this.eqk();
            }
            LineReader.sb.setLength(0);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return "";
    }

    public static final CharsetDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineReader lineReader0) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Charset charset0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineReader lineReader0, CharsetDecoder charsetDecoder0) {
        LineReader.decoder = charsetDecoder0;
    }

    private final int eqj() {
        LineReader.nyM.compact();
        LineReader.nyM.position(0);
        return LineReader.nyM.position();
    }

    private final void eqk() {
    }

    private final int er(int v, int v1) {
    }

    private final void resetAll() {
    }

    private final int xw(boolean z) {
    }
}

