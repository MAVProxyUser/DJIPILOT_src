package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.StreamCipher;

public class TlsStreamCipher implements TlsCipher {
    protected TlsContext context;
    protected StreamCipher decryptCipher;
    protected StreamCipher encryptCipher;
    protected TlsMac readMac;
    protected boolean usesNonce;
    protected TlsMac writeMac;

    public TlsStreamCipher(TlsContext tlsContext0, StreamCipher streamCipher0, StreamCipher streamCipher1, Digest digest0, Digest digest1, int v, boolean z) throws IOException {
    }

    protected void checkMAC(long v, short v1, byte[] arr_b, int v2, int v3, byte[] arr_b1, int v4, int v5) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] decodeCiphertext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] encodePlaintext(long v, short v1, byte[] arr_b, int v2, int v3) {
        if(this.usesNonce) {
            this.updateIV(this.encryptCipher, true, v);
        }
        byte[] arr_b1 = new byte[v3 + this.writeMac.getSize()];
        this.encryptCipher.processBytes(arr_b, v2, v3, arr_b1, 0);
        byte[] arr_b2 = this.writeMac.calculateMac(v, v1, arr_b, v2, v3);
        this.encryptCipher.processBytes(arr_b2, 0, arr_b2.length, arr_b1, v3);
        return arr_b1;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public int getPlaintextLimit(int v) {
        return v - this.writeMac.getSize();
    }

    protected void updateIV(StreamCipher streamCipher0, boolean z, long v) {
    }
}

