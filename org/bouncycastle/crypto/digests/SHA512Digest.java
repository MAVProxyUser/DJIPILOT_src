package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class SHA512Digest extends LongDigest {
    private static final int DIGEST_LENGTH;

    public SHA512Digest() {
    }

    public SHA512Digest(SHA512Digest sHA512Digest0) {
    }

    public SHA512Digest(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    @Override  // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] arr_b = new byte[this.getEncodedStateSize()];
        super.populateState(arr_b);
        return arr_b;
    }

    @Override  // org.bouncycastle.crypto.digests.LongDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
        this.copyIn(((SHA512Digest)memoable0));
    }
}

