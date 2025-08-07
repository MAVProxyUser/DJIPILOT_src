package org.bouncycastle.crypto.prng;

public class VMPCRandomGenerator implements RandomGenerator {
    private byte[] P;
    private byte n;
    private byte s;

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long v) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] arr_b) {
        for(int v = 0; v < arr_b.length; ++v) {
            byte[] arr_b1 = this.P;
            int v1 = this.n;
            this.s = arr_b1[this.s + arr_b1[v1 & 0xFF] + arr_b[v] & 0xFF];
            byte b = arr_b1[v1 & 0xFF];
            int v2 = this.s;
            arr_b1[v1 & 0xFF] = arr_b1[v2 & 0xFF];
            arr_b1[v2 & 0xFF] = b;
            this.n = (byte)(v1 + 1 & 0xFF);
        }
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b, int v, int v1) {
    }
}

