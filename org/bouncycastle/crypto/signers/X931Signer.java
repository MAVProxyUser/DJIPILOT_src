package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.util.BigIntegers;

public class X931Signer implements Signer {
    public static final int TRAILER_IMPLICIT;
    public static final int TRAILER_RIPEMD128;
    public static final int TRAILER_RIPEMD160;
    public static final int TRAILER_SHA1;
    public static final int TRAILER_SHA224;
    public static final int TRAILER_SHA256;
    public static final int TRAILER_SHA384;
    public static final int TRAILER_SHA512;
    public static final int TRAILER_WHIRLPOOL;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private RSAKeyParameters kParam;
    private int keyBits;
    private int trailer;

    public X931Signer(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0) {
    }

    public X931Signer(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, boolean z) {
    }

    private void clearBlock(byte[] arr_b) {
    }

    private void createSignatureBlock() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws CryptoException {
        this.createSignatureBlock();
        BigInteger bigInteger0 = new BigInteger(1, this.cipher.processBlock(this.block, 0, this.block.length));
        this.clearBlock(this.block);
        BigInteger bigInteger1 = bigInteger0.min(this.kParam.getModulus().subtract(bigInteger0));
        return BigIntegers.asUnsignedByteArray((this.kParam.getModulus().bitLength() + 7) / 8, bigInteger1);
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
        this.digest.reset();
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
    }
}

