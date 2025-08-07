package org.bouncycastle.crypto.modes.gcm;

public class BasicGCMMultiplier implements GCMMultiplier {
    private int[] H;

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMMultiplier
    public void init(byte[] arr_b) {
        this.H = GCMUtil.asInts(arr_b);
    }

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMMultiplier
    public void multiplyH(byte[] arr_b) {
    }
}

