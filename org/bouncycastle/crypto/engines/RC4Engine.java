package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;

public class RC4Engine implements StreamCipher {
    private static final int STATE_LENGTH;
    private byte[] engineState;
    private byte[] workingKey;
    private int x;
    private int y;

    public RC4Engine() {
        this.engineState = null;
        this.x = 0;
        this.y = 0;
        this.workingKey = null;
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        this.setKey(this.workingKey);
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    private void setKey(byte[] arr_b) {
        this.workingKey = arr_b;
        this.x = 0;
        this.y = 0;
        if(this.engineState == null) {
            this.engineState = new byte[0x100];
        }
        for(int v1 = 0; v1 < 0x100; ++v1) {
            this.engineState[v1] = (byte)v1;
        }
        int v2 = 0;
        int v3 = 0;
        for(int v = 0; v < 0x100; ++v) {
            byte[] arr_b1 = this.engineState;
            v3 = (arr_b[v2] & 0xFF) + arr_b1[v] + v3 & 0xFF;
            byte b = arr_b1[v];
            arr_b1[v] = arr_b1[v3];
            arr_b1[v3] = b;
            v2 = (v2 + 1) % arr_b.length;
        }
    }
}

