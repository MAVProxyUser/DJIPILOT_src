package sun.misc;

import java.io.IOException;
import java.io.OutputStream;

public class BASE64Encoder extends CharacterEncoder {
    private static final char[] nKa;

    static {
        BASE64Encoder.nKa = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    }

    @Override  // sun.misc.CharacterEncoder
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream0, byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override  // sun.misc.CharacterEncoder
    protected int ewJ() {
        return 3;
    }

    @Override  // sun.misc.CharacterEncoder
    protected int ewK() {
    }
}

