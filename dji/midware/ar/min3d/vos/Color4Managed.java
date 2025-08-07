package dji.midware.ar.min3d.vos;

import dji.midware.ar.min3d.Utils;
import dji.midware.ar.min3d.interfaces.IDirtyParent;
import java.nio.FloatBuffer;

public class Color4Managed extends AbstractDirtyManaged {
    private short kaA;
    private short kaB;
    private FloatBuffer kaC;
    private short kay;
    private short kaz;

    public Color4Managed(int v, int v1, int v2, int v3, IDirtyParent iDirtyParent0) {
    }

    public Color4Managed(IDirtyParent iDirtyParent0) {
    }

    public Color4Managed(short v, short v1, short v2, short v3, IDirtyParent iDirtyParent0) {
        super(iDirtyParent0);
        this.kay = v;
        this.kaz = v1;
        this.kaA = v2;
        this.kaB = v3;
        this.kaC = this.dlU();
        this.dlN();
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v), ((short)v1), ((short)v2), ((short)v3));
    }

    public void N(long v) {
        this.kaB = (short)(((int)(v >> 24 & 0xFFL)));
        this.kay = (short)(((int)(v >> 16 & 0xFFL)));
        this.kaz = (short)(((int)(v >> 8 & 0xFFL)));
        this.kaA = (short)(((int)(v & 0xFFL)));
        this.dlN();
    }

    public void Wwwwwwwwwwwwwwwwww(short v) {
    }

    public void Wwwwwwwwwwwwwwwwwww(short v) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(short v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color4 color40) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1, short v2, short v3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FloatBuffer floatBuffer0) {
    }

    public void a(short v) {
    }

    public FloatBuffer dlU() {
        return Utils.Wwwwwwwwwwwwwwwwwww(((float)this.dlW()) / 255.0f, ((float)this.dlX()) / 255.0f, ((float)this.dlY()) / 255.0f, ((float)this.dlZ()) / 255.0f);
    }

    public Color4 dlV() {
    }

    public short dlW() {
    }

    public short dlX() {
        return this.kaz;
    }

    public short dlY() {
    }

    public short dlZ() {
    }

    public FloatBuffer dma() {
    }

    public void dmb() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kaC);
    }

    @Override
    public String toString() {
        return "r:" + ((int)this.kay) + ", g:" + ((int)this.kaz) + ", b:" + ((int)this.kaA) + ", a:" + ((int)this.kaB);
    }
}

