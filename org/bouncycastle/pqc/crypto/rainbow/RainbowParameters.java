package org.bouncycastle.pqc.crypto.rainbow;

import org.bouncycastle.crypto.CipherParameters;

public class RainbowParameters implements CipherParameters {
    private final int[] DEFAULT_VI;
    private int[] vi;

    public RainbowParameters() {
        this.DEFAULT_VI = new int[]{6, 12, 17, 22, 33};
        this.vi = this.DEFAULT_VI;
    }

    public RainbowParameters(int[] arr_v) {
        this.DEFAULT_VI = new int[]{6, 12, 17, 22, 33};
        this.vi = arr_v;
        try {
            this.checkParams();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    private void checkParams() throws Exception {
        int[] arr_v = this.vi;
        if(arr_v != null) {
            if(arr_v.length > 1) {
                int v = 0;
                do {
                    int[] arr_v1 = this.vi;
                    if(v >= arr_v1.length - 1) {
                        return;
                    }
                    int v1 = arr_v1[v];
                    ++v;
                }
                while(v1 < arr_v1[v]);
                throw new Exception("v[i] has to be smaller than v[i+1]");
            }
            throw new Exception("Rainbow needs at least 1 layer, such that v1 < v2.");
        }
        throw new Exception("no layers defined.");
    }

    public int getDocLength() {
    }

    public int getNumOfLayers() {
    }

    public int[] getVi() {
        return this.vi;
    }
}

