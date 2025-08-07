package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;

public class VMPCMac implements Mac {
    private byte[] P;
    private byte[] T;
    private byte g;
    private byte n;
    private byte s;
    private byte[] workingIV;
    private byte[] workingKey;
    private byte x1;
    private byte x2;
    private byte x3;
    private byte x4;

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private void initKey(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
        this.initKey(this.workingKey, this.workingIV);
        this.n = 0;
        this.x4 = 0;
        this.x3 = 0;
        this.x2 = 0;
        this.x1 = 0;
        this.g = 0;
        this.T = new byte[0x20];
        for(int v = 0; v < 0x20; ++v) {
            this.T[v] = 0;
        }
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) throws IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) throws DataLengthException, IllegalStateException {
    }
}

