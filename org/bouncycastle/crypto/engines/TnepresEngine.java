package org.bouncycastle.crypto.engines;

public final class TnepresEngine extends SerpentEngineBase {
    @Override  // org.bouncycastle.crypto.engines.SerpentEngineBase
    protected void decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.engines.SerpentEngineBase
    protected void encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.engines.SerpentEngineBase
    public String getAlgorithmName() {
        return "Tnepres";
    }

    @Override  // org.bouncycastle.crypto.engines.SerpentEngineBase
    protected int[] makeWorkingKey(byte[] arr_b) throws IllegalArgumentException {
    }
}

