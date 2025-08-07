package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSABlindingParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class PSSSigner implements Signer {
    public static final byte TRAILER_IMPLICIT;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest contentDigest;
    private int emBits;
    private int hLen;
    private byte[] mDash;
    private Digest mgfDigest;
    private int mgfhLen;
    private SecureRandom random;
    private int sLen;
    private boolean sSet;
    private byte[] salt;
    private byte trailer;

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, int v) {
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, int v, byte b) {
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, Digest digest1, int v) {
        this(asymmetricBlockCipher0, digest0, digest1, v, -68);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, Digest digest1, int v, byte b) {
        this.cipher = asymmetricBlockCipher0;
        this.contentDigest = digest0;
        this.mgfDigest = digest1;
        this.hLen = digest0.getDigestSize();
        this.mgfhLen = digest1.getDigestSize();
        this.sSet = false;
        this.sLen = v;
        this.salt = new byte[v];
        this.mDash = new byte[v + 8 + this.hLen];
        this.trailer = b;
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, Digest digest1, byte[] arr_b) {
        this(asymmetricBlockCipher0, digest0, digest1, arr_b, -68);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, Digest digest1, byte[] arr_b, byte b) {
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, byte[] arr_b) {
    }

    private void ItoOSP(int v, byte[] arr_b) {
    }

    private void clearBlock(byte[] arr_b) {
        for(int v = 0; v != arr_b.length; ++v) {
            arr_b[v] = 0;
        }
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws CryptoException, DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
        RSAKeyParameters rSAKeyParameters0;
        CipherParameters cipherParameters1;
        if((cipherParameters0 instanceof ParametersWithRandom)) {
            cipherParameters1 = ((ParametersWithRandom)cipherParameters0).getParameters();
            this.random = ((ParametersWithRandom)cipherParameters0).getRandom();
        }
        else {
            if(z) {
                this.random = new SecureRandom();
            }
            cipherParameters1 = cipherParameters0;
        }
        if((cipherParameters1 instanceof RSABlindingParameters)) {
            rSAKeyParameters0 = ((RSABlindingParameters)cipherParameters1).getPublicKey();
            this.cipher.init(z, cipherParameters0);
        }
        else {
            rSAKeyParameters0 = (RSAKeyParameters)cipherParameters1;
            this.cipher.init(z, cipherParameters1);
        }
        this.emBits = rSAKeyParameters0.getModulus().bitLength() - 1;
        int v = this.emBits;
        if(v >= this.hLen * 8 + this.sLen * 8 + 9) {
            this.block = new byte[(v + 7) / 8];
            this.reset();
            return;
        }
        throw new IllegalArgumentException("key too small for specified hash and salt lengths");
    }

    private byte[] maskGeneratorFunction1(byte[] arr_b, int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
        this.contentDigest.update(b);
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
    }
}

