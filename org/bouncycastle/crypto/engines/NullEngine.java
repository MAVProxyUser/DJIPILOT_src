package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class NullEngine implements BlockCipher {
    protected static final int DEFAULT_BLOCK_SIZE;
    private final int blockSize;
    private boolean initialised;

    public NullEngine() {
    }

    public NullEngine(int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        int v4;
        if(this.initialised) {
            int v2 = this.blockSize;
            if(v + v2 <= arr_b.length) {
                if(v2 + v1 <= arr_b1.length) {
                    for(int v3 = 0; true; ++v3) {
                        v4 = this.blockSize;
                        if(v3 >= v4) {
                            return v4;
                        }
                        arr_b1[v1 + v3] = arr_b[v + v3];
                    }
                    return v4;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("Null engine not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

