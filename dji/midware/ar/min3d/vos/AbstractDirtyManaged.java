package dji.midware.ar.min3d.vos;

import dji.midware.ar.min3d.interfaces.IDirtyManaged;
import dji.midware.ar.min3d.interfaces.IDirtyParent;

public abstract class AbstractDirtyManaged implements IDirtyManaged {
    protected IDirtyParent kan;
    protected boolean kao;

    public AbstractDirtyManaged(IDirtyParent iDirtyParent0) {
        this.kan = iDirtyParent0;
    }

    @Override  // dji.midware.ar.min3d.interfaces.IDirtyManaged
    public void dlN() {
        this.kao = true;
        IDirtyParent iDirtyParent0 = this.kan;
        if(iDirtyParent0 != null) {
            iDirtyParent0.dlE();
        }
    }

    @Override  // dji.midware.ar.min3d.interfaces.IDirtyManaged
    public void dlO() {
    }

    @Override  // dji.midware.ar.min3d.interfaces.IDirtyManaged
    public boolean isDirty() {
    }
}

