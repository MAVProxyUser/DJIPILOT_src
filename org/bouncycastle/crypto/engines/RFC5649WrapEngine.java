package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;

public class RFC5649WrapEngine implements Wrapper {
    private BlockCipher engine;
    private byte[] extractedAIV;
    private boolean forWrapping;
    private byte[] highOrderIV;
    private KeyParameter param;
    private byte[] preIV;

    public RFC5649WrapEngine(BlockCipher blockCipher0) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
        return this.engine.getAlgorithmName();
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private byte[] padPlaintext(byte[] arr_b) {
        int v = (8 - arr_b.length % 8) % 8;
        byte[] arr_b1 = new byte[arr_b.length + v];
        System.arraycopy(arr_b, 0, arr_b1, 0, arr_b.length);
        if(v != 0) {
            System.arraycopy(new byte[v], 0, arr_b1, arr_b.length, v);
        }
        return arr_b1;
    }

    private byte[] rfc3394UnwrapNoIvCheck(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] arr_b, int v, int v1) {
    }
}

