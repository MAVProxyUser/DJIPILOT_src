package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Memoable;

public class GOST3411Digest implements ExtendedDigest, Memoable {
    private byte[][] C;
    private static final byte[] C2;
    private static final int DIGEST_LENGTH;
    private byte[] H;
    private byte[] K;
    private byte[] L;
    private byte[] M;
    byte[] S;
    private byte[] Sum;
    byte[] U;
    byte[] V;
    byte[] W;
    byte[] a;
    private long byteCount;
    private BlockCipher cipher;
    private byte[] sBox;
    short[] wS;
    short[] w_S;
    private byte[] xBuf;
    private int xBufOff;

    static {
    }

    public GOST3411Digest() {
    }

    public GOST3411Digest(GOST3411Digest gOST3411Digest0) {
    }

    public GOST3411Digest(byte[] arr_b) {
    }

    private byte[] A(byte[] arr_b) {
    }

    private void E(byte[] arr_b, byte[] arr_b1, int v, byte[] arr_b2, int v1) {
        this.cipher.init(true, new KeyParameter(arr_b));
        this.cipher.processBlock(arr_b2, v1, arr_b1, v);
    }

    private byte[] P(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.util.Memoable
    public Memoable copy() {
    }

    private void cpyBytesToShort(byte[] arr_b, short[] arr_v) {
    }

    private void cpyShortToBytes(short[] arr_v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    private void finish() {
    }

    private void fw(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 0x20;
    }

    protected void processBlock(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        for(int v = 0; true; ++v) {
            byte[] arr_b = this.H;
            if(v >= arr_b.length) {
                break;
            }
            arr_b[v] = 0;
        }
        for(int v1 = 0; true; ++v1) {
            byte[] arr_b1 = this.L;
            if(v1 >= arr_b1.length) {
                break;
            }
            arr_b1[v1] = 0;
        }
        for(int v2 = 0; true; ++v2) {
            byte[] arr_b2 = this.M;
            if(v2 >= arr_b2.length) {
                break;
            }
            arr_b2[v2] = 0;
        }
        for(int v3 = 0; true; ++v3) {
            byte[][] arr2_b = this.C;
            if(v3 >= arr2_b[1].length) {
                break;
            }
            arr2_b[1][v3] = 0;
        }
        for(int v4 = 0; true; ++v4) {
            byte[][] arr2_b1 = this.C;
            if(v4 >= arr2_b1[3].length) {
                break;
            }
            arr2_b1[3][v4] = 0;
        }
        for(int v5 = 0; true; ++v5) {
            byte[] arr_b3 = this.Sum;
            if(v5 >= arr_b3.length) {
                break;
            }
            arr_b3[v5] = 0;
        }
        for(int v6 = 0; true; ++v6) {
            byte[] arr_b4 = this.xBuf;
            if(v6 >= arr_b4.length) {
                break;
            }
            arr_b4[v6] = 0;
        }
        System.arraycopy(GOST3411Digest.C2, 0, this.C[2], 0, GOST3411Digest.C2.length);
    }

    @Override  // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable0) {
    }

    private void sumByteArray(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

