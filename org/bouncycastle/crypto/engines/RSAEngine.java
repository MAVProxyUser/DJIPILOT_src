package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;

public class RSAEngine implements AsymmetricBlockCipher {
    private RSACoreEngine core;

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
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

