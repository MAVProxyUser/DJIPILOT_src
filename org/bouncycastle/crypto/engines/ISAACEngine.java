package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.StreamCipher;

public class ISAACEngine implements StreamCipher {
    private int a;
    private int b;
    private int c;
    private int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    private int[] results;
    private final int sizeL;
    private final int stateArraySize;
    private byte[] workingKey;

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void isaac() {
        int v = this.c + 1;
        this.c = v;
        this.b += v;
        for(int v1 = 0; v1 < 0x100; ++v1) {
            int v2 = this.engineState[v1];
            switch(v1 & 3) {
                case 0: {
                    this.a ^= this.a << 13;
                    break;
                }
                case 1: {
                    this.a ^= this.a >>> 6;
                    break;
                }
                default: {
                    switch(v1 & 3) {
                        case 2: {
                            this.a ^= this.a << 2;
                            break;
                        }
                        case 3: {
                            this.a ^= this.a >>> 16;
                        }
                    }
                }
            }
            int[] arr_v = this.engineState;
            this.a += arr_v[v1 + 0x80 & 0xFF];
            int v3 = arr_v[v2 >>> 2 & 0xFF] + this.a + this.b;
            arr_v[v1] = v3;
            int[] arr_v1 = this.results;
            int v4 = arr_v[v3 >>> 10 & 0xFF] + v2;
            this.b = v4;
            arr_v1[v1] = v4;
        }
    }

    private void mix(int[] arr_v) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    private void setKey(byte[] arr_b) {
    }
}

