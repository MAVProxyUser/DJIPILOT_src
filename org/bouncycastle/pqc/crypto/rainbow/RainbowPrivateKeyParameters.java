package org.bouncycastle.pqc.crypto.rainbow;

public class RainbowPrivateKeyParameters extends RainbowKeyParameters {
    private short[][] A1inv;
    private short[][] A2inv;
    private short[] b1;
    private short[] b2;
    private Layer[] layers;
    private int[] vi;

    public RainbowPrivateKeyParameters(short[][] arr2_v, short[] arr_v, short[][] arr2_v1, short[] arr_v1, int[] arr_v2, Layer[] arr_layer) {
        super(true, arr_v2[arr_v2.length - 1] - arr_v2[0]);
        this.A1inv = arr2_v;
        this.b1 = arr_v;
        this.A2inv = arr2_v1;
        this.b2 = arr_v1;
        this.vi = arr_v2;
        this.layers = arr_layer;
    }

    public short[] getB1() {
        return this.b1;
    }

    public short[] getB2() {
    }

    public short[][] getInvA1() {
    }

    public short[][] getInvA2() {
    }

    public Layer[] getLayers() {
    }

    public int[] getVi() {
    }
}

