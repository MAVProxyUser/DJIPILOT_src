package org.bouncycastle.crypto.modes.gcm;

import java.util.Vector;
import org.bouncycastle.util.Arrays;

public class Tables1kGCMExponentiator implements GCMExponentiator {
    private Vector lookupPowX2;

    private void ensureAvailable(int v) {
    }

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void exponentiateX(long v, byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.modes.gcm.GCMExponentiator
    public void init(byte[] arr_b) {
        int[] arr_v = GCMUtil.asInts(arr_b);
        if(this.lookupPowX2 != null && (Arrays.areEqual(arr_v, ((int[])this.lookupPowX2.elementAt(0))))) {
            return;
        }
        this.lookupPowX2 = new Vector(8);
        this.lookupPowX2.addElement(arr_v);
    }
}

