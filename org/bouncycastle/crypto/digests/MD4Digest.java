package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class MD4Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private static final int S11;
    private static final int S12;
    private static final int S13;
    private static final int S14;
    private static final int S21;
    private static final int S22;
    private static final int S23;
    private static final int S24;
    private static final int S31;
    private static final int S32;
    private static final int S33;
    private static final int S34;
    private int[] X;
    private int xOff;

    public MD4Digest() {
    }

    public MD4Digest(MD4Digest mD4Digest0) {
        super(mD4Digest0);
        this.X = new int[16];
        this.copyIn(mD4Digest0);
    }

    private int F(int v, int v1, int v2) {
    }

    private int G(int v, int v1, int v2) {
    }

    private int H(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(MD4Digest mD4Digest0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "MD4";
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        int v = this.H2;
        int v1 = this.H3;
        int v2 = this.H4;
        int v3 = this.rotateLeft(this.H1 + this.F(v, v1, v2) + this.X[0], 3);
        int v4 = this.rotateLeft(v2 + this.F(v3, v, v1) + this.X[1], 7);
        int v5 = this.rotateLeft(v1 + this.F(v4, v3, v) + this.X[2], 11);
        int v6 = this.rotateLeft(v + this.F(v5, v4, v3) + this.X[3], 19);
        int v7 = this.rotateLeft(v3 + this.F(v6, v5, v4) + this.X[4], 3);
        int v8 = this.rotateLeft(v4 + this.F(v7, v6, v5) + this.X[5], 7);
        int v9 = this.rotateLeft(v5 + this.F(v8, v7, v6) + this.X[6], 11);
        int v10 = this.rotateLeft(v6 + this.F(v9, v8, v7) + this.X[7], 19);
        int v11 = this.rotateLeft(v7 + this.F(v10, v9, v8) + this.X[8], 3);
        int v12 = this.rotateLeft(v8 + this.F(v11, v10, v9) + this.X[9], 7);
        int v13 = this.rotateLeft(v9 + this.F(v12, v11, v10) + this.X[10], 11);
        int v14 = this.rotateLeft(v10 + this.F(v13, v12, v11) + this.X[11], 19);
        int v15 = this.rotateLeft(v11 + this.F(v14, v13, v12) + this.X[12], 3);
        int v16 = this.rotateLeft(v12 + this.F(v15, v14, v13) + this.X[13], 7);
        int v17 = this.rotateLeft(v13 + this.F(v16, v15, v14) + this.X[14], 11);
        int v18 = this.rotateLeft(v14 + this.F(v17, v16, v15) + this.X[15], 19);
        int v19 = this.rotateLeft(v15 + this.G(v18, v17, v16) + this.X[0] + 1518500249, 3);
        int v20 = this.rotateLeft(v16 + this.G(v19, v18, v17) + this.X[4] + 1518500249, 5);
        int v21 = this.rotateLeft(v17 + this.G(v20, v19, v18) + this.X[8] + 1518500249, 9);
        int v22 = this.rotateLeft(v18 + this.G(v21, v20, v19) + this.X[12] + 1518500249, 13);
        int v23 = this.rotateLeft(v19 + this.G(v22, v21, v20) + this.X[1] + 1518500249, 3);
        int v24 = this.rotateLeft(v20 + this.G(v23, v22, v21) + this.X[5] + 1518500249, 5);
        int v25 = this.rotateLeft(v21 + this.G(v24, v23, v22) + this.X[9] + 1518500249, 9);
        int v26 = this.rotateLeft(v22 + this.G(v25, v24, v23) + this.X[13] + 1518500249, 13);
        int v27 = this.rotateLeft(v23 + this.G(v26, v25, v24) + this.X[2] + 1518500249, 3);
        int v28 = this.rotateLeft(v24 + this.G(v27, v26, v25) + this.X[6] + 1518500249, 5);
        int v29 = this.rotateLeft(v25 + this.G(v28, v27, v26) + this.X[10] + 1518500249, 9);
        int v30 = this.rotateLeft(v26 + this.G(v29, v28, v27) + this.X[14] + 1518500249, 13);
        int v31 = this.rotateLeft(v27 + this.G(v30, v29, v28) + this.X[3] + 1518500249, 3);
        int v32 = this.rotateLeft(v28 + this.G(v31, v30, v29) + this.X[7] + 1518500249, 5);
        int v33 = this.rotateLeft(v29 + this.G(v32, v31, v30) + this.X[11] + 1518500249, 9);
        int v34 = this.rotateLeft(v30 + this.G(v33, v32, v31) + this.X[15] + 1518500249, 13);
        int v35 = this.rotateLeft(v31 + this.H(v34, v33, v32) + this.X[0] + 0x6ED9EBA1, 3);
        int v36 = this.rotateLeft(v32 + this.H(v35, v34, v33) + this.X[8] + 0x6ED9EBA1, 9);
        int v37 = this.rotateLeft(v33 + this.H(v36, v35, v34) + this.X[4] + 0x6ED9EBA1, 11);
        int v38 = this.rotateLeft(v34 + this.H(v37, v36, v35) + this.X[12] + 0x6ED9EBA1, 15);
        int v39 = this.rotateLeft(v35 + this.H(v38, v37, v36) + this.X[2] + 0x6ED9EBA1, 3);
        int v40 = this.rotateLeft(v36 + this.H(v39, v38, v37) + this.X[10] + 0x6ED9EBA1, 9);
        int v41 = this.rotateLeft(v37 + this.H(v40, v39, v38) + this.X[6] + 0x6ED9EBA1, 11);
        int v42 = this.rotateLeft(v38 + this.H(v41, v40, v39) + this.X[14] + 0x6ED9EBA1, 15);
        int v43 = this.rotateLeft(v39 + this.H(v42, v41, v40) + this.X[1] + 0x6ED9EBA1, 3);
        int v44 = this.rotateLeft(v40 + this.H(v43, v42, v41) + this.X[9] + 0x6ED9EBA1, 9);
        int v45 = this.rotateLeft(v41 + this.H(v44, v43, v42) + this.X[5] + 0x6ED9EBA1, 11);
        int v46 = this.rotateLeft(v42 + this.H(v45, v44, v43) + this.X[13] + 0x6ED9EBA1, 15);
        int v47 = this.rotateLeft(v43 + this.H(v46, v45, v44) + this.X[3] + 0x6ED9EBA1, 3);
        int v48 = this.rotateLeft(v44 + this.H(v47, v46, v45) + this.X[11] + 0x6ED9EBA1, 9);
        int v49 = this.rotateLeft(v45 + this.H(v48, v47, v46) + this.X[7] + 0x6ED9EBA1, 11);
        this.H1 += v47;
        this.H2 += this.rotateLeft(v46 + this.H(v49, v48, v47) + this.X[15] + 0x6ED9EBA1, 15);
        this.H3 += v49;
        this.H4 += v48;
        this.xOff = 0;
        for(int v50 = 0; true; ++v50) {
            int[] arr_v = this.X;
            if(v50 == arr_v.length) {
                return;
            }
            arr_v[v50] = 0;
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private int rotateLeft(int v, int v1) {
        return v >>> 0x20 - v1 | v << v1;
    }

    private void unpackWord(int v, byte[] arr_b, int v1) {
    }
}

