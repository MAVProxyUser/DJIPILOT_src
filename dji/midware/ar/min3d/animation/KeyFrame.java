package dji.midware.ar.min3d.animation;

import dji.midware.ar.min3d.vos.Number3d;

public class KeyFrame {
    private float[] jWG;
    private float[] jWH;
    private int[] jWI;
    private String name;

    public KeyFrame(String s, float[] arr_f) {
        this.name = s;
        this.jWG = arr_f;
    }

    public KeyFrame(String s, float[] arr_f, float[] arr_f1) {
        this(s, arr_f);
        this.jWH = arr_f1;
    }

    public void Kkkkkkkkkkkkkkkk(int[] arr_v) {
    }

    public Number3d Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Number3d number3d1, Number3d number3d2) {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.dkd();
    }

    public float[] dka() {
    }

    public int[] dkb() {
    }

    public float[] dkc() {
    }

    public final KeyFrame dkd() {
    }

    public String getName() {
        return this.name;
    }
}

