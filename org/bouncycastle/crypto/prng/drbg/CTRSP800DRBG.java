package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.Arrays;

public class CTRSP800DRBG implements SP80090DRBG {
    private static final int AES_MAX_BITS_REQUEST;
    private static final long AES_RESEED_MAX;
    private static final byte[] K_BITS;
    private static final int TDEA_MAX_BITS_REQUEST;
    private static final long TDEA_RESEED_MAX;
    private byte[] _Key;
    private byte[] _V;
    private BlockCipher _engine;
    private EntropySource _entropySource;
    private boolean _isTDEA;
    private int _keySizeInBits;
    private long _reseedCounter;
    private int _securityStrength;
    private int _seedLength;

    static {
    }

    public CTRSP800DRBG(BlockCipher blockCipher0, int v, int v1, EntropySource entropySource0, byte[] arr_b, byte[] arr_b1) {
    }

    private void BCC(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
    }

    private byte[] Block_Cipher_df(byte[] arr_b, int v) {
    }

    private void CTR_DRBG_Instantiate_algorithm(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
        byte[] arr_b3 = this.Block_Cipher_df(Arrays.concatenate(arr_b, arr_b1, arr_b2), this._seedLength);
        int v = this._engine.getBlockSize();
        this._Key = new byte[(this._keySizeInBits + 7) / 8];
        this._V = new byte[v];
        this.CTR_DRBG_Update(arr_b3, this._Key, this._V);
        this._reseedCounter = 1L;
    }

    private void CTR_DRBG_Reseed_algorithm(byte[] arr_b) {
    }

    private void CTR_DRBG_Update(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    private void XOR(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, int v) {
    }

    private void addOneTo(byte[] arr_b) {
        int v1 = 1;
        for(int v = 1; v <= arr_b.length; ++v) {
            int v2 = (arr_b[arr_b.length - v] & 0xFF) + v1;
            v1 = v2 <= 0xFF ? 0 : 1;
            arr_b[arr_b.length - v] = (byte)v2;
        }
    }

    private void copyIntToByteArray(byte[] arr_b, int v, int v1) {
    }

    byte[] expandKey(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] arr_b, byte[] arr_b1, boolean z) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
    }

    private byte[] getEntropy() {
    }

    private int getMaxSecurityStrength(BlockCipher blockCipher0, int v) {
    }

    private boolean isTDEA(BlockCipher blockCipher0) {
    }

    private void padKey(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] arr_b) {
        this.CTR_DRBG_Reseed_algorithm(arr_b);
    }
}

