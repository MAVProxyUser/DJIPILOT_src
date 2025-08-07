package org.bouncycastle.pqc.crypto.gmss;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;

public class GMSSRootSig {
    private long big8;
    private int checksum;
    private int counter;
    private GMSSRandom gmssRandom;
    private byte[] hash;
    private int height;
    private int ii;
    private int k;
    private int keysize;
    private int mdsize;
    private Digest messDigestOTS;
    private int messagesize;
    private byte[] privateKeyOTS;
    private int r;
    private byte[] seed;
    private byte[] sign;
    private int steps;
    private int test;
    private long test8;
    private int w;

    public GMSSRootSig(Digest digest0, int v, int v1) {
        this.messDigestOTS = digest0;
        this.gmssRandom = new GMSSRandom(this.messDigestOTS);
        this.mdsize = this.messDigestOTS.getDigestSize();
        this.w = v;
        this.height = v1;
        this.k = (1 << v) - 1;
        this.messagesize = (int)Math.ceil(((double)(this.mdsize << 3)) / ((double)v));
    }

    public GMSSRootSig(Digest digest0, byte[][] arr2_b, int[] arr_v) {
    }

    public int getLog(int v) {
        int v1 = 1;
        int v2 = 2;
        while(v2 < v) {
            v2 <<= 1;
            ++v1;
        }
        return v1;
    }

    public byte[] getSig() {
    }

    public byte[][] getStatByte() {
        byte[][] arr2_b = new byte[5][this.mdsize];
        arr2_b[0] = this.privateKeyOTS;
        arr2_b[1] = this.seed;
        arr2_b[2] = this.hash;
        arr2_b[3] = this.sign;
        arr2_b[4] = this.getStatLong();
        return arr2_b;
    }

    public int[] getStatInt() {
        return new int[]{this.counter, this.test, this.ii, this.r, this.steps, this.keysize, this.height, this.w, this.checksum};
    }

    public byte[] getStatLong() {
    }

    public void initSign(byte[] arr_b, byte[] arr_b1) {
        this.hash = new byte[this.mdsize];
        this.messDigestOTS.update(arr_b1, 0, arr_b1.length);
        this.hash = new byte[this.messDigestOTS.getDigestSize()];
        this.messDigestOTS.doFinal(this.hash, 0);
        int v = this.mdsize;
        byte[] arr_b2 = new byte[v];
        System.arraycopy(this.hash, 0, arr_b2, 0, v);
        int v1 = this.getLog((this.messagesize << this.w) + 1);
        int v2 = this.w;
        if(8 % v2 == 0) {
            int v3 = 0;
            int v4;
            for(v4 = 0; v3 < this.mdsize; v4 = v5) {
                int v5 = v4;
                for(int v6 = 0; v6 < 8 / v2; ++v6) {
                    v5 += arr_b2[v3] & this.k;
                    arr_b2[v3] = (byte)(arr_b2[v3] >>> this.w);
                }
                ++v3;
            }
            this.checksum = (this.messagesize << this.w) - v4;
            int v7 = this.checksum;
            for(int v8 = 0; v8 < v1; v8 += this.w) {
                v4 += this.k & v7;
                v7 >>>= this.w;
            }
        }
        else if(v2 < 8) {
            int v9 = this.mdsize / v2;
            int v10 = 0;
            int v11 = 0;
            int v12 = 0;
            while(v10 < v9) {
                int v13 = v11;
                long v15 = 0L;
                for(int v14 = 0; v14 < this.w; ++v14) {
                    v15 ^= (long)((arr_b2[v13] & 0xFF) << (v14 << 3));
                    ++v13;
                }
                for(int v16 = 0; v16 < 8; ++v16) {
                    v12 += (int)(((long)this.k) & v15);
                    v15 >>>= this.w;
                }
                ++v10;
                v11 = v13;
            }
            int v17 = this.mdsize % this.w;
            long v19 = 0L;
            for(int v18 = 0; v18 < v17; ++v18) {
                v19 ^= (long)((arr_b2[v11] & 0xFF) << (v18 << 3));
                ++v11;
            }
            for(int v20 = 0; v20 < v17 << 3; v20 += this.w) {
                v12 += (int)(((long)this.k) & v19);
                v19 >>>= this.w;
            }
            this.checksum = (this.messagesize << this.w) - v12;
            int v21 = this.checksum;
            for(int v22 = 0; v22 < v1; v22 += this.w) {
                v12 += this.k & v21;
                v21 >>>= this.w;
            }
            v4 = v12;
        }
        else if(v2 < 57) {
            int v23 = 0;
            for(v4 = 0; true; v4 = (int)(((long)v4) + (v28 >>> v27 & ((long)this.k)))) {
                int v24 = this.mdsize;
                int v25 = this.w;
                if(v23 > (v24 << 3) - v25) {
                    break;
                }
                int v26 = v23 >>> 3;
                int v27 = v23 % 8;
                v23 += v25;
                long v28 = 0L;
                int v29 = 0;
                while(v26 < v23 + 7 >>> 3) {
                    v28 ^= (long)((arr_b2[v26] & 0xFF) << (v29 << 3));
                    ++v29;
                    ++v26;
                }
            }
            int v30 = v23 >>> 3;
            if(v30 < v24) {
                int v31 = 0;
                long v32 = 0L;
                while(v30 < this.mdsize) {
                    v32 ^= (long)((arr_b2[v30] & 0xFF) << (v31 << 3));
                    ++v31;
                    ++v30;
                }
                v4 = (int)(((long)v4) + (v32 >>> v23 % 8 & ((long)this.k)));
            }
            this.checksum = (this.messagesize << this.w) - v4;
            int v33 = this.checksum;
            for(int v34 = 0; v34 < v1; v34 += this.w) {
                v4 += this.k & v33;
                v33 >>>= this.w;
            }
        }
        else {
            v4 = 0;
        }
        this.keysize = this.messagesize + ((int)Math.ceil(((double)v1) / ((double)this.w)));
        this.steps = (int)Math.ceil(((double)(this.keysize + v4)) / ((double)(1 << this.height)));
        int v35 = this.mdsize;
        this.sign = new byte[this.keysize * v35];
        this.counter = 0;
        this.test = 0;
        this.ii = 0;
        this.test8 = 0L;
        this.r = 0;
        this.privateKeyOTS = new byte[v35];
        this.seed = new byte[v35];
        System.arraycopy(arr_b, 0, this.seed, 0, v35);
    }

    private void oneStep() {
    }

    @Override
    public String toString() {
    }

    public boolean updateSign() {
        for(int v = 0; v < this.steps; ++v) {
            if(this.counter < this.keysize) {
                this.oneStep();
            }
            if(this.counter == this.keysize) {
                return true;
            }
        }
        return false;
    }
}

