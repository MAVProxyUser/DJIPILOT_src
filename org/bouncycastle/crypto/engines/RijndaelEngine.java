package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

public class RijndaelEngine implements BlockCipher {
    private long A0;
    private long A1;
    private long A2;
    private long A3;
    private int BC;
    private long BC_MASK;
    private static final int MAXKC;
    private static final int MAXROUNDS;
    private int ROUNDS;
    private static final byte[] S;
    private static final byte[] Si;
    private static final byte[] aLogtable;
    private int blockBits;
    private boolean forEncryption;
    private static final byte[] logtable;
    private static final int[] rcon;
    static byte[][] shifts0;
    private byte[] shifts0SC;
    static byte[][] shifts1;
    private byte[] shifts1SC;
    private long[][] workingKey;

    static {
    }

    public RijndaelEngine() {
        this(0x80);
    }

    public RijndaelEngine(int v) {
    }

    private void InvMixColumn() {
    }

    private void KeyAddition(long[] arr_v) {
    }

    private void MixColumn() {
        long v = 0L;
        long v2 = 0L;
        long v3 = 0L;
        long v4 = 0L;
        for(int v1 = 0; v1 < this.BC; v1 += 8) {
            int v5 = (int)(this.A0 >> v1 & 0xFFL);
            int v6 = (int)(this.A1 >> v1 & 0xFFL);
            int v7 = (int)(this.A2 >> v1 & 0xFFL);
            int v8 = (int)(this.A3 >> v1 & 0xFFL);
            v |= ((long)((this.mul0x2(v5) ^ this.mul0x3(v6) ^ v7 ^ v8) & 0xFF)) << v1;
            v2 |= ((long)((this.mul0x2(v6) ^ this.mul0x3(v7) ^ v8 ^ v5) & 0xFF)) << v1;
            v3 |= ((long)((this.mul0x2(v7) ^ this.mul0x3(v8) ^ v5 ^ v6) & 0xFF)) << v1;
            v4 |= ((long)((this.mul0x2(v8) ^ this.mul0x3(v5) ^ v6 ^ v7) & 0xFF)) << v1;
        }
        this.A0 = v;
        this.A1 = v2;
        this.A2 = v3;
        this.A3 = v4;
    }

    private void ShiftRow(byte[] arr_b) {
    }

    private void Substitution(byte[] arr_b) {
        this.A0 = this.applyS(this.A0, arr_b);
        this.A1 = this.applyS(this.A1, arr_b);
        this.A2 = this.applyS(this.A2, arr_b);
        this.A3 = this.applyS(this.A3, arr_b);
    }

    private long applyS(long v, byte[] arr_b) {
        long v1 = 0L;
        for(int v2 = 0; v2 < this.BC; v2 += 8) {
            v1 |= ((long)(arr_b[((int)(v >> v2 & 0xFFL))] & 0xFF)) << v2;
        }
        return v1;
    }

    private void decryptBlock(long[][] arr2_v) {
    }

    private void encryptBlock(long[][] arr2_v) {
    }

    private long[][] generateWorkingKey(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Rijndael";
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof KeyParameter)) {
            this.workingKey = this.generateWorkingKey(((KeyParameter)cipherParameters0).getKey());
            this.forEncryption = z;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to Rijndael init - " + cipherParameters0.getClass().getName());
    }

    private byte mul0x2(int v) {
    }

    private byte mul0x3(int v) {
    }

    private byte mul0x9(int v) {
    }

    private byte mul0xb(int v) {
    }

    private byte mul0xd(int v) {
    }

    private byte mul0xe(int v) {
        return v < 0 ? 0 : RijndaelEngine.aLogtable[v + 0xDF];
    }

    private void packBlock(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        if(this.workingKey != null) {
            int v2 = this.BC;
            if(v2 / 2 + v <= arr_b.length) {
                if(v2 / 2 + v1 <= arr_b1.length) {
                    boolean z = this.forEncryption;
                    this.unpackBlock(arr_b, v);
                    long[][] arr2_v = this.workingKey;
                    if(z) {
                        this.encryptBlock(arr2_v);
                    }
                    else {
                        this.decryptBlock(arr2_v);
                    }
                    this.packBlock(arr_b1, v1);
                    return this.BC / 2;
                }
                throw new OutputLengthException("output buffer too short");
            }
            throw new DataLengthException("input buffer too short");
        }
        throw new IllegalStateException("Rijndael engine not initialised");
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }

    private long shift(long v, int v1) {
    }

    private void unpackBlock(byte[] arr_b, int v) {
    }
}

