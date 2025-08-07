package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;

public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int GF256_FDBK;
    private static final int GF256_FDBK_2;
    private static final int GF256_FDBK_4;
    private static final int INPUT_WHITEN;
    private static final int MAX_KEY_BITS;
    private static final int MAX_ROUNDS;
    private static final int OUTPUT_WHITEN;
    private static final byte[][] P;
    private static final int P_00;
    private static final int P_01;
    private static final int P_02;
    private static final int P_03;
    private static final int P_04;
    private static final int P_10;
    private static final int P_11;
    private static final int P_12;
    private static final int P_13;
    private static final int P_14;
    private static final int P_20;
    private static final int P_21;
    private static final int P_22;
    private static final int P_23;
    private static final int P_24;
    private static final int P_30;
    private static final int P_31;
    private static final int P_32;
    private static final int P_33;
    private static final int P_34;
    private static final int ROUNDS;
    private static final int ROUND_SUBKEYS;
    private static final int RS_GF_FDBK;
    private static final int SK_BUMP;
    private static final int SK_ROTL;
    private static final int SK_STEP;
    private static final int TOTAL_SUBKEYS;
    private boolean encrypting;
    private int[] gMDS0;
    private int[] gMDS1;
    private int[] gMDS2;
    private int[] gMDS3;
    private int[] gSBox;
    private int[] gSubKeys;
    private int k64Cnt;
    private byte[] workingKey;

    static {
    }

    private void Bits32ToBytes(int v, byte[] arr_b, int v1) {
    }

    private int BytesTo32Bits(byte[] arr_b, int v) {
        return (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
    }

    private int F32(int v, int[] arr_v) {
    }

    private int Fe32_0(int v) {
        return this.gSBox[(v >>> 24 & 0xFF) * 2 + 0x201] ^ (this.gSBox[(v & 0xFF) * 2] ^ this.gSBox[(v >>> 8 & 0xFF) * 2 + 1] ^ this.gSBox[(v >>> 16 & 0xFF) * 2 + 0x200]);
    }

    private int Fe32_3(int v) {
    }

    private int LFSR1(int v) {
    }

    private int LFSR2(int v) {
        return v >> 2 ^ ((v & 2) == 0 ? 0 : 180) ^ ((v & 1) == 0 ? 0 : 90);
    }

    private int Mx_X(int v) {
    }

    private int Mx_Y(int v) {
    }

    private int RS_MDS_Encode(int v, int v1) {
    }

    private int RS_rem(int v) {
    }

    private int b0(int v) {
    }

    private int b1(int v) {
    }

    private int b2(int v) {
    }

    private int b3(int v) {
        return v >>> 24 & 0xFF;
    }

    private void decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int v2 = this.BytesTo32Bits(arr_b, v) ^ this.gSubKeys[0];
        int v3 = this.BytesTo32Bits(arr_b, v + 4) ^ this.gSubKeys[1];
        int v4 = this.BytesTo32Bits(arr_b, v + 8) ^ this.gSubKeys[2];
        int v5 = this.BytesTo32Bits(arr_b, v + 12) ^ this.gSubKeys[3];
        int v7 = 0;
        for(int v6 = 8; v7 < 16; v6 += 4) {
            int v8 = this.Fe32_0(v2);
            int v9 = this.Fe32_3(v3);
            int[] arr_v = this.gSubKeys;
            int v10 = v4 ^ v8 + v9 + arr_v[v6];
            v4 = v10 >>> 1 | v10 << 0x1F;
            v5 = (v5 >>> 0x1F | v5 << 1) ^ v8 + v9 * 2 + arr_v[v6 + 1];
            int v11 = this.Fe32_0(v4);
            int v12 = this.Fe32_3(v5);
            int[] arr_v1 = this.gSubKeys;
            int v13 = v2 ^ v11 + v12 + arr_v1[v6 + 2];
            v2 = v13 >>> 1 | v13 << 0x1F;
            v7 += 2;
            v3 = (v3 << 1 | v3 >>> 0x1F) ^ v11 + v12 * 2 + arr_v1[v6 + 3];
        }
        this.Bits32ToBytes(this.gSubKeys[4] ^ v4, arr_b1, v1);
        this.Bits32ToBytes(v5 ^ this.gSubKeys[5], arr_b1, v1 + 4);
        this.Bits32ToBytes(this.gSubKeys[6] ^ v2, arr_b1, v1 + 8);
        this.Bits32ToBytes(this.gSubKeys[7] ^ v3, arr_b1, v1 + 12);
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Twofish";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof KeyParameter)) {
            this.encrypting = z;
            this.workingKey = ((KeyParameter)cipherParameters0).getKey();
            this.k64Cnt = this.workingKey.length / 8;
            this.setKey(this.workingKey);
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to Twofish init - " + cipherParameters0.getClass().getName());
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        byte[] arr_b = this.workingKey;
        if(arr_b != null) {
            this.setKey(arr_b);
        }
    }

    private void setKey(byte[] arr_b) {
    }
}

