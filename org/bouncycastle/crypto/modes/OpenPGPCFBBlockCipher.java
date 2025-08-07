package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;

public class OpenPGPCFBBlockCipher implements BlockCipher {
    private byte[] FR;
    private byte[] FRE;
    private byte[] IV;
    private int blockSize;
    private BlockCipher cipher;
    private int count;
    private boolean forEncryption;

    public OpenPGPCFBBlockCipher(BlockCipher blockCipher0) {
    }

    private int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
        int v11;
        int v9;
        int v7;
        int v2 = this.blockSize;
        if(v + v2 <= arr_b.length) {
            if(v1 + v2 <= arr_b1.length) {
                int v3 = this.count;
                int v4 = 2;
                if(v3 <= v2) {
                    goto label_21;
                }
                byte b = arr_b[v];
                this.FR[v2 - 2] = b;
                arr_b1[v1] = this.encryptByte(b, v2 - 2);
                byte b1 = arr_b[v + 1];
                int v6 = this.blockSize;
                this.FR[v6 - 1] = b1;
                arr_b1[v1 + 1] = this.encryptByte(b1, v6 - 1);
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                while(v4 < this.blockSize) {
                    byte b2 = arr_b[v + v4];
                    this.FR[v4 - 2] = b2;
                    arr_b1[v1 + v4] = this.encryptByte(b2, v4 - 2);
                    ++v4;
                    continue;
                label_21:
                    if(v3 == 0) {
                        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                        for(int v5 = 0; true; ++v5) {
                            v7 = this.blockSize;
                            if(v5 >= v7) {
                                break;
                            }
                            int v8 = v + v5;
                            this.FR[v5] = arr_b[v8];
                            arr_b1[v5] = this.encryptByte(arr_b[v8], v5);
                        }
                        v9 = this.count + v7;
                    }
                    else {
                        if(v3 != v2) {
                            break;
                        }
                        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                        byte b3 = arr_b[v];
                        byte b4 = arr_b[v + 1];
                        arr_b1[v1] = this.encryptByte(b3, 0);
                        arr_b1[v1 + 1] = this.encryptByte(b4, 1);
                        System.arraycopy(this.FR, 2, this.FR, 0, this.blockSize - 2);
                        byte[] arr_b2 = this.FR;
                        int v10 = this.blockSize;
                        arr_b2[v10 - 2] = b3;
                        arr_b2[v10 - 1] = b4;
                        this.cipher.processBlock(arr_b2, 0, this.FRE, 0);
                        while(true) {
                            v11 = this.blockSize;
                            if(v4 >= v11) {
                                break;
                            }
                            byte b5 = arr_b[v + v4];
                            this.FR[v4 - 2] = b5;
                            arr_b1[v1 + v4] = this.encryptByte(b5, v4 - 2);
                            ++v4;
                        }
                        v9 = this.count + v11;
                    }
                    this.count = v9;
                    return this.blockSize;
                }
                return this.blockSize;
            }
            throw new DataLengthException("output buffer too short");
        }
        throw new DataLengthException("input buffer too short");
    }

    private int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    private byte encryptByte(byte b, int v) {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) throws DataLengthException, IllegalStateException {
    }

    @Override  // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}

