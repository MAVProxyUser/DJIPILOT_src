package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.Digest;

public class DigestRandomGenerator implements RandomGenerator {
    private static long CYCLE_COUNT;
    private Digest digest;
    private byte[] seed;
    private long seedCounter;
    private byte[] state;
    private long stateCounter;

    static {
    }

    public DigestRandomGenerator(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long v) {
        synchronized(this) {
            this.digestAddCounter(v);
            this.digestUpdate(this.seed);
            this.digestDoFinal(this.seed);
            return;
        }
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] arr_b) {
    }

    private void cycleSeed() {
    }

    private void digestAddCounter(long v) {
    }

    private void digestDoFinal(byte[] arr_b) {
    }

    private void digestUpdate(byte[] arr_b) {
    }

    private void generateState() {
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b) {
        this.nextBytes(arr_b, 0, arr_b.length);
    }

    @Override  // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] arr_b, int v, int v1) {
        synchronized(this) {
            this.generateState();
            for(int v2 = 0; v != v1 + v; ++v2) {
                if(v2 == this.state.length) {
                    this.generateState();
                    v2 = 0;
                }
                arr_b[v] = this.state[v2];
                ++v;
            }
            return;
        }
    }
}

