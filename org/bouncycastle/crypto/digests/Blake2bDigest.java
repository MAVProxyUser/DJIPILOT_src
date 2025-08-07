package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Arrays;

public class Blake2bDigest implements ExtendedDigest {
    private static final int BLOCK_LENGTH_BYTES;
    private static final long[] blake2b_IV;
    private static final byte[][] blake2b_sigma;
    private byte[] buffer;
    private int bufferPos;
    private long[] chainValue;
    private int digestLength;
    private long f0;
    private long[] internalState;
    private byte[] key;
    private int keyLength;
    private byte[] personalization;
    private static int rOUNDS;
    private byte[] salt;
    private long t0;
    private long t1;

    static {
    }

    public Blake2bDigest() {
    }

    public Blake2bDigest(int v) {
    }

    public Blake2bDigest(Blake2bDigest blake2bDigest0) {
    }

    public Blake2bDigest(byte[] arr_b) {
    }

    public Blake2bDigest(byte[] arr_b, int v, byte[] arr_b1, byte[] arr_b2) {
    }

    private void G(long v, long v1, int v2, int v3, int v4, int v5) {
    }

    private final long bytes2long(byte[] arr_b, int v) {
    }

    public void clearKey() {
    }

    public void clearSalt() {
        byte[] arr_b = this.salt;
        if(arr_b != null) {
            Arrays.fill(arr_b, 0);
        }
    }

    private void compress(byte[] arr_b, int v) {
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

    private void init() {
    }

    private void initializeInternalState() {
    }

    private final byte[] long2bytes(long v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    private long rotr64(long v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

