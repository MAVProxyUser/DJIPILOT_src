package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.util.Pack;

public class Salsa20Engine implements SkippingStreamCipher {
    public static final int DEFAULT_ROUNDS;
    private static final int STATE_SIZE;
    private static final int[] TAU_SIGMA;
    private int cW0;
    private int cW1;
    private int cW2;
    protected int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    protected int rounds;
    protected static final byte[] sigma;
    protected static final byte[] tau;
    protected int[] x;

    static {
    }

    public Salsa20Engine() {
    }

    public Salsa20Engine(int v) {
    }

    protected void advanceCounter() {
    }

    protected void advanceCounter(long v) {
    }

    protected void generateKeyStream(byte[] arr_b) {
        Salsa20Engine.salsaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, arr_b, 0);
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    protected long getCounter() {
        return ((long)this.engineState[9]) << 0x20 | ((long)this.engineState[8]) & 0xFFFFFFFFL;
    }

    protected int getNonceSize() {
    }

    @Override  // org.bouncycastle.crypto.SkippingCipher
    public long getPosition() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private boolean limitExceeded() {
    }

    private boolean limitExceeded(int v) {
    }

    protected void packTauOrSigma(int v, int[] arr_v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }

    protected void resetCounter() {
    }

    private void resetLimitCounter() {
    }

    protected void retreatCounter() {
    }

    protected void retreatCounter(long v) {
        if(((int)(v >>> 0x20)) != 0) {
            int[] arr_v = this.engineState;
            if((((long)arr_v[9]) & 0xFFFFFFFFL) >= (((long)(((int)(v >>> 0x20)))) & 0xFFFFFFFFL)) {
                arr_v[9] -= (int)(v >>> 0x20);
                goto label_6;
            }
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
    label_6:
        int[] arr_v1 = this.engineState;
        if((((long)arr_v1[8]) & 0xFFFFFFFFL) >= (0xFFFFFFFFL & ((long)(((int)v))))) {
            arr_v1[8] -= (int)v;
            return;
        }
        if(arr_v1[9] != 0) {
            --arr_v1[9];
            arr_v1[8] -= (int)v;
            return;
        }
        throw new IllegalStateException("attempt to reduce counter past zero.");
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    protected static int rotl(int v, int v1) {
    }

    public static void salsaCore(int v, int[] arr_v, int[] arr_v1) {
    }

    @Override  // org.bouncycastle.crypto.SkippingCipher
    public long seekTo(long v) {
    }

    protected void setKey(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.SkippingCipher
    public long skip(long v) {
    }
}

