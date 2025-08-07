package org.bouncycastle.math.raw;

import java.math.BigInteger;

public abstract class Nat256 {
    private static final long M;

    public static int add(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int add(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addBothTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int addBothTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int addTo(int[] arr_v, int v, int[] arr_v1, int v1, int v2) {
    }

    public static int addTo(int[] arr_v, int[] arr_v1) {
    }

    public static int addToEachOther(int[] arr_v, int v, int[] arr_v1, int v1) {
        long v2 = (((long)arr_v[v]) & 0xFFFFFFFFL) + (((long)arr_v1[v1]) & 0xFFFFFFFFL);
        int v3 = (int)v2;
        arr_v[v] = v3;
        arr_v1[v1] = v3;
        int v4 = v + 1;
        int v5 = v1 + 1;
        long v6 = (v2 >>> 0x20) + ((((long)arr_v[v4]) & 0xFFFFFFFFL) + (((long)arr_v1[v5]) & 0xFFFFFFFFL));
        int v7 = (int)v6;
        arr_v[v4] = v7;
        arr_v1[v5] = v7;
        int v8 = v + 2;
        int v9 = v1 + 2;
        long v10 = (v6 >>> 0x20) + ((((long)arr_v[v8]) & 0xFFFFFFFFL) + (((long)arr_v1[v9]) & 0xFFFFFFFFL));
        int v11 = (int)v10;
        arr_v[v8] = v11;
        arr_v1[v9] = v11;
        int v12 = v + 3;
        int v13 = v1 + 3;
        long v14 = (v10 >>> 0x20) + ((((long)arr_v[v12]) & 0xFFFFFFFFL) + (((long)arr_v1[v13]) & 0xFFFFFFFFL));
        int v15 = (int)v14;
        arr_v[v12] = v15;
        arr_v1[v13] = v15;
        int v16 = v + 4;
        int v17 = v1 + 4;
        long v18 = (v14 >>> 0x20) + ((((long)arr_v[v16]) & 0xFFFFFFFFL) + (((long)arr_v1[v17]) & 0xFFFFFFFFL));
        int v19 = (int)v18;
        arr_v[v16] = v19;
        arr_v1[v17] = v19;
        int v20 = v + 5;
        int v21 = v1 + 5;
        long v22 = (v18 >>> 0x20) + ((((long)arr_v[v20]) & 0xFFFFFFFFL) + (((long)arr_v1[v21]) & 0xFFFFFFFFL));
        int v23 = (int)v22;
        arr_v[v20] = v23;
        arr_v1[v21] = v23;
        int v24 = v + 6;
        int v25 = v1 + 6;
        long v26 = (v22 >>> 0x20) + ((((long)arr_v[v24]) & 0xFFFFFFFFL) + (((long)arr_v1[v25]) & 0xFFFFFFFFL));
        int v27 = (int)v26;
        arr_v[v24] = v27;
        arr_v1[v25] = v27;
        int v28 = v + 7;
        int v29 = v1 + 7;
        long v30 = (v26 >>> 0x20) + ((((long)arr_v[v28]) & 0xFFFFFFFFL) + (0xFFFFFFFFL & ((long)arr_v1[v29])));
        int v31 = (int)v30;
        arr_v[v28] = v31;
        arr_v1[v29] = v31;
        return (int)(v30 >>> 0x20);
    }

    public static void copy(int[] arr_v, int[] arr_v1) {
        arr_v1[0] = arr_v[0];
        arr_v1[1] = arr_v[1];
        arr_v1[2] = arr_v[2];
        arr_v1[3] = arr_v[3];
        arr_v1[4] = arr_v[4];
        arr_v1[5] = arr_v[5];
        arr_v1[6] = arr_v[6];
        arr_v1[7] = arr_v[7];
    }

    public static void copy64(long[] arr_v, long[] arr_v1) {
    }

    public static int[] create() {
    }

    public static long[] create64() {
    }

    public static int[] createExt() {
    }

    public static long[] createExt64() {
    }

    public static boolean diff(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static boolean eq(int[] arr_v, int[] arr_v1) {
    }

    public static boolean eq64(long[] arr_v, long[] arr_v1) {
    }

    public static int[] fromBigInteger(BigInteger bigInteger0) {
    }

    public static long[] fromBigInteger64(BigInteger bigInteger0) {
    }

    public static int getBit(int[] arr_v, int v) {
        if(v == 0) {
            return arr_v[0] & 1;
        }
        return (v & 0xFF) == v ? arr_v[v >>> 5] >>> (v & 0x1F) & 1 : 0;
    }

    public static boolean gte(int[] arr_v, int v, int[] arr_v1, int v1) {
    }

    public static boolean gte(int[] arr_v, int[] arr_v1) {
    }

    public static boolean isOne(int[] arr_v) {
    }

    public static boolean isOne64(long[] arr_v) {
    }

    public static boolean isZero(int[] arr_v) {
    }

    public static boolean isZero64(long[] arr_v) {
    }

    public static void mul(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
        long v3 = ((long)arr_v1[v1]) & 0xFFFFFFFFL;
        long v4 = ((long)arr_v1[v1 + 1]) & 0xFFFFFFFFL;
        long v5 = ((long)arr_v1[v1 + 2]) & 0xFFFFFFFFL;
        long v6 = ((long)arr_v1[v1 + 3]) & 0xFFFFFFFFL;
        long v7 = ((long)arr_v1[v1 + 4]) & 0xFFFFFFFFL;
        long v8 = ((long)arr_v1[v1 + 5]) & 0xFFFFFFFFL;
        long v9 = ((long)arr_v1[v1 + 6]) & 0xFFFFFFFFL;
        long v10 = ((long)arr_v1[v1 + 7]) & 0xFFFFFFFFL;
        long v11 = ((long)arr_v[v]) & 0xFFFFFFFFL;
        long v12 = v11 * v3;
        arr_v2[v2] = (int)v12;
        long v13 = (v12 >>> 0x20) + v11 * v4;
        arr_v2[v2 + 1] = (int)v13;
        long v14 = (v13 >>> 0x20) + v11 * v5;
        arr_v2[v2 + 2] = (int)v14;
        long v15 = (v14 >>> 0x20) + v11 * v6;
        arr_v2[v2 + 3] = (int)v15;
        long v16 = (v15 >>> 0x20) + v11 * v7;
        arr_v2[v2 + 4] = (int)v16;
        long v17 = (v16 >>> 0x20) + v11 * v8;
        arr_v2[v2 + 5] = (int)v17;
        long v18 = (v17 >>> 0x20) + v11 * v9;
        arr_v2[v2 + 6] = (int)v18;
        long v19 = (v18 >>> 0x20) + v11 * v10;
        arr_v2[v2 + 7] = (int)v19;
        arr_v2[v2 + 8] = (int)(v19 >>> 0x20);
        int v20 = v2;
        int v21 = 1;
        while(v21 < 8) {
            ++v20;
            long v22 = ((long)arr_v[v + v21]) & 0xFFFFFFFFL;
            long v23 = v22 * v3 + (((long)arr_v2[v20]) & 0xFFFFFFFFL);
            arr_v2[v20] = (int)v23;
            long v24 = (v23 >>> 0x20) + (v22 * v4 + (((long)arr_v2[v20 + 1]) & 0xFFFFFFFFL));
            arr_v2[v20 + 1] = (int)v24;
            long v25 = (v24 >>> 0x20) + (v22 * v5 + (((long)arr_v2[v20 + 2]) & 0xFFFFFFFFL));
            arr_v2[v20 + 2] = (int)v25;
            long v26 = (v25 >>> 0x20) + (v22 * v6 + (((long)arr_v2[v20 + 3]) & 0xFFFFFFFFL));
            arr_v2[v20 + 3] = (int)v26;
            long v27 = (v26 >>> 0x20) + (v22 * v7 + (((long)arr_v2[v20 + 4]) & 0xFFFFFFFFL));
            arr_v2[v20 + 4] = (int)v27;
            long v28 = (v27 >>> 0x20) + (v22 * v8 + (((long)arr_v2[v20 + 5]) & 0xFFFFFFFFL));
            arr_v2[v20 + 5] = (int)v28;
            long v29 = (v28 >>> 0x20) + (v22 * v9 + (((long)arr_v2[v20 + 6]) & 0xFFFFFFFFL));
            arr_v2[v20 + 6] = (int)v29;
            long v30 = (v29 >>> 0x20) + (v22 * v10 + (((long)arr_v2[v20 + 7]) & 0xFFFFFFFFL));
            arr_v2[v20 + 7] = (int)v30;
            arr_v2[v20 + 8] = (int)(v30 >>> 0x20);
            ++v21;
            v8 = v8;
            v5 = v5;
        }
    }

    public static void mul(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static long mul33Add(int v, int[] arr_v, int v1, int[] arr_v1, int v2, int[] arr_v2, int v3) {
        long v4 = ((long)v) & 0xFFFFFFFFL;
        long v5 = ((long)arr_v[v1]) & 0xFFFFFFFFL;
        long v6 = v4 * v5 + (((long)arr_v1[v2]) & 0xFFFFFFFFL);
        arr_v2[v3] = (int)v6;
        long v7 = ((long)arr_v[v1 + 1]) & 0xFFFFFFFFL;
        long v8 = (v6 >>> 0x20) + (v4 * v7 + v5 + (((long)arr_v1[v2 + 1]) & 0xFFFFFFFFL));
        arr_v2[v3 + 1] = (int)v8;
        long v9 = ((long)arr_v[v1 + 2]) & 0xFFFFFFFFL;
        long v10 = (v8 >>> 0x20) + (v4 * v9 + v7 + (((long)arr_v1[v2 + 2]) & 0xFFFFFFFFL));
        arr_v2[v3 + 2] = (int)v10;
        long v11 = ((long)arr_v[v1 + 3]) & 0xFFFFFFFFL;
        long v12 = (v10 >>> 0x20) + (v4 * v11 + v9 + (((long)arr_v1[v2 + 3]) & 0xFFFFFFFFL));
        arr_v2[v3 + 3] = (int)v12;
        long v13 = ((long)arr_v[v1 + 4]) & 0xFFFFFFFFL;
        long v14 = (v12 >>> 0x20) + (v4 * v13 + v11 + (((long)arr_v1[v2 + 4]) & 0xFFFFFFFFL));
        arr_v2[v3 + 4] = (int)v14;
        long v15 = ((long)arr_v[v1 + 5]) & 0xFFFFFFFFL;
        long v16 = (v14 >>> 0x20) + (v4 * v15 + v13 + (((long)arr_v1[v2 + 5]) & 0xFFFFFFFFL));
        arr_v2[v3 + 5] = (int)v16;
        long v17 = ((long)arr_v[v1 + 6]) & 0xFFFFFFFFL;
        long v18 = (v16 >>> 0x20) + (v4 * v17 + v15 + (((long)arr_v1[v2 + 6]) & 0xFFFFFFFFL));
        arr_v2[v3 + 6] = (int)v18;
        long v19 = ((long)arr_v[v1 + 7]) & 0xFFFFFFFFL;
        long v20 = (v18 >>> 0x20) + (v4 * v19 + v17 + (0xFFFFFFFFL & ((long)arr_v1[v2 + 7])));
        arr_v2[v3 + 7] = (int)v20;
        return (v20 >>> 0x20) + v19;
    }

    public static int mul33DWordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static int mul33WordAdd(int v, int v1, int[] arr_v, int v2) {
    }

    public static int mulAddTo(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int mulAddTo(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int mulByWord(int v, int[] arr_v) {
        long v1 = ((long)v) & 0xFFFFFFFFL;
        long v2 = (((long)arr_v[0]) & 0xFFFFFFFFL) * v1;
        arr_v[0] = (int)v2;
        long v3 = (v2 >>> 0x20) + (((long)arr_v[1]) & 0xFFFFFFFFL) * v1;
        arr_v[1] = (int)v3;
        long v4 = (v3 >>> 0x20) + (((long)arr_v[2]) & 0xFFFFFFFFL) * v1;
        arr_v[2] = (int)v4;
        long v5 = (v4 >>> 0x20) + (((long)arr_v[3]) & 0xFFFFFFFFL) * v1;
        arr_v[3] = (int)v5;
        long v6 = (v5 >>> 0x20) + (((long)arr_v[4]) & 0xFFFFFFFFL) * v1;
        arr_v[4] = (int)v6;
        long v7 = (v6 >>> 0x20) + (((long)arr_v[5]) & 0xFFFFFFFFL) * v1;
        arr_v[5] = (int)v7;
        long v8 = (v7 >>> 0x20) + (((long)arr_v[6]) & 0xFFFFFFFFL) * v1;
        arr_v[6] = (int)v8;
        long v9 = (v8 >>> 0x20) + v1 * (0xFFFFFFFFL & ((long)arr_v[7]));
        arr_v[7] = (int)v9;
        return (int)(v9 >>> 0x20);
    }

    public static int mulByWordAddTo(int v, int[] arr_v, int[] arr_v1) {
    }

    public static int mulWord(int v, int[] arr_v, int[] arr_v1, int v1) {
    }

    public static int mulWordAddTo(int v, int[] arr_v, int v1, int[] arr_v1, int v2) {
    }

    public static int mulWordDwordAdd(int v, long v1, int[] arr_v, int v2) {
    }

    public static void square(int[] arr_v, int v, int[] arr_v1, int v1) {
        int v8;
        long v2 = ((long)arr_v[v]) & 0xFFFFFFFFL;
        int v3 = 16;
        int v5 = 0;
        for(int v4 = 7; true; --v4) {
            long v6 = ((long)arr_v[v + v4]) & 0xFFFFFFFFL;
            long v7 = v6 * v6;
            arr_v1[v1 + (v3 - 1)] = v5 << 0x1F | ((int)(v7 >>> 33));
            v3 += -2;
            arr_v1[v1 + v3] = (int)(v7 >>> 1);
            v8 = (int)v7;
            if(v4 - 1 <= 0) {
                break;
            }
            v5 = v8;
        }
        long v9 = v2 * v2;
        arr_v1[v1] = (int)v9;
        long v10 = ((long)arr_v[v + 1]) & 0xFFFFFFFFL;
        long v11 = ((long)arr_v1[v1 + 2]) & 0xFFFFFFFFL;
        long v12 = (((long)(v8 << 0x1F)) & 0xFFFFFFFFL | v9 >>> 33) + v10 * v2;
        arr_v1[v1 + 1] = ((int)v12) << 1 | ((int)(v9 >>> 0x20)) & 1;
        long v13 = ((long)arr_v[v + 2]) & 0xFFFFFFFFL;
        long v14 = ((long)arr_v1[v1 + 3]) & 0xFFFFFFFFL;
        long v15 = ((long)arr_v1[v1 + 4]) & 0xFFFFFFFFL;
        long v16 = v11 + (v12 >>> 0x20) + v13 * v2;
        arr_v1[v1 + 2] = ((int)v16) << 1 | ((int)v12) >>> 0x1F;
        long v17 = v14 + ((v16 >>> 0x20) + v13 * v10);
        long v18 = v15 + (v17 >>> 0x20);
        long v19 = ((long)arr_v[v + 3]) & 0xFFFFFFFFL;
        long v20 = (((long)arr_v1[v1 + 5]) & 0xFFFFFFFFL) + (v18 >>> 0x20);
        long v21 = (((long)arr_v1[v1 + 6]) & 0xFFFFFFFFL) + (v20 >>> 0x20);
        long v22 = (v17 & 0xFFFFFFFFL) + v19 * v2;
        arr_v1[v1 + 3] = ((int)v22) << 1 | ((int)v16) >>> 0x1F;
        long v23 = (v18 & 0xFFFFFFFFL) + ((v22 >>> 0x20) + v19 * v10);
        long v24 = (v20 & 0xFFFFFFFFL) + ((v23 >>> 0x20) + v19 * v13);
        long v25 = v21 + (v24 >>> 0x20);
        long v26 = ((long)arr_v[v + 4]) & 0xFFFFFFFFL;
        long v27 = (((long)arr_v1[v1 + 7]) & 0xFFFFFFFFL) + (v25 >>> 0x20);
        long v28 = (((long)arr_v1[v1 + 8]) & 0xFFFFFFFFL) + (v27 >>> 0x20);
        long v29 = (v23 & 0xFFFFFFFFL) + v26 * v2;
        arr_v1[v1 + 4] = ((int)v22) >>> 0x1F | ((int)v29) << 1;
        long v30 = (v24 & 0xFFFFFFFFL) + ((v29 >>> 0x20) + v26 * v10);
        long v31 = (v25 & 0xFFFFFFFFL) + ((v30 >>> 0x20) + v26 * v13);
        long v32 = (v27 & 0xFFFFFFFFL) + ((v31 >>> 0x20) + v26 * v19);
        long v33 = v28 + (v32 >>> 0x20);
        long v34 = ((long)arr_v[v + 5]) & 0xFFFFFFFFL;
        long v35 = (((long)arr_v1[v1 + 9]) & 0xFFFFFFFFL) + (v33 >>> 0x20);
        long v36 = (((long)arr_v1[v1 + 10]) & 0xFFFFFFFFL) + (v35 >>> 0x20);
        long v37 = (v30 & 0xFFFFFFFFL) + v34 * v2;
        arr_v1[v1 + 5] = ((int)v29) >>> 0x1F | ((int)v37) << 1;
        long v38 = (v31 & 0xFFFFFFFFL) + ((v37 >>> 0x20) + v34 * v10);
        long v39 = (v32 & 0xFFFFFFFFL) + ((v38 >>> 0x20) + v34 * v13);
        long v40 = (v33 & 0xFFFFFFFFL) + ((v39 >>> 0x20) + v34 * v19);
        long v41 = (v35 & 0xFFFFFFFFL) + ((v40 >>> 0x20) + v34 * v26);
        long v42 = v36 + (v41 >>> 0x20);
        long v43 = ((long)arr_v[v + 6]) & 0xFFFFFFFFL;
        long v44 = (((long)arr_v1[v1 + 11]) & 0xFFFFFFFFL) + (v42 >>> 0x20);
        long v45 = (((long)arr_v1[v1 + 12]) & 0xFFFFFFFFL) + (v44 >>> 0x20);
        long v46 = (v38 & 0xFFFFFFFFL) + v43 * v2;
        arr_v1[v1 + 6] = ((int)v37) >>> 0x1F | ((int)v46) << 1;
        long v47 = (v39 & 0xFFFFFFFFL) + ((v46 >>> 0x20) + v43 * v10);
        long v48 = (v40 & 0xFFFFFFFFL) + ((v47 >>> 0x20) + v43 * v13);
        long v49 = (v41 & 0xFFFFFFFFL) + ((v48 >>> 0x20) + v43 * v19);
        long v50 = (v42 & 0xFFFFFFFFL) + ((v49 >>> 0x20) + v43 * v26);
        long v51 = (v44 & 0xFFFFFFFFL) + ((v50 >>> 0x20) + v43 * v34);
        long v52 = v45 + (v51 >>> 0x20);
        long v53 = ((long)arr_v[v + 7]) & 0xFFFFFFFFL;
        long v54 = (((long)arr_v1[v1 + 13]) & 0xFFFFFFFFL) + (v52 >>> 0x20);
        long v55 = (((long)arr_v1[v1 + 14]) & 0xFFFFFFFFL) + (v54 >>> 0x20);
        long v56 = (v47 & 0xFFFFFFFFL) + v2 * v53;
        arr_v1[v1 + 7] = ((int)v56) << 1 | ((int)v46) >>> 0x1F;
        long v57 = (v48 & 0xFFFFFFFFL) + ((v56 >>> 0x20) + v53 * v10);
        long v58 = (v49 & 0xFFFFFFFFL) + ((v57 >>> 0x20) + v53 * v13);
        long v59 = (v50 & 0xFFFFFFFFL) + ((v58 >>> 0x20) + v53 * v19);
        long v60 = (v51 & 0xFFFFFFFFL) + ((v59 >>> 0x20) + v53 * v26);
        long v61 = (v52 & 0xFFFFFFFFL) + ((v60 >>> 0x20) + v53 * v34);
        long v62 = (v54 & 0xFFFFFFFFL) + ((v61 >>> 0x20) + v53 * v43);
        long v63 = v55 + (v62 >>> 0x20);
        arr_v1[v1 + 8] = ((int)v56) >>> 0x1F | ((int)v57) << 1;
        arr_v1[v1 + 9] = ((int)v57) >>> 0x1F | ((int)v58) << 1;
        arr_v1[v1 + 10] = ((int)v58) >>> 0x1F | ((int)v59) << 1;
        arr_v1[v1 + 11] = ((int)v59) >>> 0x1F | ((int)v60) << 1;
        arr_v1[v1 + 12] = ((int)v60) >>> 0x1F | ((int)v61) << 1;
        arr_v1[v1 + 13] = ((int)v61) >>> 0x1F | ((int)v62) << 1;
        arr_v1[v1 + 14] = ((int)v62) >>> 0x1F | ((int)v63) << 1;
        arr_v1[v1 + 15] = ((int)v63) >>> 0x1F | arr_v1[v1 + 15] + ((int)(v63 >>> 0x20)) << 1;
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }

    public static int sub(int[] arr_v, int v, int[] arr_v1, int v1, int[] arr_v2, int v2) {
    }

    public static int sub(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subBothFrom(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int subFrom(int[] arr_v, int v, int[] arr_v1, int v1) {
        long v2 = (((long)arr_v1[v1]) & 0xFFFFFFFFL) - (((long)arr_v[v]) & 0xFFFFFFFFL);
        arr_v1[v1] = (int)v2;
        int v3 = v1 + 1;
        long v4 = (v2 >> 0x20) + ((((long)arr_v1[v3]) & 0xFFFFFFFFL) - (((long)arr_v[v + 1]) & 0xFFFFFFFFL));
        arr_v1[v3] = (int)v4;
        int v5 = v1 + 2;
        long v6 = (v4 >> 0x20) + ((((long)arr_v1[v5]) & 0xFFFFFFFFL) - (((long)arr_v[v + 2]) & 0xFFFFFFFFL));
        arr_v1[v5] = (int)v6;
        int v7 = v1 + 3;
        long v8 = (v6 >> 0x20) + ((((long)arr_v1[v7]) & 0xFFFFFFFFL) - (((long)arr_v[v + 3]) & 0xFFFFFFFFL));
        arr_v1[v7] = (int)v8;
        int v9 = v1 + 4;
        long v10 = (v8 >> 0x20) + ((((long)arr_v1[v9]) & 0xFFFFFFFFL) - (((long)arr_v[v + 4]) & 0xFFFFFFFFL));
        arr_v1[v9] = (int)v10;
        int v11 = v1 + 5;
        long v12 = (v10 >> 0x20) + ((((long)arr_v1[v11]) & 0xFFFFFFFFL) - (((long)arr_v[v + 5]) & 0xFFFFFFFFL));
        arr_v1[v11] = (int)v12;
        int v13 = v1 + 6;
        long v14 = (v12 >> 0x20) + ((((long)arr_v1[v13]) & 0xFFFFFFFFL) - (((long)arr_v[v + 6]) & 0xFFFFFFFFL));
        arr_v1[v13] = (int)v14;
        int v15 = v1 + 7;
        long v16 = (v14 >> 0x20) + ((((long)arr_v1[v15]) & 0xFFFFFFFFL) - (((long)arr_v[v + 7]) & 0xFFFFFFFFL));
        arr_v1[v15] = (int)v16;
        return (int)(v16 >> 0x20);
    }

    public static int subFrom(int[] arr_v, int[] arr_v1) {
    }

    public static BigInteger toBigInteger(int[] arr_v) {
    }

    public static BigInteger toBigInteger64(long[] arr_v) {
    }

    public static void zero(int[] arr_v) {
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        arr_v[3] = 0;
        arr_v[4] = 0;
        arr_v[5] = 0;
        arr_v[6] = 0;
        arr_v[7] = 0;
    }
}

