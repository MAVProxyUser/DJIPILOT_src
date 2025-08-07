package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;

public class GOST28147Mac implements Mac {
    private byte[] S;
    private int blockSize;
    private byte[] buf;
    private int bufOff;
    private boolean firstStep;
    private byte[] mac;
    private int macSize;
    private int[] workingKey;

    private byte[] CM5func(byte[] arr_b, int v, byte[] arr_b1) {
    }

    private int bytesToint(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    private int[] generateWorkingKey(byte[] arr_b) {
        if(arr_b.length == 0x20) {
            int[] arr_v = new int[8];
            for(int v = 0; v != 8; ++v) {
                arr_v[v] = this.bytesToint(arr_b, v * 4);
            }
            return arr_v;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    private void gost28147MacFunc(int[] arr_v, byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    private int gost28147_mainStep(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void intTobytes(int v, byte[] arr_b, int v1) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) throws IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
    }
}

