package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

public class RIPEMD160Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int[] X;
    private int xOff;

    public RIPEMD160Digest() {
        this.X = new int[16];
        this.reset();
    }

    public RIPEMD160Digest(RIPEMD160Digest rIPEMD160Digest0) {
    }

    private int RL(int v, int v1) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void copyIn(RIPEMD160Digest rIPEMD160Digest0) {
        super.copyIn(rIPEMD160Digest0);
        this.H0 = rIPEMD160Digest0.H0;
        this.H1 = rIPEMD160Digest0.H1;
        this.H2 = rIPEMD160Digest0.H2;
        this.H3 = rIPEMD160Digest0.H3;
        this.H4 = rIPEMD160Digest0.H4;
        System.arraycopy(rIPEMD160Digest0.X, 0, this.X, 0, rIPEMD160Digest0.X.length);
        this.xOff = rIPEMD160Digest0.xOff;
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private int f1(int v, int v1, int v2) {
        return v ^ v1 ^ v2;
    }

    private int f2(int v, int v1, int v2) {
    }

    private int f3(int v, int v1, int v2) {
    }

    private int f4(int v, int v1, int v2) {
    }

    private int f5(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "RIPEMD160";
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
        int v4 = this.H4;
        int v5 = this.RL(this.f1(v1, v2, v3) + v + this.X[0], 11) + v4;
        int v6 = this.RL(v2, 10);
        int v7 = this.RL(this.f1(v5, v1, v6) + v4 + this.X[1], 14) + v3;
        int v8 = this.RL(v1, 10);
        int v9 = this.RL(this.f1(v7, v5, v8) + v3 + this.X[2], 15) + v6;
        int v10 = this.RL(v5, 10);
        int v11 = this.RL(v6 + this.f1(v9, v7, v10) + this.X[3], 12) + v8;
        int v12 = this.RL(v7, 10);
        int v13 = this.RL(v8 + this.f1(v11, v9, v12) + this.X[4], 5) + v10;
        int v14 = this.RL(v9, 10);
        int v15 = this.RL(v10 + this.f1(v13, v11, v14) + this.X[5], 8) + v12;
        int v16 = this.RL(v11, 10);
        int v17 = this.RL(v12 + this.f1(v15, v13, v16) + this.X[6], 7) + v14;
        int v18 = this.RL(v13, 10);
        int v19 = this.RL(v14 + this.f1(v17, v15, v18) + this.X[7], 9) + v16;
        int v20 = this.RL(v15, 10);
        int v21 = this.RL(v16 + this.f1(v19, v17, v20) + this.X[8], 11) + v18;
        int v22 = this.RL(v17, 10);
        int v23 = this.RL(v18 + this.f1(v21, v19, v22) + this.X[9], 13) + v20;
        int v24 = this.RL(v19, 10);
        int v25 = this.RL(v20 + this.f1(v23, v21, v24) + this.X[10], 14) + v22;
        int v26 = this.RL(v21, 10);
        int v27 = this.RL(v22 + this.f1(v25, v23, v26) + this.X[11], 15) + v24;
        int v28 = this.RL(v23, 10);
        int v29 = this.RL(v24 + this.f1(v27, v25, v28) + this.X[12], 6) + v26;
        int v30 = this.RL(v25, 10);
        int v31 = this.RL(v26 + this.f1(v29, v27, v30) + this.X[13], 7) + v28;
        int v32 = this.RL(v27, 10);
        int v33 = this.RL(v28 + this.f1(v31, v29, v32) + this.X[14], 9) + v30;
        int v34 = this.RL(v29, 10);
        int v35 = this.RL(v30 + this.f1(v33, v31, v34) + this.X[15], 8) + v32;
        int v36 = this.RL(v31, 10);
        int v37 = this.RL(v + this.f5(v1, v2, v3) + this.X[5] + 0x50A28BE6, 8) + v4;
        int v38 = this.RL(v2, 10);
        int v39 = this.RL(v4 + this.f5(v37, v1, v38) + this.X[14] + 0x50A28BE6, 9) + v3;
        int v40 = this.RL(v1, 10);
        int v41 = this.RL(v3 + this.f5(v39, v37, v40) + this.X[7] + 0x50A28BE6, 9) + v38;
        int v42 = this.RL(v37, 10);
        int v43 = this.RL(v38 + this.f5(v41, v39, v42) + this.X[0] + 0x50A28BE6, 11) + v40;
        int v44 = this.RL(v39, 10);
        int v45 = this.RL(v40 + this.f5(v43, v41, v44) + this.X[9] + 0x50A28BE6, 13) + v42;
        int v46 = this.RL(v41, 10);
        int v47 = this.RL(v42 + this.f5(v45, v43, v46) + this.X[2] + 0x50A28BE6, 15) + v44;
        int v48 = this.RL(v43, 10);
        int v49 = this.RL(v44 + this.f5(v47, v45, v48) + this.X[11] + 0x50A28BE6, 15) + v46;
        int v50 = this.RL(v45, 10);
        int v51 = this.RL(v46 + this.f5(v49, v47, v50) + this.X[4] + 0x50A28BE6, 5) + v48;
        int v52 = this.RL(v47, 10);
        int v53 = this.RL(v48 + this.f5(v51, v49, v52) + this.X[13] + 0x50A28BE6, 7) + v50;
        int v54 = this.RL(v49, 10);
        int v55 = this.RL(v50 + this.f5(v53, v51, v54) + this.X[6] + 0x50A28BE6, 7) + v52;
        int v56 = this.RL(v51, 10);
        int v57 = this.RL(v52 + this.f5(v55, v53, v56) + this.X[15] + 0x50A28BE6, 8) + v54;
        int v58 = this.RL(v53, 10);
        int v59 = this.RL(v54 + this.f5(v57, v55, v58) + this.X[8] + 0x50A28BE6, 11) + v56;
        int v60 = this.RL(v55, 10);
        int v61 = this.RL(v56 + this.f5(v59, v57, v60) + this.X[1] + 0x50A28BE6, 14) + v58;
        int v62 = this.RL(v57, 10);
        int v63 = this.RL(v58 + this.f5(v61, v59, v62) + this.X[10] + 0x50A28BE6, 14) + v60;
        int v64 = this.RL(v59, 10);
        int v65 = this.RL(v60 + this.f5(v63, v61, v64) + this.X[3] + 0x50A28BE6, 12) + v62;
        int v66 = this.RL(v61, 10);
        int v67 = this.RL(v62 + this.f5(v65, v63, v66) + this.X[12] + 0x50A28BE6, 6) + v64;
        int v68 = this.RL(v63, 10);
        int v69 = this.RL(v32 + this.f2(v35, v33, v36) + this.X[7] + 1518500249, 7) + v34;
        int v70 = this.RL(v33, 10);
        int v71 = this.RL(v34 + this.f2(v69, v35, v70) + this.X[4] + 1518500249, 6) + v36;
        int v72 = this.RL(v35, 10);
        int v73 = this.RL(v36 + this.f2(v71, v69, v72) + this.X[13] + 1518500249, 8) + v70;
        int v74 = this.RL(v69, 10);
        int v75 = this.RL(v70 + this.f2(v73, v71, v74) + this.X[1] + 1518500249, 13) + v72;
        int v76 = this.RL(v71, 10);
        int v77 = this.RL(v72 + this.f2(v75, v73, v76) + this.X[10] + 1518500249, 11) + v74;
        int v78 = this.RL(v73, 10);
        int v79 = this.RL(v74 + this.f2(v77, v75, v78) + this.X[6] + 1518500249, 9) + v76;
        int v80 = this.RL(v75, 10);
        int v81 = this.RL(v76 + this.f2(v79, v77, v80) + this.X[15] + 1518500249, 7) + v78;
        int v82 = this.RL(v77, 10);
        int v83 = this.RL(v78 + this.f2(v81, v79, v82) + this.X[3] + 1518500249, 15) + v80;
        int v84 = this.RL(v79, 10);
        int v85 = this.RL(v80 + this.f2(v83, v81, v84) + this.X[12] + 1518500249, 7) + v82;
        int v86 = this.RL(v81, 10);
        int v87 = this.RL(v82 + this.f2(v85, v83, v86) + this.X[0] + 1518500249, 12) + v84;
        int v88 = this.RL(v83, 10);
        int v89 = this.RL(v84 + this.f2(v87, v85, v88) + this.X[9] + 1518500249, 15) + v86;
        int v90 = this.RL(v85, 10);
        int v91 = this.RL(v86 + this.f2(v89, v87, v90) + this.X[5] + 1518500249, 9) + v88;
        int v92 = this.RL(v87, 10);
        int v93 = this.RL(v88 + this.f2(v91, v89, v92) + this.X[2] + 1518500249, 11) + v90;
        int v94 = this.RL(v89, 10);
        int v95 = this.RL(v90 + this.f2(v93, v91, v94) + this.X[14] + 1518500249, 7) + v92;
        int v96 = this.RL(v91, 10);
        int v97 = this.RL(v92 + this.f2(v95, v93, v96) + this.X[11] + 1518500249, 13) + v94;
        int v98 = this.RL(v93, 10);
        int v99 = this.RL(v94 + this.f2(v97, v95, v98) + this.X[8] + 1518500249, 12) + v96;
        int v100 = this.RL(v95, 10);
        int v101 = this.RL(v64 + this.f4(v67, v65, v68) + this.X[6] + 1548603684, 9) + v66;
        int v102 = this.RL(v65, 10);
        int v103 = this.RL(v66 + this.f4(v101, v67, v102) + this.X[11] + 1548603684, 13) + v68;
        int v104 = this.RL(v67, 10);
        int v105 = this.RL(v68 + this.f4(v103, v101, v104) + this.X[3] + 1548603684, 15) + v102;
        int v106 = this.RL(v101, 10);
        int v107 = this.RL(v102 + this.f4(v105, v103, v106) + this.X[7] + 1548603684, 7) + v104;
        int v108 = this.RL(v103, 10);
        int v109 = this.RL(v104 + this.f4(v107, v105, v108) + this.X[0] + 1548603684, 12) + v106;
        int v110 = this.RL(v105, 10);
        int v111 = this.RL(v106 + this.f4(v109, v107, v110) + this.X[13] + 1548603684, 8) + v108;
        int v112 = this.RL(v107, 10);
        int v113 = this.RL(v108 + this.f4(v111, v109, v112) + this.X[5] + 1548603684, 9) + v110;
        int v114 = this.RL(v109, 10);
        int v115 = this.RL(v110 + this.f4(v113, v111, v114) + this.X[10] + 1548603684, 11) + v112;
        int v116 = this.RL(v111, 10);
        int v117 = this.RL(v112 + this.f4(v115, v113, v116) + this.X[14] + 1548603684, 7) + v114;
        int v118 = this.RL(v113, 10);
        int v119 = this.RL(v114 + this.f4(v117, v115, v118) + this.X[15] + 1548603684, 7) + v116;
        int v120 = this.RL(v115, 10);
        int v121 = this.RL(v116 + this.f4(v119, v117, v120) + this.X[8] + 1548603684, 12) + v118;
        int v122 = this.RL(v117, 10);
        int v123 = this.RL(v118 + this.f4(v121, v119, v122) + this.X[12] + 1548603684, 7) + v120;
        int v124 = this.RL(v119, 10);
        int v125 = this.RL(v120 + this.f4(v123, v121, v124) + this.X[4] + 1548603684, 6) + v122;
        int v126 = this.RL(v121, 10);
        int v127 = this.RL(v122 + this.f4(v125, v123, v126) + this.X[9] + 1548603684, 15) + v124;
        int v128 = this.RL(v123, 10);
        int v129 = this.RL(v124 + this.f4(v127, v125, v128) + this.X[1] + 1548603684, 13) + v126;
        int v130 = this.RL(v125, 10);
        int v131 = this.RL(v126 + this.f4(v129, v127, v130) + this.X[2] + 1548603684, 11) + v128;
        int v132 = this.RL(v127, 10);
        int v133 = this.RL(v96 + this.f3(v99, v97, v100) + this.X[3] + 0x6ED9EBA1, 11) + v98;
        int v134 = this.RL(v97, 10);
        int v135 = this.RL(v98 + this.f3(v133, v99, v134) + this.X[10] + 0x6ED9EBA1, 13) + v100;
        int v136 = this.RL(v99, 10);
        int v137 = this.RL(v100 + this.f3(v135, v133, v136) + this.X[14] + 0x6ED9EBA1, 6) + v134;
        int v138 = this.RL(v133, 10);
        int v139 = this.RL(v134 + this.f3(v137, v135, v138) + this.X[4] + 0x6ED9EBA1, 7) + v136;
        int v140 = this.RL(v135, 10);
        int v141 = this.RL(v136 + this.f3(v139, v137, v140) + this.X[9] + 0x6ED9EBA1, 14) + v138;
        int v142 = this.RL(v137, 10);
        int v143 = this.RL(v138 + this.f3(v141, v139, v142) + this.X[15] + 0x6ED9EBA1, 9) + v140;
        int v144 = this.RL(v139, 10);
        int v145 = this.RL(v140 + this.f3(v143, v141, v144) + this.X[8] + 0x6ED9EBA1, 13) + v142;
        int v146 = this.RL(v141, 10);
        int v147 = this.RL(v142 + this.f3(v145, v143, v146) + this.X[1] + 0x6ED9EBA1, 15) + v144;
        int v148 = this.RL(v143, 10);
        int v149 = this.RL(v144 + this.f3(v147, v145, v148) + this.X[2] + 0x6ED9EBA1, 14) + v146;
        int v150 = this.RL(v145, 10);
        int v151 = this.RL(v146 + this.f3(v149, v147, v150) + this.X[7] + 0x6ED9EBA1, 8) + v148;
        int v152 = this.RL(v147, 10);
        int v153 = this.RL(v148 + this.f3(v151, v149, v152) + this.X[0] + 0x6ED9EBA1, 13) + v150;
        int v154 = this.RL(v149, 10);
        int v155 = this.RL(v150 + this.f3(v153, v151, v154) + this.X[6] + 0x6ED9EBA1, 6) + v152;
        int v156 = this.RL(v151, 10);
        int v157 = this.RL(v152 + this.f3(v155, v153, v156) + this.X[13] + 0x6ED9EBA1, 5) + v154;
        int v158 = this.RL(v153, 10);
        int v159 = this.RL(v154 + this.f3(v157, v155, v158) + this.X[11] + 0x6ED9EBA1, 12) + v156;
        int v160 = this.RL(v155, 10);
        int v161 = this.RL(v156 + this.f3(v159, v157, v160) + this.X[5] + 0x6ED9EBA1, 7) + v158;
        int v162 = this.RL(v157, 10);
        int v163 = this.RL(v158 + this.f3(v161, v159, v162) + this.X[12] + 0x6ED9EBA1, 5) + v160;
        int v164 = this.RL(v159, 10);
        int v165 = this.RL(v128 + this.f3(v131, v129, v132) + this.X[15] + 0x6D703EF3, 9) + v130;
        int v166 = this.RL(v129, 10);
        int v167 = this.RL(v130 + this.f3(v165, v131, v166) + this.X[5] + 0x6D703EF3, 7) + v132;
        int v168 = this.RL(v131, 10);
        int v169 = this.RL(v132 + this.f3(v167, v165, v168) + this.X[1] + 0x6D703EF3, 15) + v166;
        int v170 = this.RL(v165, 10);
        int v171 = this.RL(v166 + this.f3(v169, v167, v170) + this.X[3] + 0x6D703EF3, 11) + v168;
        int v172 = this.RL(v167, 10);
        int v173 = this.RL(v168 + this.f3(v171, v169, v172) + this.X[7] + 0x6D703EF3, 8) + v170;
        int v174 = this.RL(v169, 10);
        int v175 = this.RL(v170 + this.f3(v173, v171, v174) + this.X[14] + 0x6D703EF3, 6) + v172;
        int v176 = this.RL(v171, 10);
        int v177 = this.RL(v172 + this.f3(v175, v173, v176) + this.X[6] + 0x6D703EF3, 6) + v174;
        int v178 = this.RL(v173, 10);
        int v179 = this.RL(v174 + this.f3(v177, v175, v178) + this.X[9] + 0x6D703EF3, 14) + v176;
        int v180 = this.RL(v175, 10);
        int v181 = this.RL(v176 + this.f3(v179, v177, v180) + this.X[11] + 0x6D703EF3, 12) + v178;
        int v182 = this.RL(v177, 10);
        int v183 = this.RL(v178 + this.f3(v181, v179, v182) + this.X[8] + 0x6D703EF3, 13) + v180;
        int v184 = this.RL(v179, 10);
        int v185 = this.RL(v180 + this.f3(v183, v181, v184) + this.X[12] + 0x6D703EF3, 5) + v182;
        int v186 = this.RL(v181, 10);
        int v187 = this.RL(v182 + this.f3(v185, v183, v186) + this.X[2] + 0x6D703EF3, 14) + v184;
        int v188 = this.RL(v183, 10);
        int v189 = this.RL(v184 + this.f3(v187, v185, v188) + this.X[10] + 0x6D703EF3, 13) + v186;
        int v190 = this.RL(v185, 10);
        int v191 = this.RL(v186 + this.f3(v189, v187, v190) + this.X[0] + 0x6D703EF3, 13) + v188;
        int v192 = this.RL(v187, 10);
        int v193 = this.RL(v188 + this.f3(v191, v189, v192) + this.X[4] + 0x6D703EF3, 7) + v190;
        int v194 = this.RL(v189, 10);
        int v195 = this.RL(v190 + this.f3(v193, v191, v194) + this.X[13] + 0x6D703EF3, 5) + v192;
        int v196 = this.RL(v191, 10);
        int v197 = this.RL(v160 + this.f4(v163, v161, v164) + this.X[1] - 1894007588, 11) + v162;
        int v198 = this.RL(v161, 10);
        int v199 = this.RL(v162 + this.f4(v197, v163, v198) + this.X[9] - 1894007588, 12) + v164;
        int v200 = this.RL(v163, 10);
        int v201 = this.RL(v164 + this.f4(v199, v197, v200) + this.X[11] - 1894007588, 14) + v198;
        int v202 = this.RL(v197, 10);
        int v203 = this.RL(v198 + this.f4(v201, v199, v202) + this.X[10] - 1894007588, 15) + v200;
        int v204 = this.RL(v199, 10);
        int v205 = this.RL(v200 + this.f4(v203, v201, v204) + this.X[0] - 1894007588, 14) + v202;
        int v206 = this.RL(v201, 10);
        int v207 = this.RL(v202 + this.f4(v205, v203, v206) + this.X[8] - 1894007588, 15) + v204;
        int v208 = this.RL(v203, 10);
        int v209 = this.RL(v204 + this.f4(v207, v205, v208) + this.X[12] - 1894007588, 9) + v206;
        int v210 = this.RL(v205, 10);
        int v211 = this.RL(v206 + this.f4(v209, v207, v210) + this.X[4] - 1894007588, 8) + v208;
        int v212 = this.RL(v207, 10);
        int v213 = this.RL(v208 + this.f4(v211, v209, v212) + this.X[13] - 1894007588, 9) + v210;
        int v214 = this.RL(v209, 10);
        int v215 = this.RL(v210 + this.f4(v213, v211, v214) + this.X[3] - 1894007588, 14) + v212;
        int v216 = this.RL(v211, 10);
        int v217 = this.RL(v212 + this.f4(v215, v213, v216) + this.X[7] - 1894007588, 5) + v214;
        int v218 = this.RL(v213, 10);
        int v219 = this.RL(v214 + this.f4(v217, v215, v218) + this.X[15] - 1894007588, 6) + v216;
        int v220 = this.RL(v215, 10);
        int v221 = this.RL(v216 + this.f4(v219, v217, v220) + this.X[14] - 1894007588, 8) + v218;
        int v222 = this.RL(v217, 10);
        int v223 = this.RL(v218 + this.f4(v221, v219, v222) + this.X[5] - 1894007588, 6) + v220;
        int v224 = this.RL(v219, 10);
        int v225 = this.RL(v220 + this.f4(v223, v221, v224) + this.X[6] - 1894007588, 5) + v222;
        int v226 = this.RL(v221, 10);
        int v227 = this.RL(v222 + this.f4(v225, v223, v226) + this.X[2] - 1894007588, 12) + v224;
        int v228 = this.RL(v223, 10);
        int v229 = this.RL(v192 + this.f2(v195, v193, v196) + this.X[8] + 2053994217, 15) + v194;
        int v230 = this.RL(v193, 10);
        int v231 = this.RL(v194 + this.f2(v229, v195, v230) + this.X[6] + 2053994217, 5) + v196;
        int v232 = this.RL(v195, 10);
        int v233 = this.RL(v196 + this.f2(v231, v229, v232) + this.X[4] + 2053994217, 8) + v230;
        int v234 = this.RL(v229, 10);
        int v235 = this.RL(v230 + this.f2(v233, v231, v234) + this.X[1] + 2053994217, 11) + v232;
        int v236 = this.RL(v231, 10);
        int v237 = this.RL(v232 + this.f2(v235, v233, v236) + this.X[3] + 2053994217, 14) + v234;
        int v238 = this.RL(v233, 10);
        int v239 = this.RL(v234 + this.f2(v237, v235, v238) + this.X[11] + 2053994217, 14) + v236;
        int v240 = this.RL(v235, 10);
        int v241 = this.RL(v236 + this.f2(v239, v237, v240) + this.X[15] + 2053994217, 6) + v238;
        int v242 = this.RL(v237, 10);
        int v243 = this.RL(v238 + this.f2(v241, v239, v242) + this.X[0] + 2053994217, 14) + v240;
        int v244 = this.RL(v239, 10);
        int v245 = this.RL(v240 + this.f2(v243, v241, v244) + this.X[5] + 2053994217, 6) + v242;
        int v246 = this.RL(v241, 10);
        int v247 = this.RL(v242 + this.f2(v245, v243, v246) + this.X[12] + 2053994217, 9) + v244;
        int v248 = this.RL(v243, 10);
        int v249 = this.RL(v244 + this.f2(v247, v245, v248) + this.X[2] + 2053994217, 12) + v246;
        int v250 = this.RL(v245, 10);
        int v251 = this.RL(v246 + this.f2(v249, v247, v250) + this.X[13] + 2053994217, 9) + v248;
        int v252 = this.RL(v247, 10);
        int v253 = this.RL(v248 + this.f2(v251, v249, v252) + this.X[9] + 2053994217, 12) + v250;
        int v254 = this.RL(v249, 10);
        int v255 = this.RL(v250 + this.f2(v253, v251, v254) + this.X[7] + 2053994217, 5) + v252;
        int v256 = this.RL(v251, 10);
        int v257 = this.RL(v252 + this.f2(v255, v253, v256) + this.X[10] + 2053994217, 15) + v254;
        int v258 = this.RL(v253, 10);
        int v259 = this.RL(v254 + this.f2(v257, v255, v258) + this.X[14] + 2053994217, 8) + v256;
        int v260 = this.RL(v255, 10);
        int v261 = this.RL(v224 + this.f5(v227, v225, v228) + this.X[4] - 0x56AC02B2, 9) + v226;
        int v262 = this.RL(v225, 10);
        int v263 = this.RL(v226 + this.f5(v261, v227, v262) + this.X[0] - 0x56AC02B2, 15) + v228;
        int v264 = this.RL(v227, 10);
        int v265 = this.RL(v228 + this.f5(v263, v261, v264) + this.X[5] - 0x56AC02B2, 5) + v262;
        int v266 = this.RL(v261, 10);
        int v267 = this.RL(v262 + this.f5(v265, v263, v266) + this.X[9] - 0x56AC02B2, 11) + v264;
        int v268 = this.RL(v263, 10);
        int v269 = this.RL(v264 + this.f5(v267, v265, v268) + this.X[7] - 0x56AC02B2, 6) + v266;
        int v270 = this.RL(v265, 10);
        int v271 = this.RL(v266 + this.f5(v269, v267, v270) + this.X[12] - 0x56AC02B2, 8) + v268;
        int v272 = this.RL(v267, 10);
        int v273 = this.RL(v268 + this.f5(v271, v269, v272) + this.X[2] - 0x56AC02B2, 13) + v270;
        int v274 = this.RL(v269, 10);
        int v275 = this.RL(v270 + this.f5(v273, v271, v274) + this.X[10] - 0x56AC02B2, 12) + v272;
        int v276 = this.RL(v271, 10);
        int v277 = this.RL(v272 + this.f5(v275, v273, v276) + this.X[14] - 0x56AC02B2, 5) + v274;
        int v278 = this.RL(v273, 10);
        int v279 = this.RL(v274 + this.f5(v277, v275, v278) + this.X[1] - 0x56AC02B2, 12) + v276;
        int v280 = this.RL(v275, 10);
        int v281 = this.RL(v276 + this.f5(v279, v277, v280) + this.X[3] - 0x56AC02B2, 13) + v278;
        int v282 = this.RL(v277, 10);
        int v283 = this.RL(v278 + this.f5(v281, v279, v282) + this.X[8] - 0x56AC02B2, 14) + v280;
        int v284 = this.RL(v279, 10);
        int v285 = this.RL(v280 + this.f5(v283, v281, v284) + this.X[11] - 0x56AC02B2, 11) + v282;
        int v286 = this.RL(v281, 10);
        int v287 = this.RL(v282 + this.f5(v285, v283, v286) + this.X[6] - 0x56AC02B2, 8) + v284;
        int v288 = this.RL(v283, 10);
        int v289 = this.RL(v284 + this.f5(v287, v285, v288) + this.X[15] - 0x56AC02B2, 5) + v286;
        int v290 = this.RL(v285, 10);
        int v291 = this.RL(v286 + this.f5(v289, v287, v290) + this.X[13] - 0x56AC02B2, 6) + v288;
        int v292 = this.RL(v256 + this.f1(v259, v257, v260) + this.X[12], 8) + v258;
        int v293 = this.RL(v257, 10);
        int v294 = this.RL(v258 + this.f1(v292, v259, v293) + this.X[15], 5) + v260;
        int v295 = this.RL(v259, 10);
        int v296 = this.RL(v260 + this.f1(v294, v292, v295) + this.X[10], 12) + v293;
        int v297 = this.RL(v292, 10);
        int v298 = this.RL(v293 + this.f1(v296, v294, v297) + this.X[4], 9) + v295;
        int v299 = this.RL(v294, 10);
        int v300 = this.RL(v295 + this.f1(v298, v296, v299) + this.X[1], 12) + v297;
        int v301 = this.RL(v296, 10);
        int v302 = this.RL(v297 + this.f1(v300, v298, v301) + this.X[5], 5) + v299;
        int v303 = this.RL(v298, 10);
        int v304 = this.RL(v299 + this.f1(v302, v300, v303) + this.X[8], 14) + v301;
        int v305 = this.RL(v300, 10);
        int v306 = this.RL(v301 + this.f1(v304, v302, v305) + this.X[7], 6) + v303;
        int v307 = this.RL(v302, 10);
        int v308 = this.RL(v303 + this.f1(v306, v304, v307) + this.X[6], 8) + v305;
        int v309 = this.RL(v304, 10);
        int v310 = this.RL(v305 + this.f1(v308, v306, v309) + this.X[2], 13) + v307;
        int v311 = this.RL(v306, 10);
        int v312 = this.RL(v307 + this.f1(v310, v308, v311) + this.X[13], 6) + v309;
        int v313 = this.RL(v308, 10);
        int v314 = this.RL(v309 + this.f1(v312, v310, v313) + this.X[14], 5) + v311;
        int v315 = this.RL(v310, 10);
        int v316 = this.RL(v311 + this.f1(v314, v312, v315) + this.X[0], 15) + v313;
        int v317 = this.RL(v312, 10);
        int v318 = this.RL(v313 + this.f1(v316, v314, v317) + this.X[3], 13) + v315;
        int v319 = this.RL(v314, 10);
        int v320 = this.RL(v315 + this.f1(v318, v316, v319) + this.X[9], 11) + v317;
        int v321 = this.RL(v316, 10);
        int v322 = this.RL(v318, 10) + (v289 + this.H1);
        this.H1 = this.H2 + this.RL(v287, 10) + v321;
        this.H2 = this.H3 + v290 + v319;
        this.H3 = this.H4 + v288 + (this.RL(v317 + this.f1(v320, v318, v321) + this.X[11], 11) + v319);
        this.H4 = this.H0 + v291 + v320;
        this.H0 = v322;
        this.xOff = 0;
        for(int v323 = 0; true; ++v323) {
            int[] arr_v = this.X;
            if(v323 == arr_v.length) {
                return;
            }
            arr_v[v323] = 0;
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long v) {
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] arr_b, int v) {
        int v1 = this.xOff;
        this.xOff = v1 + 1;
        this.X[v1] = (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
        if(this.xOff == 16) {
            this.processBlock();
        }
    }

    @Override  // org.bouncycastle.crypto.digests.GeneralDigest
    public void reset() {
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private void unpackWord(int v, byte[] arr_b, int v1) {
        arr_b[v1] = (byte)v;
        arr_b[v1 + 1] = (byte)(v >>> 8);
        arr_b[v1 + 2] = (byte)(v >>> 16);
        arr_b[v1 + 3] = (byte)(v >>> 24);
    }
}

