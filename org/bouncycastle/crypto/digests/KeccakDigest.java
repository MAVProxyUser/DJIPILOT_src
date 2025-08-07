package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;

public class KeccakDigest implements ExtendedDigest {
    long[] C;
    private static int[] KeccakRhoOffsets;
    private static long[] KeccakRoundConstants;
    protected int bitsAvailableForSqueezing;
    protected int bitsInQueue;
    long[] chiC;
    protected byte[] chunk;
    protected byte[] dataQueue;
    protected int fixedOutputLength;
    protected byte[] oneByte;
    protected int rate;
    protected boolean squeezing;
    protected byte[] state;
    long[] tempA;

    static {
        KeccakDigest.KeccakRoundConstants = KeccakDigest.keccakInitializeRoundConstants();
        KeccakDigest.KeccakRhoOffsets = KeccakDigest.keccakInitializeRhoOffsets();
    }

    public KeccakDigest() {
    }

    public KeccakDigest(int v) {
    }

    public KeccakDigest(KeccakDigest keccakDigest0) {
    }

    private void KeccakAbsorb(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void KeccakExtract(byte[] arr_b, byte[] arr_b1, int v) {
    }

    private void KeccakExtract1024bits(byte[] arr_b, byte[] arr_b1) {
    }

    private static boolean LFSR86540(byte[] arr_b) {
    }

    protected void absorb(byte[] arr_b, int v, long v1) {
        if(this.bitsInQueue % 8 == 0) {
            if(!this.squeezing) {
                long v2 = 0L;
                while(v2 < v1) {
                    if(this.bitsInQueue == 0) {
                        int v3 = this.rate;
                        if(v1 < ((long)v3) || v2 > v1 - ((long)v3)) {
                            goto label_16;
                        }
                        long v4 = (v1 - v2) / ((long)v3);
                        for(long v5 = 0L; v5 < v4; ++v5) {
                            System.arraycopy(arr_b, ((int)(((long)v) + v2 / 8L + ((long)this.chunk.length) * v5)), this.chunk, 0, this.chunk.length);
                            this.KeccakAbsorb(this.state, this.chunk, this.chunk.length);
                        }
                        v2 += v4 * ((long)this.rate);
                        continue;
                    }
                label_16:
                    int v6 = (int)(v1 - v2);
                    int v7 = this.bitsInQueue;
                    int v8 = this.rate;
                    if(v6 + v7 > v8) {
                        v6 = v8 - v7;
                    }
                    int v9 = v6 - v6 % 8;
                    System.arraycopy(arr_b, ((int)(v2 / 8L)) + v, this.dataQueue, this.bitsInQueue / 8, v9 / 8);
                    this.bitsInQueue += v9;
                    v2 += (long)v9;
                    if(this.bitsInQueue == this.rate) {
                        this.absorbQueue();
                    }
                    if(v6 % 8 <= 0) {
                        continue;
                    }
                    int v10 = this.bitsInQueue;
                    this.dataQueue[v10 / 8] = (byte)((1 << v6 % 8) - 1 & arr_b[v + ((int)(v2 / 8L))]);
                    this.bitsInQueue = v10 + v6 % 8;
                    v2 += (long)(v6 % 8);
                }
                return;
            }
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        throw new IllegalStateException("attempt to absorb with odd length queue");
    }

    private void absorbQueue() {
    }

    private void chi(long[] arr_v) {
    }

    private void clearDataQueueSection(int v, int v1) {
        for(int v2 = v; v2 != v + v1; ++v2) {
            this.dataQueue[v2] = 0;
        }
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
        this.squeeze(arr_b, v, ((long)this.fixedOutputLength));
        this.reset();
        return this.getDigestSize();
    }

    protected int doFinal(byte[] arr_b, int v, byte b, int v1) {
    }

    private void fromBytesToWords(long[] arr_v, byte[] arr_b) {
    }

    private void fromWordsToBytes(byte[] arr_b, long[] arr_v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.fixedOutputLength / 8;
    }

    private void init(int v) {
    }

    private void initSponge(int v, int v1) {
    }

    private void iota(long[] arr_v, int v) {
    }

    private static int[] keccakInitializeRhoOffsets() {
    }

    private static long[] keccakInitializeRoundConstants() {
    }

    private void keccakPermutation(byte[] arr_b) {
    }

    private void keccakPermutationAfterXor(byte[] arr_b, byte[] arr_b1, int v) {
        for(int v1 = 0; v1 < v; ++v1) {
            arr_b[v1] = (byte)(arr_b[v1] ^ arr_b1[v1]);
        }
        this.keccakPermutation(arr_b);
    }

    private void keccakPermutationOnWords(long[] arr_v) {
    }

    private void padAndSwitchToSqueezingPhase() {
    }

    private void pi(long[] arr_v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    private void rho(long[] arr_v) {
        for(int v = 0; v < 5; ++v) {
            for(int v1 = 0; v1 < 5; ++v1) {
                int v2 = v1 * 5 + v;
                arr_v[v2] = KeccakDigest.KeccakRhoOffsets[v2] == 0 ? arr_v[v2] : arr_v[v2] << KeccakDigest.KeccakRhoOffsets[v2] ^ arr_v[v2] >>> 0x40 - KeccakDigest.KeccakRhoOffsets[v2];
            }
        }
    }

    protected void squeeze(byte[] arr_b, int v, long v1) {
    }

    private void theta(long[] arr_v) {
        for(int v = 0; v < 5; ++v) {
            this.C[v] = 0L;
            for(int v1 = 0; v1 < 5; ++v1) {
                this.C[v] ^= arr_v[v1 * 5 + v];
            }
        }
        for(int v2 = 0; v2 < 5; ++v2) {
            int v3 = (v2 + 1) % 5;
            long v4 = this.C[v3] << 1 ^ this.C[v3] >>> 0x3F ^ this.C[(v2 + 4) % 5];
            for(int v5 = 0; v5 < 5; ++v5) {
                int v6 = v5 * 5 + v2;
                arr_v[v6] ^= v4;
            }
        }
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

