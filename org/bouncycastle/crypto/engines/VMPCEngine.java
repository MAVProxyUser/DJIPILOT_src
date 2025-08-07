package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class VMPCEngine implements StreamCipher {
    protected byte[] P;
    protected byte n;
    protected byte s;
    protected byte[] workingIV;
    protected byte[] workingKey;

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof ParametersWithIV)) {
            if((((ParametersWithIV)cipherParameters0).getParameters() instanceof KeyParameter)) {
                KeyParameter keyParameter0 = (KeyParameter)((ParametersWithIV)cipherParameters0).getParameters();
                this.workingIV = ((ParametersWithIV)cipherParameters0).getIV();
                if(this.workingIV != null && this.workingIV.length >= 1 && this.workingIV.length <= 0x300) {
                    this.workingKey = keyParameter0.getKey();
                    this.initKey(this.workingKey, this.workingIV);
                    return;
                }
                throw new IllegalArgumentException("VMPC requires 1 to 768 bytes of IV");
            }
            throw new IllegalArgumentException("VMPC init parameters must include a key");
        }
        throw new IllegalArgumentException("VMPC init parameters must include an IV");
    }

    protected void initKey(byte[] arr_b, byte[] arr_b1) {
        this.s = 0;
        this.P = new byte[0x100];
        for(int v = 0; v < 0x100; ++v) {
            this.P[v] = (byte)v;
        }
        for(int v1 = 0; v1 < 0x300; ++v1) {
            byte[] arr_b2 = this.P;
            this.s = arr_b2[this.s + arr_b2[v1 & 0xFF] + arr_b[v1 % arr_b.length] & 0xFF];
            byte b = arr_b2[v1 & 0xFF];
            int v2 = this.s;
            arr_b2[v1 & 0xFF] = arr_b2[v2 & 0xFF];
            arr_b2[v2 & 0xFF] = b;
        }
        for(int v3 = 0; v3 < 0x300; ++v3) {
            byte[] arr_b3 = this.P;
            this.s = arr_b3[this.s + arr_b3[v3 & 0xFF] + arr_b1[v3 % arr_b1.length] & 0xFF];
            byte b1 = arr_b3[v3 & 0xFF];
            int v4 = this.s;
            arr_b3[v3 & 0xFF] = arr_b3[v4 & 0xFF];
            arr_b3[v4 & 0xFF] = b1;
        }
        this.n = 0;
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
        if(v + v1 <= arr_b.length) {
            if(v2 + v1 <= arr_b1.length) {
                for(int v3 = 0; v3 < v1; ++v3) {
                    byte[] arr_b2 = this.P;
                    int v4 = this.n;
                    this.s = arr_b2[this.s + arr_b2[v4 & 0xFF] & 0xFF];
                    int v5 = this.s;
                    int v6 = arr_b2[arr_b2[arr_b2[v5 & 0xFF] & 0xFF] + 1 & 0xFF];
                    byte b = arr_b2[v4 & 0xFF];
                    arr_b2[v4 & 0xFF] = arr_b2[v5 & 0xFF];
                    arr_b2[v5 & 0xFF] = b;
                    this.n = (byte)(v4 + 1 & 0xFF);
                    arr_b1[v3 + v2] = (byte)(arr_b[v3 + v] ^ v6);
                }
                return v1;
            }
            throw new OutputLengthException("output buffer too short");
        }
        throw new DataLengthException("input buffer too short");
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }
}

