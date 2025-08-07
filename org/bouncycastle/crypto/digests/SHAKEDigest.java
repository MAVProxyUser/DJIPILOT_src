package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.Xof;

public class SHAKEDigest extends KeccakDigest implements Xof {
    public SHAKEDigest() {
    }

    public SHAKEDigest(int v) {
        super(SHAKEDigest.checkBitLength(v));
    }

    public SHAKEDigest(SHAKEDigest sHAKEDigest0) {
    }

    private static int checkBitLength(int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest, org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest
    protected int doFinal(byte[] arr_b, int v, byte b, int v1) {
        return this.doFinal(arr_b, v, this.getDigestSize(), b, v1);
    }

    @Override  // org.bouncycastle.crypto.Xof
    public int doFinal(byte[] arr_b, int v, int v1) {
    }

    protected int doFinal(byte[] arr_b, int v, int v1, byte b, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Xof
    public int doOutput(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest, org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }
}

