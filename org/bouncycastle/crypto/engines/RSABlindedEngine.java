package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class RSABlindedEngine implements AsymmetricBlockCipher {
    private static final BigInteger ONE;
    private RSACoreEngine core;
    private RSAKeyParameters key;
    private SecureRandom random;

    static {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        return this.core.getInputBlockSize();
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) {
    }
}

