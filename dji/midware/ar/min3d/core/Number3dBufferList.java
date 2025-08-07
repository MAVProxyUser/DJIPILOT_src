package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Number3d;
import java.nio.FloatBuffer;

public class Number3dBufferList {
    public static final int jWJ;
    public static final int jWK;
    private int jWM;
    private FloatBuffer jWW;

    public Number3dBufferList(int v) {
    }

    public Number3dBufferList(FloatBuffer floatBuffer0, int v) {
    }

    public Number3d If(int v) {
    }

    public float Ig(int v) {
    }

    public float Ih(int v) {
        this.jWW.position(v * 3 + 1);
        return this.jWW.get();
    }

    public float Ii(int v) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    public void Wwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jWM, f, f1, f2);
        ++this.jWM;
    }

    public void Wwwwwwwwwwwwwwwwww(float[] arr_f) {
        this.jWW.position(0);
        this.jWW.put(arr_f);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1, float f2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Number3d number3d0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Number3d number3d0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jWM, number3d0);
        ++this.jWM;
    }

    public int capacity() {
    }

    public void clear() {
        this.jWW.clear();
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public FloatBuffer dko() {
    }

    public final Number3dBufferList dkp() {
        this.jWW.position(0);
        return new Number3dBufferList(this.jWW, this.size());
    }

    public int size() {
    }
}

