package org.bouncycastle.crypto.modes.gcm;

import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public class Tables64kGCMMultiplier implements GCMMultiplier {
    private byte[] H;
    private int[][][] M;

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMMultiplier
    public void init(byte[] arr_b) {
        if(this.M == null) {
            this.M = new int[16][0x100][4];
        }
        else if(Arrays.areEqual(this.H, arr_b)) {
            return;
        }
        this.H = Arrays.clone(arr_b);
        int v = 0;
        GCMUtil.asInts(arr_b, this.M[0][0x80]);
        for(int v1 = 0x40; v1 >= 1; v1 >>= 1) {
            GCMUtil.multiplyP(this.M[0][v1 + v1], this.M[0][v1]);
        }
    label_13:
        for(int v2 = 2; v2 < 0x100; v2 += v2) {
            for(int v3 = 1; v3 < v2; ++v3) {
                GCMUtil.xor(this.M[v][v2], this.M[v][v3], this.M[v][v2 + v3]);
            }
        }
        ++v;
        if(v != 16) {
            int v4 = 0x80;
            while(true) {
                if(v4 <= 0) {
                    goto label_13;
                }
                GCMUtil.multiplyP8(this.M[v - 1][v4], this.M[v][v4]);
                v4 >>= 1;
            }
        }
    }

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMMultiplier
    public void multiplyH(byte[] arr_b) {
        int[] arr_v = new int[4];
        for(int v = 15; v >= 0; --v) {
            int[] arr_v1 = this.M[v][arr_b[v] & 0xFF];
            arr_v[0] ^= arr_v1[0];
            arr_v[1] ^= arr_v1[1];
            arr_v[2] ^= arr_v1[2];
            arr_v[3] ^= arr_v1[3];
        }
        Pack.intToBigEndian(arr_v, arr_b, 0);
    }
}

