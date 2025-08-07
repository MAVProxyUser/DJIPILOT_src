package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public class MD2Digest implements ExtendedDigest, Memoable {
    private byte[] C;
    private int COff;
    private static final int DIGEST_LENGTH;
    private byte[] M;
    private static final byte[] S;
    private byte[] X;
    private int mOff;
    private int xOff;

    static {
    }

    public MD2Digest() {
    }

    public MD2Digest(MD2Digest mD2Digest0) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new MD2Digest(this);
    }

    private void copyIn(MD2Digest mD2Digest0) {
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
    }

    protected void processBlock(byte[] arr_b) {
    }

    protected void processCheckSum(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
        while(this.mOff != 0 && v1 > 0) {
            this.update(arr_b[v]);
            ++v;
            --v1;
        }
        while(v1 > 16) {
            System.arraycopy(arr_b, v, this.M, 0, 16);
            this.processCheckSum(this.M);
            this.processBlock(this.M);
            v1 += -16;
            v += 16;
        }
        while(v1 > 0) {
            this.update(arr_b[v]);
            ++v;
            --v1;
        }
    }
}

