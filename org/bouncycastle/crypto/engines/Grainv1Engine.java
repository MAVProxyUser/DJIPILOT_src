package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class Grainv1Engine implements StreamCipher {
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
        return "Grain v1";
    }

    private byte getKeyStream() {
    }

    private int getOutput() {
        int[] arr_v = this.nfsr;
        int v = arr_v[0] >>> 1 | arr_v[1] << 15;
        int v1 = arr_v[0] >>> 2 | arr_v[1] << 14;
        int v2 = arr_v[0] >>> 4 | arr_v[1] << 12;
        int v3 = arr_v[0] >>> 10 | arr_v[1] << 6;
        int v4 = arr_v[1] >>> 15 | arr_v[2] << 1;
        int v5 = arr_v[2] >>> 11 | arr_v[3] << 5;
        int v6 = arr_v[3] >>> 8 | arr_v[4] << 8;
        int v7 = arr_v[4] << 1 | arr_v[3] >>> 15;
        int[] arr_v1 = this.lfsr;
        int v8 = arr_v1[0] >>> 3 | arr_v1[1] << 13;
        int v9 = arr_v1[1] >>> 9 | arr_v1[2] << 7;
        int v10 = arr_v1[3] << 2 | arr_v1[2] >>> 14;
        int v11 = v9 ^ v7 ^ v8 & arr_v1[4];
        int v12 = v10 & arr_v1[4];
        int v13 = v8 & v10;
        return (v7 & v12 ^ (v13 & v7 ^ (arr_v1[4] & v13 ^ (v11 ^ v12 ^ arr_v1[4] & v7 ^ v8 & v9 & v10)) ^ v9 & v10 & v7) ^ v ^ v1 ^ v2 ^ v3 ^ v4 ^ v5 ^ v6) & 0xFFFF;
    }

    private int getOutputLFSR() {
    }

    private int getOutputNFSR() {
        int[] arr_v = this.nfsr;
        int v = arr_v[0];
        int v1 = arr_v[0] >>> 9 | arr_v[1] << 7;
        int v2 = arr_v[0] >>> 14 | arr_v[1] << 2;
        int v3 = arr_v[0] >>> 15 | arr_v[1] << 1;
        int v4 = arr_v[1] >>> 5 | arr_v[2] << 11;
        int v5 = arr_v[1] >>> 12 | arr_v[2] << 4;
        int v6 = arr_v[2] >>> 1 | arr_v[3] << 15;
        int v7 = arr_v[2] >>> 5 | arr_v[3] << 11;
        int v8 = arr_v[2] >>> 13 | arr_v[3] << 3;
        int v9 = arr_v[3] >>> 4 | arr_v[4] << 12;
        int v10 = arr_v[3] >>> 12 | arr_v[4] << 4;
        int v11 = arr_v[3] >>> 14 | arr_v[4] << 2;
        int v12 = arr_v[4] << 1 | arr_v[3] >>> 15;
        int v13 = v12 & v10;
        int v14 = v10 & v9;
        int v15 = v6 & v5 & v4;
        return (v12 & v8 & v5 & v1 ^ (v ^ (v11 ^ v10 ^ v9 ^ v8 ^ v7 ^ v6 ^ v5 ^ v4 ^ v2 ^ v1) ^ v13 ^ v7 & v6 ^ v3 & v1 ^ v14 & v8 ^ v15) ^ v14 & v7 & v6 ^ v13 & v4 & v3 ^ v13 & v9 & v8 & v7 ^ v3 & v15 & v1 ^ v9 & v8 & v7 & v6 & v5 & v4) & 0xFFFF;
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
        if((cipherParameters0 instanceof ParametersWithIV)) {
            byte[] arr_b = ((ParametersWithIV)cipherParameters0).getIV();
            if(arr_b != null && arr_b.length == 8) {
                if((((ParametersWithIV)cipherParameters0).getParameters() instanceof KeyParameter)) {
                    KeyParameter keyParameter0 = (KeyParameter)((ParametersWithIV)cipherParameters0).getParameters();
                    this.workingIV = new byte[keyParameter0.getKey().length];
                    this.workingKey = new byte[keyParameter0.getKey().length];
                    this.lfsr = new int[5];
                    this.nfsr = new int[5];
                    this.out = new byte[2];
                    System.arraycopy(arr_b, 0, this.workingIV, 0, arr_b.length);
                    System.arraycopy(keyParameter0.getKey(), 0, this.workingKey, 0, keyParameter0.getKey().length);
                    this.reset();
                    return;
                }
                throw new IllegalArgumentException("Grain v1 Init parameters must include a key");
            }
            throw new IllegalArgumentException("Grain v1 requires exactly 8 bytes of IV");
        }
        throw new IllegalArgumentException("Grain v1 Init parameters must include an IV");
    }

    private void initGrain() {
        for(int v = 0; v < 10; ++v) {
            this.output = this.getOutput();
            int v1 = this.getOutputNFSR();
            this.nfsr = this.shift(this.nfsr, v1 ^ this.lfsr[0] ^ this.output);
            int v2 = this.getOutputLFSR() ^ this.output;
            this.lfsr = this.shift(this.lfsr, v2);
        }
        this.initialised = true;
    }

    private void oneRound() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        this.index = 2;
        this.setKey(this.workingKey, this.workingIV);
        this.initGrain();
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    private void setKey(byte[] arr_b, byte[] arr_b1) {
        arr_b1[8] = -1;
        arr_b1[9] = -1;
        this.workingKey = arr_b;
        this.workingIV = arr_b1;
        int v1 = 0;
        for(int v = 0; true; ++v) {
            int[] arr_v = this.nfsr;
            if(v >= arr_v.length) {
                return;
            }
            arr_v[v] = (this.workingKey[v1] & 0xFF | this.workingKey[v1 + 1] << 8) & 0xFFFF;
            this.lfsr[v] = (this.workingIV[v1] & 0xFF | this.workingIV[v1 + 1] << 8) & 0xFFFF;
            v1 += 2;
        }
    }

    private int[] shift(int[] arr_v, int v) {
    }
}

