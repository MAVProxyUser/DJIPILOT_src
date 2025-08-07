package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamCipher;

public class Grain128Engine implements StreamCipher {
    private static final int STATE_SIZE;
    private int index;
    private boolean initialised;
    private int[] lfsr;
    private int[] nfsr;
    private byte[] out;
    private int output;
    private byte[] workingIV;
    private byte[] workingKey;

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    private byte getKeyStream() {
    }

    private int getOutput() {
        int[] arr_v = this.nfsr;
        int v = arr_v[0] >>> 2 | arr_v[1] << 30;
        int v1 = arr_v[0] >>> 12 | arr_v[1] << 20;
        int v2 = arr_v[0] >>> 15 | arr_v[1] << 17;
        int v3 = arr_v[1] >>> 4 | arr_v[2] << 28;
        int v4 = arr_v[1] >>> 13 | arr_v[2] << 19;
        int v5 = arr_v[2];
        int v6 = arr_v[2] >>> 9 | arr_v[3] << 23;
        int v7 = arr_v[2] >>> 25 | arr_v[3] << 7;
        int v8 = arr_v[3] << 1 | arr_v[2] >>> 0x1F;
        return v8 & v1 & (this.lfsr[2] >>> 0x1F | this.lfsr[3] << 1) ^ ((this.lfsr[0] >>> 13 | this.lfsr[1] << 19) & (this.lfsr[0] >>> 20 | this.lfsr[1] << 12) ^ v1 & (this.lfsr[0] >>> 8 | this.lfsr[1] << 24) ^ v8 & (this.lfsr[1] >>> 10 | this.lfsr[2] << 22) ^ (this.lfsr[1] >>> 28 | this.lfsr[2] << 4) & (this.lfsr[2] >>> 15 | this.lfsr[3] << 17)) ^ (this.lfsr[2] >>> 29 | this.lfsr[3] << 3) ^ v ^ v2 ^ v3 ^ v4 ^ v5 ^ v6 ^ v7;
    }

    private int getOutputLFSR() {
    }

    private int getOutputNFSR() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void initGrain() {
    }

    private void oneRound() {
        this.output = this.getOutput();
        byte[] arr_b = this.out;
        int v = this.output;
        arr_b[0] = (byte)v;
        arr_b[1] = (byte)(v >> 8);
        arr_b[2] = (byte)(v >> 16);
        arr_b[3] = (byte)(v >> 24);
        int v1 = this.getOutputNFSR();
        this.nfsr = this.shift(this.nfsr, v1 ^ this.lfsr[0]);
        int v2 = this.getOutputLFSR();
        this.lfsr = this.shift(this.lfsr, v2);
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        if(this.initialised) {
            return (byte)(b ^ this.getKeyStream());
        }
        throw new IllegalStateException("Grain-128 not initialised");
    }

    private void setKey(byte[] arr_b, byte[] arr_b1) {
    }

    private int[] shift(int[] arr_v, int v) {
    }
}

