package dji.midware.ar.min3d.vos;

public class TexEnvxVo {
    public int cMw;
    public int kbd;

    public TexEnvxVo() {
    }

    public TexEnvxVo(int v, int v1) {
        this.kbd = 0x2200;
        this.cMw = 0x2100;
        this.kbd = v;
        this.cMw = v1;
    }

    public void cq(int v, int v1) {
        this.kbd = v;
        this.cMw = v1;
    }
}

