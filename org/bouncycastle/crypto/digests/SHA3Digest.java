package org.bouncycastle.crypto.digests;

public class SHA3Digest extends KeccakDigest {
    public SHA3Digest() {
    }

    public SHA3Digest(int v) {
    }

    public SHA3Digest(SHA3Digest sHA3Digest0) {
        super(sHA3Digest0);
    }

    private static int checkBitLength(int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest
    public int doFinal(byte[] arr_b, int v) {
        this.absorb(new byte[]{2}, 0, 2L);
        return super.doFinal(arr_b, v);
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest
    protected int doFinal(byte[] arr_b, int v, byte b, int v1) {
    }

    @Override  // org.bouncycastle.crypto.digests.KeccakDigest
    public String getAlgorithmName() {
    }
}

