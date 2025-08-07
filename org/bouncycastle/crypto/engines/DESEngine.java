package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class DESEngine implements BlockCipher {
    protected static final int BLOCK_SIZE;
    private static final int[] SP1;
    private static final int[] SP2;
    private static final int[] SP3;
    private static final int[] SP4;
    private static final int[] SP5;
    private static final int[] SP6;
    private static final int[] SP7;
    private static final int[] SP8;
    private static final int[] bigbyte;
    private static final short[] bytebit;
    private static final byte[] pc1;
    private static final byte[] pc2;
    private static final byte[] totrot;
    private int[] workingKey;

    static {
        DESEngine.bytebit = new short[]{0x80, 0x40, 0x20, 16, 8, 4, 2, 1};
        DESEngine.bigbyte = new int[]{0x800000, 0x400000, 0x200000, 0x100000, 0x80000, 0x40000, 0x20000, 0x10000, 0x8000, 0x4000, 0x2000, 0x1000, 0x800, 0x400, 0x200, 0x100, 0x80, 0x40, 0x20, 16, 8, 4, 2, 1};
        DESEngine.pc1 = new byte[]{56, 0x30, 40, 0x20, 24, 16, 8, 0, 57, 49, 41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 26, 18, 10, 2, 59, 51, 43, 35, 62, 54, 46, 38, 30, 22, 14, 6, 61, 53, 45, 37, 29, 21, 13, 5, 60, 52, 44, 36, 28, 20, 12, 4, 27, 19, 11, 3};
        DESEngine.totrot = new byte[]{1, 2, 4, 6, 8, 10, 12, 14, 15, 17, 19, 21, 23, 25, 27, 28};
        DESEngine.pc2 = new byte[]{13, 16, 10, 23, 0, 4, 2, 27, 14, 5, 20, 9, 22, 18, 11, 3, 25, 7, 15, 6, 26, 19, 12, 1, 40, 51, 30, 36, 46, 54, 29, 39, 50, 44, 0x20, 0x2F, 43, 0x30, 38, 55, 33, 52, 45, 41, 49, 35, 28, 0x1F};
        DESEngine.SP1 = new int[]{0x1010400, 0, 0x10000, 0x1010404, 0x1010004, 0x10404, 4, 0x10000, 0x400, 0x1010400, 0x1010404, 0x400, 0x1000404, 0x1010004, 0x1000000, 4, 0x404, 0x1000400, 0x1000400, 0x10400, 0x10400, 0x1010000, 0x1010000, 0x1000404, 0x10004, 0x1000004, 0x1000004, 0x10004, 0, 0x404, 0x10404, 0x1000000, 0x10000, 0x1010404, 4, 0x1010000, 0x1010400, 0x1000000, 0x1000000, 0x400, 0x1010004, 0x10000, 0x10400, 0x1000004, 0x400, 4, 0x1000404, 0x10404, 0x1010404, 0x10004, 0x1010000, 0x1000404, 0x1000004, 0x404, 0x10404, 0x1010400, 0x404, 0x1000400, 0x1000400, 0, 0x10004, 0x10400, 0, 0x1010004};
        DESEngine.SP2 = new int[]{0x80108020, 0x80008000, 0x8000, 0x108020, 0x100000, 0x20, 0x80100020, 0x80008020, 0x80000020, 0x80108020, 0x80108000, 0x80000000, 0x80008000, 0x100000, 0x20, 0x80100020, 0x108000, 0x100020, 0x80008020, 0, 0x80000000, 0x8000, 0x108020, 0x80100000, 0x100020, 0x80000020, 0, 0x108000, 0x8020, 0x80108000, 0x80100000, 0x8020, 0, 0x108020, 0x80100020, 0x100000, 0x80008020, 0x80100000, 0x80108000, 0x8000, 0x80100000, 0x80008000, 0x20, 0x80108020, 0x108020, 0x20, 0x8000, 0x80000000, 0x8020, 0x80108000, 0x100000, 0x80000020, 0x100020, 0x80008020, 0x80000020, 0x100020, 0x108000, 0, 0x80008000, 0x8020, 0x80000000, 0x80100020, 0x80108020, 0x108000};
        DESEngine.SP3 = new int[]{520, 0x8020200, 0, 0x8020008, 0x8000200, 0, 0x20208, 0x8000200, 0x20008, 0x8000008, 0x8000008, 0x20000, 0x8020208, 0x20008, 0x8020000, 520, 0x8000000, 8, 0x8020200, 0x200, 0x20200, 0x8020000, 0x8020008, 0x20208, 0x8000208, 0x20200, 0x20000, 0x8000208, 8, 0x8020208, 0x200, 0x8000000, 0x8020200, 0x8000000, 0x20008, 520, 0x20000, 0x8020200, 0x8000200, 0, 0x200, 0x20008, 0x8020208, 0x8000200, 0x8000008, 0x200, 0, 0x8020008, 0x8000208, 0x20000, 0x8000000, 0x8020208, 8, 0x20208, 0x20200, 0x8000008, 0x8020000, 0x8000208, 520, 0x8020000, 0x20208, 8, 0x8020008, 0x20200};
        DESEngine.SP4 = new int[]{0x802001, 0x2081, 0x2081, 0x80, 0x802080, 0x800081, 0x800001, 0x2001, 0, 0x802000, 0x802000, 0x802081, 0x81, 0, 0x800080, 0x800001, 1, 0x2000, 0x800000, 0x802001, 0x80, 0x800000, 0x2001, 0x2080, 0x800081, 1, 0x2080, 0x800080, 0x2000, 0x802080, 0x802081, 0x81, 0x800080, 0x800001, 0x802000, 0x802081, 0x81, 0, 0, 0x802000, 0x2080, 0x800080, 0x800081, 1, 0x802001, 0x2081, 0x2081, 0x80, 0x802081, 0x81, 1, 0x2000, 0x800001, 0x2001, 0x802080, 0x800081, 0x2001, 0x2080, 0x800000, 0x802001, 0x80, 0x800000, 0x2000, 0x802080};
        DESEngine.SP5 = new int[]{0x100, 0x2080100, 0x2080000, 0x42000100, 0x80000, 0x100, 0x40000000, 0x2080000, 0x40080100, 0x80000, 0x2000100, 0x40080100, 0x42000100, 0x42080000, 0x80100, 0x40000000, 0x2000000, 0x40080000, 0x40080000, 0, 0x40000100, 0x42080100, 0x42080100, 0x2000100, 0x42080000, 0x40000100, 0, 0x42000000, 0x2080100, 0x2000000, 0x42000000, 0x80100, 0x80000, 0x42000100, 0x100, 0x2000000, 0x40000000, 0x2080000, 0x42000100, 0x40080100, 0x2000100, 0x40000000, 0x42080000, 0x2080100, 0x40080100, 0x100, 0x2000000, 0x42080000, 0x42080100, 0x80100, 0x42000000, 0x42080100, 0x2080000, 0, 0x40080000, 0x42000000, 0x80100, 0x2000100, 0x40000100, 0x80000, 0, 0x40080000, 0x2080100, 0x40000100};
        DESEngine.SP6 = new int[]{0x20000010, 0x20400000, 0x4000, 0x20404010, 0x20400000, 16, 0x20404010, 0x400000, 0x20004000, 0x404010, 0x400000, 0x20000010, 0x400010, 0x20004000, 0x20000000, 0x4010, 0, 0x400010, 0x20004010, 0x4000, 0x404000, 0x20004010, 16, 0x20400010, 0x20400010, 0, 0x404010, 0x20404000, 0x4010, 0x404000, 0x20404000, 0x20000000, 0x20004000, 16, 0x20400010, 0x404000, 0x20404010, 0x400000, 0x4010, 0x20000010, 0x400000, 0x20004000, 0x20000000, 0x4010, 0x20000010, 0x20404010, 0x404000, 0x20400000, 0x404010, 0x20404000, 0, 0x20400010, 16, 0x4000, 0x20400000, 0x404010, 0x4000, 0x400010, 0x20004010, 0, 0x20404000, 0x20000000, 0x400010, 0x20004010};
        DESEngine.SP7 = new int[]{0x200000, 0x4200002, 0x4000802, 0, 0x800, 0x4000802, 0x200802, 0x4200800, 0x4200802, 0x200000, 0, 0x4000002, 2, 0x4000000, 0x4200002, 2050, 0x4000800, 0x200802, 0x200002, 0x4000800, 0x4000002, 0x4200000, 0x4200800, 0x200002, 0x4200000, 0x800, 2050, 0x4200802, 0x200800, 2, 0x4000000, 0x200800, 0x4000000, 0x200800, 0x200000, 0x4000802, 0x4000802, 0x4200002, 0x4200002, 2, 0x200002, 0x4000000, 0x4000800, 0x200000, 0x4200800, 2050, 0x200802, 0x4200800, 2050, 0x4000002, 0x4200802, 0x4200000, 0x200800, 0, 2, 0x4200802, 0, 0x200802, 0x4200000, 0x800, 0x4000002, 0x4000800, 0x800, 0x200002};
        DESEngine.SP8 = new int[]{0x10001040, 0x1000, 0x40000, 0x10041040, 0x10000000, 0x10001040, 0x40, 0x10000000, 0x40040, 0x10040000, 0x10041040, 0x41000, 0x10041000, 0x41040, 0x1000, 0x40, 0x10040000, 0x10000040, 0x10001000, 0x1040, 0x41000, 0x40040, 0x10040040, 0x10041000, 0x1040, 0, 0, 0x10040040, 0x10000040, 0x10001000, 0x41040, 0x40000, 0x41040, 0x40000, 0x10041000, 0x1000, 0x40, 0x10040040, 0x1000, 0x41040, 0x10001000, 0x40, 0x10000040, 0x10040000, 0x10040040, 0x10000000, 0x40000, 0x10001040, 0, 0x10041040, 0x40040, 0x10000040, 0x10040000, 0x10001000, 0x10001040, 0, 0x10041040, 0x41000, 0x41000, 0x1040, 0x1040, 0x40040, 0x10000000, 0x10041000};
    }

    protected void desFunc(int[] arr_v, byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v2 = (arr_b[v] & 0xFF) << 24 | (arr_b[v + 1] & 0xFF) << 16 | (arr_b[v + 2] & 0xFF) << 8 | arr_b[v + 3] & 0xFF;
        int v3 = (arr_b[v + 4] & 0xFF) << 24 | (arr_b[v + 5] & 0xFF) << 16 | (arr_b[v + 6] & 0xFF) << 8 | arr_b[v + 7] & 0xFF;
        int v4 = (v2 >>> 4 ^ v3) & 0xF0F0F0F;
        int v5 = v3 ^ v4;
        int v6 = v2 ^ v4 << 4;
        int v7 = (v6 >>> 16 ^ v5) & 0xFFFF;
        int v8 = v5 ^ v7;
        int v9 = v6 ^ v7 << 16;
        int v10 = (v8 >>> 2 ^ v9) & 0x33333333;
        int v11 = v9 ^ v10;
        int v12 = v8 ^ v10 << 2;
        int v13 = (v12 >>> 8 ^ v11) & 0xFF00FF;
        int v14 = v11 ^ v13;
        int v15 = v12 ^ v13 << 8;
        int v16 = v15 >>> 0x1F & 1 | v15 << 1;
        int v17 = (v14 ^ v16) & 0xAAAAAAAA;
        int v18 = v14 ^ v17;
        int v19 = v16 ^ v17;
        int v20 = v18 >>> 0x1F & 1 | v18 << 1;
        for(int v21 = 0; v21 < 8; ++v21) {
            int v22 = (v19 << 28 | v19 >>> 4) ^ arr_v[v21 * 4];
            int v23 = DESEngine.SP1[v22 >>> 24 & 0x3F] | (DESEngine.SP7[v22 & 0x3F] | DESEngine.SP5[v22 >>> 8 & 0x3F] | DESEngine.SP3[v22 >>> 16 & 0x3F]);
            int v24 = arr_v[v21 * 4 + 1] ^ v19;
            v20 ^= v23 | DESEngine.SP8[v24 & 0x3F] | DESEngine.SP6[v24 >>> 8 & 0x3F] | DESEngine.SP4[v24 >>> 16 & 0x3F] | DESEngine.SP2[v24 >>> 24 & 0x3F];
            int v25 = (v20 << 28 | v20 >>> 4) ^ arr_v[v21 * 4 + 2];
            int v26 = DESEngine.SP1[v25 >>> 24 & 0x3F] | (DESEngine.SP7[v25 & 0x3F] | DESEngine.SP5[v25 >>> 8 & 0x3F] | DESEngine.SP3[v25 >>> 16 & 0x3F]);
            int v27 = arr_v[v21 * 4 + 3] ^ v20;
            v19 ^= v26 | DESEngine.SP8[v27 & 0x3F] | DESEngine.SP6[v27 >>> 8 & 0x3F] | DESEngine.SP4[v27 >>> 16 & 0x3F] | DESEngine.SP2[v27 >>> 24 & 0x3F];
        }
        int v28 = v19 >>> 1 | v19 << 0x1F;
        int v29 = (v20 ^ v28) & 0xAAAAAAAA;
        int v30 = v20 ^ v29;
        int v31 = v28 ^ v29;
        int v32 = v30 >>> 1 | v30 << 0x1F;
        int v33 = (v32 >>> 8 ^ v31) & 0xFF00FF;
        int v34 = v31 ^ v33;
        int v35 = v32 ^ v33 << 8;
        int v36 = (v35 >>> 2 ^ v34) & 0x33333333;
        int v37 = v34 ^ v36;
        int v38 = v35 ^ v36 << 2;
        int v39 = (v37 >>> 16 ^ v38) & 0xFFFF;
        int v40 = v38 ^ v39;
        int v41 = v37 ^ v39 << 16;
        int v42 = (v41 >>> 4 ^ v40) & 0xF0F0F0F;
        int v43 = v40 ^ v42;
        int v44 = v41 ^ v42 << 4;
        arr_b1[v1] = (byte)(v44 >>> 24 & 0xFF);
        arr_b1[v1 + 1] = (byte)(v44 >>> 16 & 0xFF);
        arr_b1[v1 + 2] = (byte)(v44 >>> 8 & 0xFF);
        arr_b1[v1 + 3] = (byte)(v44 & 0xFF);
        arr_b1[v1 + 4] = (byte)(v43 >>> 24 & 0xFF);
        arr_b1[v1 + 5] = (byte)(v43 >>> 16 & 0xFF);
        arr_b1[v1 + 6] = (byte)(v43 >>> 8 & 0xFF);
        arr_b1[v1 + 7] = (byte)(v43 & 0xFF);
    }

    protected int[] generateWorkingKey(boolean z, byte[] arr_b) {
        int[] arr_v = new int[0x20];
        boolean[] arr_z = new boolean[56];
        boolean[] arr_z1 = new boolean[56];
        for(int v1 = 0; true; ++v1) {
            boolean z1 = true;
            if(v1 >= 56) {
                break;
            }
            int v2 = DESEngine.pc1[v1];
            if((DESEngine.bytebit[v2 & 7] & arr_b[v2 >>> 3]) == 0) {
                z1 = false;
            }
            arr_z[v1] = z1;
        }
        for(int v3 = 0; v3 < 16; ++v3) {
            int v4 = z ? v3 << 1 : 15 - v3 << 1;
            arr_v[v4 + 1] = 0;
            arr_v[v4] = 0;
            for(int v5 = 0; v5 < 28; ++v5) {
                int v7 = DESEngine.totrot[v3] + v5;
                arr_z1[v5] = v7 < 28 ? arr_z[v7] : arr_z[v7 - 28];
            }
            for(int v6 = 28; v6 < 56; ++v6) {
                int v8 = DESEngine.totrot[v3] + v6;
                arr_z1[v6] = v8 < 56 ? arr_z[v8] : arr_z[v8 - 28];
            }
            for(int v9 = 0; v9 < 24; ++v9) {
                if(arr_z1[DESEngine.pc2[v9]]) {
                    arr_v[v4] |= DESEngine.bigbyte[v9];
                }
                if(arr_z1[DESEngine.pc2[v9 + 24]]) {
                    arr_v[v4 + 1] |= DESEngine.bigbyte[v9];
                }
            }
        }
        for(int v = 0; v != 0x20; v += 2) {
            int v10 = arr_v[v];
            int v11 = arr_v[v + 1];
            arr_v[v] = (0xFC0000 & v11) >>> 10 | ((v10 & 0xFC0000) << 6 | (v10 & 0xFC0) << 10) | (v11 & 0xFC0) >>> 6;
            arr_v[v + 1] = (v10 & 0x3F) << 16 | (v10 & 0x3F000) << 12 | (0x3F000 & v11) >>> 4 | v11 & 0x3F;
        }
        return arr_v;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int[] arr_v = this.workingKey;
        if(arr_v != null) {
            if(v + 8 <= arr_b.length) {
                if(v1 + 8 <= arr_b1.length) {
                    this.desFunc(arr_v, arr_b, v, arr_b1, v1);
                    return 8;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("DES engine not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

