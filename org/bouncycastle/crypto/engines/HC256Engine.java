package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamCipher;

public class HC256Engine implements StreamCipher {
    private byte[] buf;
    private int cnt;
    private int idx;
    private boolean initialised;
    private byte[] iv;
    private byte[] key;
    private int[] p;
    private int[] q;

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    private byte getByte() {
        if(this.idx == 0) {
            int v = this.step();
            byte[] arr_b = this.buf;
            arr_b[0] = (byte)(v & 0xFF);
            arr_b[1] = (byte)(v >> 8 & 0xFF);
            int v1 = v >> 8 >> 8;
            arr_b[2] = (byte)(v1 & 0xFF);
            arr_b[3] = (byte)(v1 >> 8 & 0xFF);
        }
        int v2 = this.idx;
        this.idx = 3 & v2 + 1;
        return this.buf[v2];
    }

    private void init() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    private static int rotateRight(int v, int v1) {
    }

    private int step() {
    }
}

