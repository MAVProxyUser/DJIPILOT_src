package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public final class GOST3411_2012_256Digest extends GOST3411_2012Digest {
    private static final byte[] IV;

    static {
    }

    public GOST3411_2012_256Digest() {
    }

    public GOST3411_2012_256Digest(GOST3411_2012_256Digest gOST3411_2012_256Digest0) {
        super(GOST3411_2012_256Digest.IV);
        this.reset(gOST3411_2012_256Digest0);
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public Memoable copy() {
        return new GOST3411_2012_256Digest(this);
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public int getDigestSize() {
    }
}

