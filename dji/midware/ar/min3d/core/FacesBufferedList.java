package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Face;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

public class FacesBufferedList {
    public static final int jWJ;
    public static final int jWK;
    private int jWM;
    private ShortBuffer jWN;
    private int jWO;
    private int jWP;
    private boolean jWQ;

    public FacesBufferedList(int v) {
        this.jWO = 0;
        this.jWP = 1;
        this.jWQ = false;
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(v * 3 * 2);
        byteBuffer0.order(ByteOrder.nativeOrder());
        this.jWN = byteBuffer0.asShortBuffer();
    }

    public FacesBufferedList(ShortBuffer shortBuffer0, int v) {
    }

    public Face HX(int v) {
        this.jWN.position(v * 3);
        return new Face(this.jWN.get(), this.jWN.get(), this.jWN.get());
    }

    public short HY(int v) {
    }

    public short HZ(int v) {
    }

    public float Ia(int v) {
    }

    public void Ib(int v) {
    }

    public void Ic(int v) {
    }

    public void Kkkkk(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Face face0) {
        this.jWN.position(v * 3);
        this.jWN.put(face0.kax);
        this.jWN.put(face0.b);
        this.jWN.put(face0.c);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Face face0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, short v1, short v2, short v3) {
        this.jWN.position(v * 3);
        this.jWN.put(v1);
        this.jWN.put(v2);
        this.jWN.put(v3);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Face face0) {
    }

    public int capacity() {
    }

    public void clear() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public int dkg() {
    }

    public int dkh() {
        return this.jWP;
    }

    public boolean dki() {
    }

    public ShortBuffer dkj() {
        return this.jWN;
    }

    public final FacesBufferedList dkk() {
    }

    public void qv(boolean z) {
    }

    public int size() {
    }
}

