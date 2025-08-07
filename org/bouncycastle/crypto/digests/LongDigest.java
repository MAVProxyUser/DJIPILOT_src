package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public abstract class LongDigest implements ExtendedDigest, EncodableDigest, Memoable {
    private static final int BYTE_LENGTH;
    protected long H1;
    protected long H2;
    protected long H3;
    protected long H4;
    protected long H5;
    protected long H6;
    protected long H7;
    protected long H8;
    static final long[] K;
    private long[] W;
    private long byteCount1;
    private long byteCount2;
    private int wOff;
    private byte[] xBuf;
    private int xBufOff;

    static {
    }

    protected LongDigest() {
    }

    protected LongDigest(LongDigest longDigest0) {
    }

    private long Ch(long v, long v1, long v2) {
    }

    private long Maj(long v, long v1, long v2) {
    }

    private long Sigma0(long v) {
    }

    private long Sigma1(long v) {
    }

    private long Sum0(long v) {
    }

    private long Sum1(long v) {
        return (v >>> 41 | v << 23) ^ ((v << 50 | v >>> 14) ^ (v << 46 | v >>> 18));
    }

    private void adjustByteCounts() {
    }

    protected void copyIn(LongDigest longDigest0) {
    }

    public void finish() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    protected int getEncodedStateSize() {
        return this.wOff * 8 + 0x60;
    }

    protected void populateState(byte[] arr_b) {
    }

    protected void processBlock() {
    }

    protected void processLength(long v, long v1) {
    }

    protected void processWord(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    protected void restoreState(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
        while(this.xBufOff != 0 && v1 > 0) {
            this.update(arr_b[v]);
            ++v;
            --v1;
        }
        while(v1 > this.xBuf.length) {
            this.processWord(arr_b, v);
            v += this.xBuf.length;
            v1 -= this.xBuf.length;
            this.byteCount1 += (long)this.xBuf.length;
        }
        while(v1 > 0) {
            this.update(arr_b[v]);
            ++v;
            --v1;
        }
    }
}

