package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class RFC3394WrapEngine implements Wrapper {
    private BlockCipher engine;
    private boolean forWrapping;
    private byte[] iv;
    private KeyParameter param;
    private boolean wrapCipherMode;

    public RFC3394WrapEngine(BlockCipher blockCipher0) {
    }

    public RFC3394WrapEngine(BlockCipher blockCipher0, boolean z) {
        this.iv = new byte[]{-90, -90, -90, -90, -90, -90, -90, -90};
        this.engine = blockCipher0;
        this.wrapCipherMode = ((int)z) ^ 1;
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public void init(boolean z, CipherParameters cipherParameters0) {
        this.forWrapping = z;
        if((cipherParameters0 instanceof ParametersWithRandom)) {
            cipherParameters0 = ((ParametersWithRandom)cipherParameters0).getParameters();
        }
        if((cipherParameters0 instanceof KeyParameter)) {
            this.param = (KeyParameter)cipherParameters0;
            return;
        }
        if((cipherParameters0 instanceof ParametersWithIV)) {
            this.iv = ((ParametersWithIV)cipherParameters0).getIV();
            this.param = (KeyParameter)((ParametersWithIV)cipherParameters0).getParameters();
            if(this.iv.length != 8) {
                throw new IllegalArgumentException("IV not equal to 8");
            }
        }
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] arr_b, int v, int v1) {
    }
}

