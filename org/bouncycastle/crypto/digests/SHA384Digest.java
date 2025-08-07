package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class SHA384Digest extends LongDigest {
    private static final int DIGEST_LENGTH;

    public SHA384Digest() {
    }

    public SHA384Digest(SHA384Digest sHA384Digest0) {
    }

    public SHA384Digest(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA384Digest(this);
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 0x30;
    }

    @Override  // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
    }

    @Override  // org.bouncycastle.crypto.digests.LongDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }
}

