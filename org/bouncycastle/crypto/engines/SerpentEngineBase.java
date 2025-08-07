package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public abstract class SerpentEngineBase implements BlockCipher {
    protected static final int BLOCK_SIZE;
    static final int PHI;
    static final int ROUNDS;
    protected int X0;
    protected int X1;
    protected int X2;
    protected int X3;
    protected boolean encrypting;
    protected int[] wKey;

    protected final void LT() {
    }

    protected abstract void decryptBlock(byte[] arg1, int arg2, byte[] arg3, int arg4);

    protected abstract void encryptBlock(byte[] arg1, int arg2, byte[] arg3, int arg4);

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    protected final void ib0(int v, int v1, int v2, int v3) {
        int v4 = ~v;
        int v5 = v1 ^ v;
        int v6 = (v4 | v5) ^ v3;
        int v7 = v2 ^ v6;
        this.X2 = v5 ^ v7;
        int v8 = v5 & v3 ^ v4;
        this.X1 = this.X2 & v8 ^ v6;
        this.X3 = v & v6 ^ (this.X1 | v7);
        this.X0 = this.X3 ^ (v8 ^ v7);
    }

    protected final void ib1(int v, int v1, int v2, int v3) {
    }

    protected final void ib2(int v, int v1, int v2, int v3) {
    }

    protected final void ib3(int v, int v1, int v2, int v3) {
    }

    protected final void ib4(int v, int v1, int v2, int v3) {
    }

    protected final void ib5(int v, int v1, int v2, int v3) {
    }

    protected final void ib6(int v, int v1, int v2, int v3) {
    }

    protected final void ib7(int v, int v1, int v2, int v3) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    protected final void inverseLT() {
    }

    protected abstract int[] makeWorkingKey(byte[] arg1);

    @Override  // org.bouncycastle.crypto.BlockCipher
    public final int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        if(this.wKey != null) {
            if(v + 16 <= arr_b.length) {
                if(v1 + 16 <= arr_b1.length) {
                    if(this.encrypting) {
                        this.encryptBlock(arr_b, v, arr_b1, v1);
                        return 16;
                    }
                    this.decryptBlock(arr_b, v, arr_b1, v1);
                    return 16;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException(this.getAlgorithmName() + " not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    protected static int rotateLeft(int v, int v1) {
        return v >>> -v1 | v << v1;
    }

    protected static int rotateRight(int v, int v1) {
    }

    protected final void sb0(int v, int v1, int v2, int v3) {
    }

    protected final void sb1(int v, int v1, int v2, int v3) {
    }

    protected final void sb2(int v, int v1, int v2, int v3) {
    }

    protected final void sb3(int v, int v1, int v2, int v3) {
    }

    protected final void sb4(int v, int v1, int v2, int v3) {
    }

    protected final void sb5(int v, int v1, int v2, int v3) {
    }

    protected final void sb6(int v, int v1, int v2, int v3) {
    }

    protected final void sb7(int v, int v1, int v2, int v3) {
        int v4 = v1 ^ v2;
        int v5 = v2 & v4 ^ v3;
        int v6 = v ^ v5;
        this.X1 = v1 ^ (v3 | v4) & v6;
        this.X3 = v & v6 ^ v4;
        int v7 = v6 ^ (this.X1 | v5);
        this.X2 = v5 ^ this.X3 & v7;
        this.X0 = ~v7 ^ this.X3 & this.X2;
    }
}

