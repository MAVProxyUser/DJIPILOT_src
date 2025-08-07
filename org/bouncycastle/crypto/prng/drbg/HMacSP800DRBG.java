package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.Arrays;

public class HMacSP800DRBG implements SP80090DRBG {
    private static final int MAX_BITS_REQUEST;
    private static final long RESEED_MAX;
    private byte[] _K;
    private byte[] _V;
    private EntropySource _entropySource;
    private Mac _hMac;
    private long _reseedCounter;
    private int _securityStrength;

    public HMacSP800DRBG(Mac mac0, int v, EntropySource entropySource0, byte[] arr_b, byte[] arr_b1) {
        if(v <= Utils.getMaxSecurityStrength(mac0)) {
            if(entropySource0.entropySize() >= v) {
                this._securityStrength = v;
                this._entropySource = entropySource0;
                this._hMac = mac0;
                byte[] arr_b2 = Arrays.concatenate(this.getEntropy(), arr_b1, arr_b);
                this._K = new byte[mac0.getMacSize()];
                this._V = new byte[this._K.length];
                Arrays.fill(this._V, 1);
                this.hmac_DRBG_Update(arr_b2);
                this._reseedCounter = 1L;
                return;
            }
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] arr_b, byte[] arr_b1, boolean z) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
    }

    private byte[] getEntropy() {
        byte[] arr_b = this._entropySource.getEntropy();
        if(arr_b.length >= (this._securityStrength + 7) / 8) {
            return arr_b;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private void hmac_DRBG_Update(byte[] arr_b) {
    }

    private void hmac_DRBG_Update_Func(byte[] arr_b, byte b) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] arr_b) {
    }
}

