package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;

public class TlsMac {
    protected TlsContext context;
    protected int digestBlockSize;
    protected int digestOverhead;
    protected Mac mac;
    protected int macLength;
    protected byte[] secret;

    public TlsMac(TlsContext tlsContext0, Digest digest0, byte[] arr_b, int v, int v1) {
    }

    public byte[] calculateMac(long v, short v1, byte[] arr_b, int v2, int v3) {
    }

    public byte[] calculateMacConstantTime(long v, short v1, byte[] arr_b, int v2, int v3, int v4, byte[] arr_b1) {
        byte[] arr_b2 = this.calculateMac(v, v1, arr_b, v2, v3);
        int v5 = TlsUtils.isSSL(this.context) ? 11 : 13;
        int v6 = this.getDigestBlockCount(v4 + v5) - this.getDigestBlockCount(v5 + v3);
        while(true) {
            --v6;
            if(v6 < 0) {
                break;
            }
            this.mac.update(arr_b1, 0, this.digestBlockSize);
        }
        this.mac.update(arr_b1[0]);
        this.mac.reset();
        return arr_b2;
    }

    protected int getDigestBlockCount(int v) {
    }

    public byte[] getMACSecret() {
    }

    public int getSize() {
        return this.macLength;
    }

    protected byte[] truncate(byte[] arr_b) {
    }
}

