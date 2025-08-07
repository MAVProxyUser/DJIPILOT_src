package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

public class WinternitzOTSVerify {
    private Digest messDigestOTS;
    private int w;

    public WinternitzOTSVerify(Digest digest0, int v) {
    }

    public byte[] Verify(byte[] arr_b, byte[] arr_b1) {
    }

    public int getLog(int v) {
        int v1 = 1;
        int v2 = 2;
        while(v2 < v) {
            v2 <<= 1;
            ++v1;
        }
        return v1;
    }

    public int getSignatureLength() {
    }
}

