package org.bouncycastle.crypto.encodings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class OAEPEncoding implements AsymmetricBlockCipher {
    private byte[] defHash;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private Digest mgf1Hash;
    private SecureRandom random;

    public OAEPEncoding(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    public OAEPEncoding(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0) {
    }

    public OAEPEncoding(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, Digest digest1, byte[] arr_b) {
    }

    public OAEPEncoding(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, byte[] arr_b) {
        this(asymmetricBlockCipher0, digest0, digest0, arr_b);
    }

    private void ItoOSP(int v, byte[] arr_b) {
    }

    public byte[] decodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    public byte[] encodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        int v = this.engine.getInputBlockSize();
        return this.forEncryption ? v - 1 - this.defHash.length * 2 : v;
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        int v = this.engine.getOutputBlockSize();
        return this.forEncryption ? v : v - 1 - this.defHash.length * 2;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private byte[] maskGeneratorFunction1(byte[] arr_b, int v, int v1, int v2) {
        byte[] arr_b1 = new byte[v2];
        byte[] arr_b2 = new byte[this.mgf1Hash.getDigestSize()];
        byte[] arr_b3 = new byte[4];
        this.mgf1Hash.reset();
        int v3;
        for(v3 = 0; v3 < v2 / arr_b2.length; ++v3) {
            this.ItoOSP(v3, arr_b3);
            this.mgf1Hash.update(arr_b, v, v1);
            this.mgf1Hash.update(arr_b3, 0, 4);
            this.mgf1Hash.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b1, arr_b2.length * v3, arr_b2.length);
        }
        if(arr_b2.length * v3 < v2) {
            this.ItoOSP(v3, arr_b3);
            this.mgf1Hash.update(arr_b, v, v1);
            this.mgf1Hash.update(arr_b3, 0, 4);
            this.mgf1Hash.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b1, arr_b2.length * v3, arr_b1.length - v3 * arr_b2.length);
        }
        return arr_b1;
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }
}

