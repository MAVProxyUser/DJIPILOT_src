package dji.midware.ar.min3d.vos;

import dji.midware.ar.min3d.interfaces.IDirtyParent;

public class FloatManaged extends AbstractDirtyManaged {
    private float kaD;

    public FloatManaged(float f, IDirtyParent iDirtyParent0) {
    }

    public void cG(float f) {
        this.kaD = f;
        this.dlN();
    }

    public float get() {
    }
}

