package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class RIPEMD128Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int[] X;
    private int xOff;

    public RIPEMD128Digest() {
    }

    public RIPEMD128Digest(RIPEMD128Digest rIPEMD128Digest0) {
    }

    private int F1(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int F2(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int F3(int v, int v1, int v2, int v3, int v4, int v5) {
        return this.RL(v + this.f3(v1, v2, v3) + v4 + 0x6ED9EBA1, v5);
    }

    private int F4(int v, int v1, int v2, int v3, int v4, int v5) {
        return this.RL(v + this.f4(v1, v2, v3) + v4 - 1894007588, v5);
    }

    private int FF1(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF2(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF3(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int FF4(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    private int RL(int v, int v1) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(RIPEMD128Digest rIPEMD128Digest0) {
        super.copyIn(rIPEMD128Digest0);
        this.H0 = rIPEMD128Digest0.H0;
        this.H1 = rIPEMD128Digest0.H1;
        this.H2 = rIPEMD128Digest0.H2;
        this.H3 = rIPEMD128Digest0.H3;
        System.arraycopy(rIPEMD128Digest0.X, 0, this.X, 0, rIPEMD128Digest0.X.length);
        this.xOff = rIPEMD128Digest0.xOff;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private int f1(int v, int v1, int v2) {
    }

    private int f2(int v, int v1, int v2) {
    }

    private int f3(int v, int v1, int v2) {
    }

    private int f4(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        int v = this.H0;
        int v1 = this.H1;
        int v2 = this.H2;
        int v3 = this.H3;
        int v4 = this.F1(v, v1, v2, v3, this.X[0], 11);
        int v5 = this.F1(v3, v4, v1, v2, this.X[1], 14);
        int v6 = this.F1(v2, v5, v4, v1, this.X[2], 15);
        int v7 = this.F1(v1, v6, v5, v4, this.X[3], 12);
        int v8 = this.F1(v4, v7, v6, v5, this.X[4], 5);
        int v9 = this.F1(v5, v8, v7, v6, this.X[5], 8);
        int v10 = this.F1(v6, v9, v8, v7, this.X[6], 7);
        int v11 = this.F1(v7, v10, v9, v8, this.X[7], 9);
        int v12 = this.F1(v8, v11, v10, v9, this.X[8], 11);
        int v13 = this.F1(v9, v12, v11, v10, this.X[9], 13);
        int v14 = this.F1(v10, v13, v12, v11, this.X[10], 14);
        int v15 = this.F1(v11, v14, v13, v12, this.X[11], 15);
        int v16 = this.F1(v12, v15, v14, v13, this.X[12], 6);
        int v17 = this.F1(v13, v16, v15, v14, this.X[13], 7);
        int v18 = this.F1(v14, v17, v16, v15, this.X[14], 9);
        int v19 = this.F1(v15, v18, v17, v16, this.X[15], 8);
        int v20 = this.F2(v16, v19, v18, v17, this.X[7], 7);
        int v21 = this.F2(v17, v20, v19, v18, this.X[4], 6);
        int v22 = this.F2(v18, v21, v20, v19, this.X[13], 8);
        int v23 = this.F2(v19, v22, v21, v20, this.X[1], 13);
        int v24 = this.F2(v20, v23, v22, v21, this.X[10], 11);
        int v25 = this.F2(v21, v24, v23, v22, this.X[6], 9);
        int v26 = this.F2(v22, v25, v24, v23, this.X[15], 7);
        int v27 = this.F2(v23, v26, v25, v24, this.X[3], 15);
        int v28 = this.F2(v24, v27, v26, v25, this.X[12], 7);
        int v29 = this.F2(v25, v28, v27, v26, this.X[0], 12);
        int v30 = this.F2(v26, v29, v28, v27, this.X[9], 15);
        int v31 = this.F2(v27, v30, v29, v28, this.X[5], 9);
        int v32 = this.F2(v28, v31, v30, v29, this.X[2], 11);
        int v33 = this.F2(v29, v32, v31, v30, this.X[14], 7);
        int v34 = this.F2(v30, v33, v32, v31, this.X[11], 13);
        int v35 = this.F2(v31, v34, v33, v32, this.X[8], 12);
        int v36 = this.F3(v32, v35, v34, v33, this.X[3], 11);
        int v37 = this.F3(v33, v36, v35, v34, this.X[10], 13);
        int v38 = this.F3(v34, v37, v36, v35, this.X[14], 6);
        int v39 = this.F3(v35, v38, v37, v36, this.X[4], 7);
        int v40 = this.F3(v36, v39, v38, v37, this.X[9], 14);
        int v41 = this.F3(v37, v40, v39, v38, this.X[15], 9);
        int v42 = this.F3(v38, v41, v40, v39, this.X[8], 13);
        int v43 = this.F3(v39, v42, v41, v40, this.X[1], 15);
        int v44 = this.F3(v40, v43, v42, v41, this.X[2], 14);
        int v45 = this.F3(v41, v44, v43, v42, this.X[7], 8);
        int v46 = this.F3(v42, v45, v44, v43, this.X[0], 13);
        int v47 = this.F3(v43, v46, v45, v44, this.X[6], 6);
        int v48 = this.F3(v44, v47, v46, v45, this.X[13], 5);
        int v49 = this.F3(v45, v48, v47, v46, this.X[11], 12);
        int v50 = this.F3(v46, v49, v48, v47, this.X[5], 7);
        int v51 = this.F3(v47, v50, v49, v48, this.X[12], 5);
        int v52 = this.F4(v48, v51, v50, v49, this.X[1], 11);
        int v53 = this.F4(v49, v52, v51, v50, this.X[9], 12);
        int v54 = this.F4(v50, v53, v52, v51, this.X[11], 14);
        int v55 = this.F4(v51, v54, v53, v52, this.X[10], 15);
        int v56 = this.F4(v52, v55, v54, v53, this.X[0], 14);
        int v57 = this.F4(v53, v56, v55, v54, this.X[8], 15);
        int v58 = this.F4(v54, v57, v56, v55, this.X[12], 9);
        int v59 = this.F4(v55, v58, v57, v56, this.X[4], 8);
        int v60 = this.F4(v56, v59, v58, v57, this.X[13], 9);
        int v61 = this.F4(v57, v60, v59, v58, this.X[3], 14);
        int v62 = this.F4(v58, v61, v60, v59, this.X[7], 5);
        int v63 = this.F4(v59, v62, v61, v60, this.X[15], 6);
        int v64 = this.F4(v60, v63, v62, v61, this.X[14], 8);
        int v65 = this.F4(v61, v64, v63, v62, this.X[5], 6);
        int v66 = this.F4(v62, v65, v64, v63, this.X[6], 5);
        int v67 = this.F4(v63, v66, v65, v64, this.X[2], 12);
        int v68 = this.FF4(v, v1, v2, v3, this.X[5], 8);
        int v69 = this.FF4(v3, v68, v1, v2, this.X[14], 9);
        int v70 = this.FF4(v2, v69, v68, v1, this.X[7], 9);
        int v71 = this.FF4(v1, v70, v69, v68, this.X[0], 11);
        int v72 = this.FF4(v68, v71, v70, v69, this.X[9], 13);
        int v73 = this.FF4(v69, v72, v71, v70, this.X[2], 15);
        int v74 = this.FF4(v70, v73, v72, v71, this.X[11], 15);
        int v75 = this.FF4(v71, v74, v73, v72, this.X[4], 5);
        int v76 = this.FF4(v72, v75, v74, v73, this.X[13], 7);
        int v77 = this.FF4(v73, v76, v75, v74, this.X[6], 7);
        int v78 = this.FF4(v74, v77, v76, v75, this.X[15], 8);
        int v79 = this.FF4(v75, v78, v77, v76, this.X[8], 11);
        int v80 = this.FF4(v76, v79, v78, v77, this.X[1], 14);
        int v81 = this.FF4(v77, v80, v79, v78, this.X[10], 14);
        int v82 = this.FF4(v78, v81, v80, v79, this.X[3], 12);
        int v83 = this.FF4(v79, v82, v81, v80, this.X[12], 6);
        int v84 = this.FF3(v80, v83, v82, v81, this.X[6], 9);
        int v85 = this.FF3(v81, v84, v83, v82, this.X[11], 13);
        int v86 = this.FF3(v82, v85, v84, v83, this.X[3], 15);
        int v87 = this.FF3(v83, v86, v85, v84, this.X[7], 7);
        int v88 = this.FF3(v84, v87, v86, v85, this.X[0], 12);
        int v89 = this.FF3(v85, v88, v87, v86, this.X[13], 8);
        int v90 = this.FF3(v86, v89, v88, v87, this.X[5], 9);
        int v91 = this.FF3(v87, v90, v89, v88, this.X[10], 11);
        int v92 = this.FF3(v88, v91, v90, v89, this.X[14], 7);
        int v93 = this.FF3(v89, v92, v91, v90, this.X[15], 7);
        int v94 = this.FF3(v90, v93, v92, v91, this.X[8], 12);
        int v95 = this.FF3(v91, v94, v93, v92, this.X[12], 7);
        int v96 = this.FF3(v92, v95, v94, v93, this.X[4], 6);
        int v97 = this.FF3(v93, v96, v95, v94, this.X[9], 15);
        int v98 = this.FF3(v94, v97, v96, v95, this.X[1], 13);
        int v99 = this.FF3(v95, v98, v97, v96, this.X[2], 11);
        int v100 = this.FF2(v96, v99, v98, v97, this.X[15], 9);
        int v101 = this.FF2(v97, v100, v99, v98, this.X[5], 7);
        int v102 = this.FF2(v98, v101, v100, v99, this.X[1], 15);
        int v103 = this.FF2(v99, v102, v101, v100, this.X[3], 11);
        int v104 = this.FF2(v100, v103, v102, v101, this.X[7], 8);
        int v105 = this.FF2(v101, v104, v103, v102, this.X[14], 6);
        int v106 = this.FF2(v102, v105, v104, v103, this.X[6], 6);
        int v107 = this.FF2(v103, v106, v105, v104, this.X[9], 14);
        int v108 = this.FF2(v104, v107, v106, v105, this.X[11], 12);
        int v109 = this.FF2(v105, v108, v107, v106, this.X[8], 13);
        int v110 = this.FF2(v106, v109, v108, v107, this.X[12], 5);
        int v111 = this.FF2(v107, v110, v109, v108, this.X[2], 14);
        int v112 = this.FF2(v108, v111, v110, v109, this.X[10], 13);
        int v113 = this.FF2(v109, v112, v111, v110, this.X[0], 13);
        int v114 = this.FF2(v110, v113, v112, v111, this.X[4], 7);
        int v115 = this.FF2(v111, v114, v113, v112, this.X[13], 5);
        int v116 = this.FF1(v112, v115, v114, v113, this.X[8], 15);
        int v117 = this.FF1(v113, v116, v115, v114, this.X[6], 5);
        int v118 = this.FF1(v114, v117, v116, v115, this.X[4], 8);
        int v119 = this.FF1(v115, v118, v117, v116, this.X[1], 11);
        int v120 = this.FF1(v116, v119, v118, v117, this.X[3], 14);
        int v121 = this.FF1(v117, v120, v119, v118, this.X[11], 14);
        int v122 = this.FF1(v118, v121, v120, v119, this.X[15], 6);
        int v123 = this.FF1(v119, v122, v121, v120, this.X[0], 14);
        int v124 = this.FF1(v120, v123, v122, v121, this.X[5], 6);
        int v125 = this.FF1(v121, v124, v123, v122, this.X[12], 9);
        int v126 = this.FF1(v122, v125, v124, v123, this.X[2], 12);
        int v127 = this.FF1(v123, v126, v125, v124, this.X[13], 9);
        int v128 = this.FF1(v124, v127, v126, v125, this.X[9], 12);
        int v129 = this.FF1(v125, v128, v127, v126, this.X[7], 5);
        int v130 = this.FF1(v126, v129, v128, v127, this.X[10], 15);
        int v131 = v129 + (v66 + this.H1);
        this.H1 = this.H2 + v65 + v128;
        this.H2 = this.H3 + v64 + this.FF1(v127, v130, v129, v128, this.X[14], 8);
        this.H3 = this.H0 + v67 + v130;
        this.H0 = v131;
        this.xOff = 0;
        for(int v132 = 0; true; ++v132) {
            int[] arr_v = this.X;
            if(v132 == arr_v.length) {
                return;
            }
            arr_v[v132] = 0;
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

    private void unpackWord(int v, byte[] arr_b, int v1) {
    }
}

