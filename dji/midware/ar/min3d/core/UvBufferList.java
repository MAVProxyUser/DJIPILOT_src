package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Uv;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

public class UvBufferList {
    public static final int jWJ;
    public static final int jWK;
    private int jWM;
    private FloatBuffer jWW;

    public UvBufferList(int v) {
    }

    public UvBufferList(FloatBuffer floatBuffer0, int v) {
        this.jWM = 0;
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(floatBuffer0.limit() * 4);
        byteBuffer0.order(ByteOrder.nativeOrder());
        this.jWW = byteBuffer0.asFloatBuffer();
        this.jWW.put(floatBuffer0);
        this.jWM = v;
    }

    public void IIllllll(float f, float f1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jWM, f, f1);
        ++this.jWM;
    }

    public Uv Io(int v) {
    }

    public float Ip(int v) {
    }

    public float Iq(int v) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkk(int v, float f) {
        this.jWW.position(v * 2 + 1);
        this.jWW.put(f);
    }

    public void Kkkkkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Uv uv0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Uv uv0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uv uv0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jWM, uv0);
        ++this.jWM;
    }

    public int capacity() {
        return this.jWW.capacity() / 2;
    }

    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public FloatBuffer dko() {
    }

    public final UvBufferList dlK() {
    }

    public int size() {
    }
}

