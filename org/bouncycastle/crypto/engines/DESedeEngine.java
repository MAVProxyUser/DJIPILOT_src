package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;

public class DESedeEngine extends DESEngine {
    protected static final int BLOCK_SIZE;
    private boolean forEncryption;
    private int[] workingKey1;
    private int[] workingKey2;
    private int[] workingKey3;

    @Override  // org.bouncycastle.crypto.engines.DESEngine
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.engines.DESEngine
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.engines.DESEngine
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.engines.DESEngine
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.engines.DESEngine
    public void reset() {
    }
}

