package org.bouncycastle.crypto.engines;

public class ChaCha7539Engine extends Salsa20Engine {
    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter(long v) {
        if(((int)(v >>> 0x20)) <= 0) {
            int v1 = this.engineState[12];
            this.engineState[12] += (int)v;
            if(v1 != 0 && this.engineState[12] < v1) {
                throw new IllegalStateException("attempt to increase counter past 2^32.");
            }
            return;
        }
        throw new IllegalStateException("attempt to increase counter past 2^32.");
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void generateKeyStream(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected long getCounter() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected int getNonceSize() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void resetCounter() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter(long v) {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void setKey(byte[] arr_b, byte[] arr_b1) {
    }
}

