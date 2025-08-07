package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class Shacal2Engine implements BlockCipher {
    private static final int BLOCK_SIZE;
    private static final int[] K;
    private static final int ROUNDS;
    private boolean forEncryption;
    private int[] workingKey;

    static {
        Shacal2Engine.K = new int[]{0x428A2F98, 0x71374491, 0xB5C0FBCF, 0xE9B5DBA5, 0x3956C25B, 0x59F111F1, 0x923F82A4, -1424204075, 0xD807AA98, 310598401, 607225278, 0x550C7DC3, 1925078388, 0x80DEB1FE, -1680079193, 0xC19BF174, 0xE49B69C1, 0xEFBE4786, 0xFC19DC6, 604807628, 0x2DE92C6F, 1249150122, 0x5CB0A9DC, 0x76F988DA, -1740746414, 0xA831C66D, 0xB00327C8, 0xBF597FC7, 0xC6E00BF3, -710438585, 0x6CA6351, 0x14292967, 666307205, 0x2E1B2138, 0x4D2C6DFC, 0x53380D13, 1695183700, 0x766A0ABB, -2117940946, -1838011259, 0xA2BFE8A1, 0xA81A664B, 0xC24B8B70, -949202525, -778901479, 0xD6990624, -200395387, 0x106AA070, 430227734, 0x1E376C08, 659060556, 0x34B0BCB5, 0x391C0CB3, 0x4ED8AA4A, 1537002063, 0x682E6FF3, 0x748F82EE, 2024104815, -2067236844, 0x8CC70208, 0x90BEFFFA, 0xA4506CEB, 0xBEF9A3F7, 0xC67178F2};
    }

    public Shacal2Engine() {
        this.forEncryption = false;
        this.workingKey = null;
    }

    private void byteBlockToInts(byte[] arr_b, int[] arr_v, int v, int v1) {
    }

    private void bytes2ints(byte[] arr_b, int[] arr_v, int v, int v1) {
    }

    private void decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private void encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        int[] arr_v = new int[8];
        this.byteBlockToInts(arr_b, arr_v, v, 0);
        for(int v2 = 0; v2 < 0x40; ++v2) {
            int v3 = ((arr_v[4] >>> 6 | arr_v[4] << -6) ^ (arr_v[4] >>> 11 | arr_v[4] << -11) ^ (arr_v[4] >>> 25 | arr_v[4] << -25)) + (arr_v[4] & arr_v[5] ^ ~arr_v[4] & arr_v[6]) + arr_v[7] + Shacal2Engine.K[v2] + this.workingKey[v2];
            arr_v[7] = arr_v[6];
            arr_v[6] = arr_v[5];
            arr_v[5] = arr_v[4];
            arr_v[4] = arr_v[3] + v3;
            arr_v[3] = arr_v[2];
            arr_v[2] = arr_v[1];
            arr_v[1] = arr_v[0];
            arr_v[0] = v3 + ((arr_v[0] >>> 2 | arr_v[0] << -2) ^ (arr_v[0] >>> 13 | arr_v[0] << -13) ^ (arr_v[0] >>> 22 | arr_v[0] << -22)) + (arr_v[2] & arr_v[3] ^ (arr_v[0] & arr_v[2] ^ arr_v[0] & arr_v[3]));
        }
        this.ints2bytes(arr_v, arr_b1, v1);
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void ints2bytes(int[] arr_v, byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        if(this.workingKey != null) {
            if(v + 0x20 <= arr_b.length) {
                if(v1 + 0x20 <= arr_b1.length) {
                    if(this.forEncryption) {
                        this.encryptBlock(arr_b, v, arr_b1, v1);
                        return 0x20;
                    }
                    this.decryptBlock(arr_b, v, arr_b1, v1);
                    return 0x20;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("Shacal2 not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    public void setKey(byte[] arr_b) {
    }
}

