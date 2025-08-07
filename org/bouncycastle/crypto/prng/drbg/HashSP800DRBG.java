package org.bouncycastle.crypto.prng.drbg;

import java.util.Hashtable;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.Arrays;

public class HashSP800DRBG implements SP80090DRBG {
    private static final int MAX_BITS_REQUEST;
    private static final byte[] ONE;
    private static final long RESEED_MAX;
    private byte[] _C;
    private byte[] _V;
    private Digest _digest;
    private EntropySource _entropySource;
    private long _reseedCounter;
    private int _securityStrength;
    private int _seedLength;
    private static final Hashtable seedlens;

    static {
    }

    public HashSP800DRBG(Digest digest0, int v, EntropySource entropySource0, byte[] arr_b, byte[] arr_b1) {
        if(v <= Utils.getMaxSecurityStrength(digest0)) {
            if(entropySource0.entropySize() >= v) {
                this._digest = digest0;
                this._entropySource = entropySource0;
                this._securityStrength = v;
                String s = digest0.getAlgorithmName();
                this._seedLength = (int)(((Integer)HashSP800DRBG.seedlens.get(s)));
                byte[] arr_b2 = Arrays.concatenate(this.getEntropy(), arr_b1, arr_b);
                this._V = Utils.hash_df(this._digest, arr_b2, this._seedLength);
                byte[] arr_b3 = this._V;
                byte[] arr_b4 = new byte[arr_b3.length + 1];
                System.arraycopy(arr_b3, 0, arr_b4, 1, arr_b3.length);
                this._C = Utils.hash_df(this._digest, arr_b4, this._seedLength);
                this._reseedCounter = 1L;
                return;
            }
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
    }

    private void addTo(byte[] arr_b, byte[] arr_b1) {
        int v1 = 0;
        for(int v = 1; v <= arr_b1.length; ++v) {
            int v2 = (arr_b[arr_b.length - v] & 0xFF) + (arr_b1[arr_b1.length - v] & 0xFF) + v1;
            v1 = v2 <= 0xFF ? 0 : 1;
            arr_b[arr_b.length - v] = (byte)v2;
        }
        for(int v3 = arr_b1.length + 1; v3 <= arr_b.length; ++v3) {
            int v4 = (arr_b[arr_b.length - v3] & 0xFF) + v1;
            v1 = v4 <= 0xFF ? 0 : 1;
            arr_b[arr_b.length - v3] = (byte)v4;
        }
    }

    private void doHash(byte[] arr_b, byte[] arr_b1) {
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

    private byte[] hash(byte[] arr_b) {
        byte[] arr_b1 = new byte[this._digest.getDigestSize()];
        this.doHash(arr_b, arr_b1);
        return arr_b1;
    }

    private byte[] hashgen(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] arr_b) {
        byte[] arr_b1 = this.getEntropy();
        byte[] arr_b2 = Arrays.concatenate(HashSP800DRBG.ONE, this._V, arr_b1, arr_b);
        this._V = Utils.hash_df(this._digest, arr_b2, this._seedLength);
        byte[] arr_b3 = this._V;
        byte[] arr_b4 = new byte[arr_b3.length + 1];
        arr_b4[0] = 0;
        System.arraycopy(arr_b3, 0, arr_b4, 1, arr_b3.length);
        this._C = Utils.hash_df(this._digest, arr_b4, this._seedLength);
        this._reseedCounter = 1L;
    }
}

