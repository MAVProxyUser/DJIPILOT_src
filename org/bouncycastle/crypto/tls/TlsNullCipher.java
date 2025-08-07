package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Arrays;

public class TlsNullCipher implements TlsCipher {
    protected TlsContext context;
    protected TlsMac readMac;
    protected TlsMac writeMac;

    public TlsNullCipher(TlsContext tlsContext0) {
    }

    public TlsNullCipher(TlsContext tlsContext0, Digest digest0, Digest digest1) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] decodeCiphertext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] encodePlaintext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
        TlsMac tlsMac0 = this.writeMac;
        if(tlsMac0 == null) {
            return Arrays.copyOfRange(arr_b, v2, v3 + v2);
        }
        byte[] arr_b1 = tlsMac0.calculateMac(v, v1, arr_b, v2, v3);
        byte[] arr_b2 = new byte[arr_b1.length + v3];
        System.arraycopy(arr_b, v2, arr_b2, 0, v3);
        System.arraycopy(arr_b1, 0, arr_b2, v3, arr_b1.length);
        return arr_b2;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public int getPlaintextLimit(int v) {
    }
}

