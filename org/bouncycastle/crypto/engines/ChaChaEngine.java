package org.bouncycastle.crypto.engines;

public class ChaChaEngine extends Salsa20Engine {
    public ChaChaEngine() {
    }

    public ChaChaEngine(int v) {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter() {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void advanceCounter(long v) {
    }

    public static void chachaCore(int v, int[] arr_v, int[] arr_v1) {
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
    protected void resetCounter() {
        int[] arr_v = this.engineState;
        this.engineState[13] = 0;
        arr_v[12] = 0;
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter() {
        if(this.engineState[12] == 0 && this.engineState[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int[] arr_v = this.engineState;
        int v = arr_v[12] - 1;
        arr_v[12] = v;
        if(v == -1) {
            --this.engineState[13];
        }
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void retreatCounter(long v) {
    }

    @Override  // org.bouncycastle.crypto.engines.Salsa20Engine
    protected void setKey(byte[] arr_b, byte[] arr_b1) {
    }
}

