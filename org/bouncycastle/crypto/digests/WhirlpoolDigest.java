package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Memoable;

public final class WhirlpoolDigest implements ExtendedDigest, Memoable {
    private static final int BITCOUNT_ARRAY_SIZE;
    private static final int BYTE_LENGTH;
    private static final long[] C0;
    private static final long[] C1;
    private static final long[] C2;
    private static final long[] C3;
    private static final long[] C4;
    private static final long[] C5;
    private static final long[] C6;
    private static final long[] C7;
    private static final int DIGEST_LENGTH_BYTES;
    private static final short[] EIGHT;
    private static final int REDUCTION_POLYNOMIAL;
    private static final int ROUNDS;
    private static final int[] SBOX;
    private long[] _K;
    private long[] _L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;

    static {
    }

    public WhirlpoolDigest() {
    }

    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest0) {
        this._rc = new long[11];
        this._buffer = new byte[0x40];
        this._bufferPos = 0;
        this._bitCount = new short[0x20];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        this.reset(whirlpoolDigest0);
    }

    private long bytesToLongFromBuffer(byte[] arr_b, int v) {
    }

    private void convertLongToByteArray(long v, byte[] arr_b, int v1) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private byte[] copyBitLength() {
        byte[] arr_b = new byte[0x20];
        for(int v = 0; v < 0x20; ++v) {
            arr_b[v] = (byte)(this._bitCount[v] & 0xFF);
        }
        return arr_b;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private void finish() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 0x40;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    private void increment() {
        int v = this._bitCount.length - 1;
        int v1 = 0;
        while(v >= 0) {
            short[] arr_v = this._bitCount;
            int v2 = (arr_v[v] & 0xFF) + WhirlpoolDigest.EIGHT[v] + v1;
            v1 = v2 >>> 8;
            arr_v[v] = (short)(v2 & 0xFF);
            --v;
        }
    }

    private int maskWithReductionPolynomial(int v) {
    }

    private long packIntoLong(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
    }

    protected void processBlock() {
    }

    private void processFilledBuffer(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
        WhirlpoolDigest whirlpoolDigest0 = (WhirlpoolDigest)memoable0;
        System.arraycopy(whirlpoolDigest0._rc, 0, this._rc, 0, this._rc.length);
        System.arraycopy(whirlpoolDigest0._buffer, 0, this._buffer, 0, this._buffer.length);
        this._bufferPos = whirlpoolDigest0._bufferPos;
        System.arraycopy(whirlpoolDigest0._bitCount, 0, this._bitCount, 0, this._bitCount.length);
        System.arraycopy(whirlpoolDigest0._hash, 0, this._hash, 0, this._hash.length);
        System.arraycopy(whirlpoolDigest0._K, 0, this._K, 0, this._K.length);
        System.arraycopy(whirlpoolDigest0._L, 0, this._L, 0, this._L.length);
        System.arraycopy(whirlpoolDigest0._block, 0, this._block, 0, this._block.length);
        System.arraycopy(whirlpoolDigest0._state, 0, this._state, 0, this._state.length);
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
        while(v1 > 0) {
            this.update(arr_b[v]);
            ++v;
            --v1;
        }
    }
}

