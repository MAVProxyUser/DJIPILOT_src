package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Color4;
import java.nio.ByteBuffer;

public class Color4BufferList {
    public static final int jWJ;
    public static final int jWK;
    private ByteBuffer jWL;
    private int jWM;

    public Color4BufferList(int v) {
    }

    public Color4BufferList(ByteBuffer byteBuffer0, int v) {
        this.jWL = ByteBuffer.allocate(byteBuffer0.limit());
        this.jWL.put(byteBuffer0);
        this.jWM = v;
    }

    public Color4 HS(int v) {
        this.jWL.position(v * 4);
        return new Color4(((short)this.jWL.get()), ((short)this.jWL.get()), ((short)this.jWL.get()), ((short)this.jWL.get()));
    }

    public short HT(int v) {
    }

    public short HU(int v) {
    }

    public float HV(int v) {
    }

    public float HW(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Color4 color40) {
        this.jWL.position(v * 4);
        this.jWL.put(((byte)color40.kaw));
        this.jWL.put(((byte)color40.g));
        this.jWL.put(((byte)color40.b));
        this.jWL.put(((byte)color40.kax));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Color4 color40) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1, short v2, short v3, short v4) {
        this.jWL.position(v * 4);
        this.jWL.put(((byte)v1));
        this.jWL.put(((byte)v2));
        this.jWL.put(((byte)v3));
        this.jWL.put(((byte)v4));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color4 color40) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2, short v3) {
    }

    public int capacity() {
        return this.jWL.capacity() / 4;
    }

    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.dkf();
    }

    public ByteBuffer dke() {
        return this.jWL;
    }

    public final Color4BufferList dkf() {
    }

    public int size() {
    }
}

