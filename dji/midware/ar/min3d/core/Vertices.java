package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Number3d;
import dji.midware.ar.min3d.vos.Uv;

public class Vertices {
    private Number3dBufferList jYm;
    private UvBufferList jYn;
    private Number3dBufferList jYo;
    private Color4BufferList jYp;
    private boolean jYq;
    private boolean jYr;
    private boolean jYs;

    public Vertices(int v) {
    }

    public Vertices(int v, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public Vertices(Number3dBufferList number3dBufferList0, UvBufferList uvBufferList0, Number3dBufferList number3dBufferList1, Color4BufferList color4BufferList0) {
        this.jYm = number3dBufferList0;
        this.jYn = uvBufferList0;
        this.jYo = number3dBufferList1;
        this.jYp = color4BufferList0;
        boolean z = true;
        this.jYq = this.jYn != null && this.jYn.size() > 0;
        this.jYr = this.jYo != null && this.jYo.size() > 0;
        if(this.jYp == null || this.jYp.size() <= 0) {
            z = false;
        }
        this.jYs = z;
    }

    public void Wwwwwwwwwwwwwwww(float[] arr_f) {
    }

    public void Wwwwwwwwwwwwwwwww(float[] arr_f) {
    }

    public short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4, float f5, float f6, float f7, short v, short v1, short v2, short v3) {
    }

    public short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number3d number3d0, Uv uv0, Number3d number3d1, Color4 color40) {
        this.jYm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number3d0);
        if(this.jYq) {
            this.jYn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(uv0);
        }
        if(this.jYr) {
            this.jYo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number3d1);
        }
        if(this.jYs) {
            this.jYp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(color40);
        }
        return (short)(this.jYm.size() - 1);
    }

    public int capacity() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    Number3dBufferList dkD() {
    }

    UvBufferList dkE() {
        return this.jYn;
    }

    Number3dBufferList dkF() {
        return this.jYo;
    }

    Color4BufferList dkG() {
    }

    public boolean dkH() {
    }

    public boolean dkI() {
    }

    public boolean dlL() {
    }

    public final Vertices dlM() {
    }

    public int size() {
    }
}

