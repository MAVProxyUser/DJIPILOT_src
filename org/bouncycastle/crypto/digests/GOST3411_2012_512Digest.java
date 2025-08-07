package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class GOST3411_2012_512Digest extends GOST3411_2012Digest {
    private static final byte[] IV;

    static {
        GOST3411_2012_512Digest.IV = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    public GOST3411_2012_512Digest() {
        super(GOST3411_2012_512Digest.IV);
    }

    public GOST3411_2012_512Digest(GOST3411_2012_512Digest gOST3411_2012_512Digest0) {
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public Memoable copy() {
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.digests.GOST3411_2012Digest
    public int getDigestSize() {
    }
}

