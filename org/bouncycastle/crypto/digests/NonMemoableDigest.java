package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;

public class NonMemoableDigest implements ExtendedDigest {
    private ExtendedDigest baseDigest;

    public NonMemoableDigest(ExtendedDigest extendedDigest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.baseDigest.getDigestSize();
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

