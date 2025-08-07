package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public abstract class GeneralDigest implements ExtendedDigest, Memoable {
    private static final int BYTE_LENGTH;
    private long byteCount;
    private final byte[] xBuf;
    private int xBufOff;

    protected GeneralDigest() {
    }

    protected GeneralDigest(GeneralDigest generalDigest0) {
    }

    protected GeneralDigest(byte[] arr_b) {
    }

    protected void copyIn(GeneralDigest generalDigest0) {
        System.arraycopy(generalDigest0.xBuf, 0, this.xBuf, 0, generalDigest0.xBuf.length);
        this.xBufOff = generalDigest0.xBufOff;
        this.byteCount = generalDigest0.byteCount;
    }

    public void finish() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    protected void populateState(byte[] arr_b) {
    }

    protected abstract void processBlock();

    protected abstract void processLength(long arg1);

    protected abstract void processWord(byte[] arg1, int arg2);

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

