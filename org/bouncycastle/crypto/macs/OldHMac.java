package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;

public class OldHMac implements Mac {
    private static final int BLOCK_LENGTH;
    private static final byte IPAD;
    private static final byte OPAD;
    private Digest digest;
    private int digestSize;
    private byte[] inputPad;
    private byte[] outputPad;

    public OldHMac(Digest digest0) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    public Digest getUnderlyingDigest() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) {
        this.digest.reset();
        byte[] arr_b = ((KeyParameter)cipherParameters0).getKey();
        if(arr_b.length > 0x40) {
            this.digest.update(arr_b, 0, arr_b.length);
            this.digest.doFinal(this.inputPad, 0);
            for(int v = this.digestSize; true; ++v) {
                byte[] arr_b1 = this.inputPad;
                if(v >= arr_b1.length) {
                    break;
                }
                arr_b1[v] = 0;
            }
        }
        else {
            System.arraycopy(arr_b, 0, this.inputPad, 0, arr_b.length);
            for(int v1 = arr_b.length; true; ++v1) {
                byte[] arr_b2 = this.inputPad;
                if(v1 >= arr_b2.length) {
                    break;
                }
                arr_b2[v1] = 0;
            }
        }
        byte[] arr_b3 = this.inputPad;
        this.outputPad = new byte[arr_b3.length];
        System.arraycopy(arr_b3, 0, this.outputPad, 0, arr_b3.length);
        for(int v2 = 0; true; ++v2) {
            byte[] arr_b4 = this.inputPad;
            if(v2 >= arr_b4.length) {
                break;
            }
            arr_b4[v2] = (byte)(arr_b4[v2] ^ 54);
        }
        for(int v3 = 0; true; ++v3) {
            byte[] arr_b5 = this.outputPad;
            if(v3 >= arr_b5.length) {
                break;
            }
            arr_b5[v3] = (byte)(arr_b5[v3] ^ 92);
        }
        this.digest.update(this.inputPad, 0, this.inputPad.length);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
        this.digest.update(b);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }
}

