package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class RSABlindingEngine implements AsymmetricBlockCipher {
    private BigInteger blindingFactor;
    private RSACoreEngine core;
    private boolean forEncryption;
    private RSAKeyParameters key;

    private BigInteger blindMessage(BigInteger bigInteger0) {
        return bigInteger0.multiply(this.blindingFactor.modPow(this.key.getExponent(), this.key.getModulus())).mod(this.key.getModulus());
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
        BigInteger bigInteger1;
        BigInteger bigInteger0 = this.core.convertInput(arr_b, v, v1);
        if(this.forEncryption) {
            bigInteger1 = this.blindMessage(bigInteger0);
            return this.core.convertOutput(bigInteger1);
        }
        bigInteger1 = this.unblindMessage(bigInteger0);
        return this.core.convertOutput(bigInteger1);
    }

    private BigInteger unblindMessage(BigInteger bigInteger0) {
    }
}

