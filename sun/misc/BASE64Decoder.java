package sun.misc;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;

public class BASE64Decoder extends CharacterDecoder {
    private static final char[] nKa;
    private static final byte[] nKb;
    byte[] nKc;

    static {
        BASE64Decoder.nKa = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        BASE64Decoder.nKb = new byte[0x100];
        for(int v1 = 0; v1 < 0xFF; ++v1) {
            BASE64Decoder.nKb[v1] = -1;
        }
        for(int v = 0; true; ++v) {
            char[] arr_c = BASE64Decoder.nKa;
            if(v >= arr_c.length) {
                return;
            }
            BASE64Decoder.nKb[arr_c[v]] = (byte)v;
        }
    }

    @Override  // sun.misc.CharacterDecoder
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PushbackInputStream pushbackInputStream0, OutputStream outputStream0, int v) throws IOException {
    }

    @Override  // sun.misc.CharacterDecoder
    protected int ewJ() {
    }

    @Override  // sun.misc.CharacterDecoder
    protected int ewK() {
        return 72;
    }
}

