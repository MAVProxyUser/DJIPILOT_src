package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class SM3Digest extends GeneralDigest {
    private static final int BLOCK_SIZE;
    private static final int DIGEST_LENGTH;
    private static final int[] T;
    private int[] V;
    private int[] W;
    private int[] W1;
    private int[] inwords;
    private int xOff;

    static {
    }

    public SM3Digest() {
    }

    public SM3Digest(SM3Digest sM3Digest0) {
    }

    private int FF0(int v, int v1, int v2) {
    }

    private int FF1(int v, int v1, int v2) {
    }

    private int GG0(int v, int v1, int v2) {
    }

    private int GG1(int v, int v1, int v2) {
        return ~v & v2 | v1 & v;
    }

    private int P0(int v) {
    }

    private int P1(int v) {
        return v ^ (v << 15 | v >>> 17) ^ (v << 23 | v >>> 9);
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SM3Digest(this);
    }

    private void copyIn(SM3Digest sM3Digest0) {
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

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for(int v = 0; v < 16; ++v) {
            this.W[v] = this.inwords[v];
        }
        for(int v1 = 16; v1 < 68; ++v1) {
            int[] arr_v = this.W;
            int v2 = arr_v[v1 - 3];
            int v3 = arr_v[v1 - 13];
            arr_v[v1] = this.P1((v2 >>> 17 | v2 << 15) ^ (arr_v[v1 - 16] ^ arr_v[v1 - 9])) ^ (v3 >>> 25 | v3 << 7) ^ this.W[v1 - 6];
        }
        for(int v4 = 0; v4 < 0x40; ++v4) {
            this.W1[v4] = this.W[v4 + 4] ^ this.W[v4];
        }
        int[] arr_v1 = this.V;
        int v5 = arr_v1[0];
        int v6 = arr_v1[1];
        int v7 = arr_v1[2];
        int v8 = arr_v1[3];
        int v9 = arr_v1[4];
        int v10 = arr_v1[5];
        int v11 = arr_v1[6];
        int v12 = arr_v1[7];
        int v13 = v11;
        int v14 = v5;
        int v15 = v6;
        int v16 = v7;
        int v17 = v8;
        int v18 = v9;
        int v19 = v10;
        int v20 = 0;
        while(v20 < 16) {
            int v21 = v14 << 12 | v14 >>> 20;
            int v22 = v21 + v18 + SM3Digest.T[v20];
            int v23 = v22 << 7 | v22 >>> 25;
            int v24 = this.FF0(v14, v15, v16) + v17 + (v23 ^ v21) + this.W1[v20];
            int v25 = this.P0(this.GG0(v18, v19, v13) + v12 + v23 + this.W[v20]);
            ++v20;
            v12 = v13;
            v13 = v19 << 19 | v19 >>> 13;
            v19 = v18;
            v18 = v25;
            int v26 = v16;
            v16 = v15 << 9 | v15 >>> 23;
            v15 = v14;
            v14 = v24;
            v17 = v26;
        }
        int v27 = v15;
        int v28 = v14;
        int v29 = v17;
        int v30 = v16;
        int v31 = v19;
        int v32 = v18;
        int v33 = 16;
        while(v33 < 0x40) {
            int v34 = v28 << 12 | v28 >>> 20;
            int v35 = v34 + v32 + SM3Digest.T[v33];
            int v36 = v35 << 7 | v35 >>> 25;
            int v37 = this.FF1(v28, v27, v30) + v29 + (v36 ^ v34) + this.W1[v33];
            int v38 = this.P0(this.GG1(v32, v31, v13) + v12 + v36 + this.W[v33]);
            ++v33;
            v12 = v13;
            v13 = v31 << 19 | v31 >>> 13;
            int v39 = v30;
            v30 = v27 >>> 23 | v27 << 9;
            v27 = v28;
            v28 = v37;
            v29 = v39;
            int v40 = v32;
            v32 = v38;
            v31 = v40;
        }
        int[] arr_v2 = this.V;
        arr_v2[0] ^= v28;
        arr_v2[1] ^= v27;
        arr_v2[2] ^= v30;
        arr_v2[3] ^= v29;
        arr_v2[4] ^= v32;
        arr_v2[5] ^= v31;
        arr_v2[6] ^= v13;
        arr_v2[7] ^= v12;
        this.xOff = 0;
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long v) {
        int v2;
        int v1 = this.xOff;
        if(v1 > 14) {
            this.inwords[v1] = 0;
            this.xOff = v1 + 1;
            this.processBlock();
        }
        while(true) {
            v2 = this.xOff;
            if(v2 >= 14) {
                break;
            }
            this.inwords[v2] = 0;
            this.xOff = v2 + 1;
        }
        int[] arr_v = this.inwords;
        this.xOff = v2 + 1;
        arr_v[v2] = (int)(v >>> 0x20);
        int v3 = this.xOff;
        this.xOff = v3 + 1;
        arr_v[v3] = (int)v;
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
        int v1 = v + 2;
        int v2 = this.xOff;
        this.inwords[v2] = arr_b[v1 + 1] & 0xFF | ((arr_b[v] & 0xFF) << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v1] & 0xFF) << 8);
        this.xOff = v2 + 1;
        if(this.xOff >= 16) {
            this.processBlock();
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }
}

