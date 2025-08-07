package dji.midware.ar.min3d.vos;

import dji.midware.ar.min3d.interfaces.IDirtyParent;
import java.nio.FloatBuffer;

public class Light extends AbstractDirtyManaged implements IDirtyParent {
    public Number3dManaged kaK;
    public Number3dManaged kaL;
    public Color4Managed kaM;
    public Color4Managed kaN;
    public Color4Managed kaO;
    public Color4Managed kaP;
    private LightType kaQ;
    public BooleanManaged kaR;
    public FloatBuffer kaS;
    public FloatManaged kaT;
    public FloatManaged kaU;
    public Number3dManaged kaV;

    public void Wwwwwwwwwwwwwwww(float f, float f1, float f2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightType lightType0) {
        this.kaQ = lightType0;
        this.kaK.dlN();
    }

    public void Zzzz(Float float0) {
    }

    public void cM(float f) {
    }

    public void cN(float f) {
    }

    public void cO(float f) {
    }

    public void cP(float f) {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IDirtyParent
    public void dlE() {
    }

    public LightType dmh() {
    }

    public float dmi() {
    }

    public float dmj() {
    }

    public void dmk() {
    }

    public float dml() {
    }

    public float dmm() {
        return this.kaV.getY();
    }

    public float dmn() {
    }

    public void dmo() {
    }

    public void dmp() {
    }

    public void eg(Boolean boolean0) {
    }

    public boolean isVisible() {
    }
}

