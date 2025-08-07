package dji.dbox.upgrade.collectpacks;

import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.server.DJIUpServerManager;
import dji.dbox.upgrade.p4.utils.UpAsyncObjectsMonitor.UpAsyncObject;
import java.util.ArrayList;

public abstract class UpBaseCollector {
    protected String TAG;
    private final UpAsyncObject iVC;
    protected final DJIUpDeviceType iVD;
    DJIUpServerManager iVE;
    UpCollectorListener iVF;
    protected DJIUpStatus iVG;

    UpBaseCollector(DJIUpDeviceType dJIUpDeviceType0) {
        this.TAG = this.getClass().getSimpleName();
        this.iVD = dJIUpDeviceType0;
        this.iVG = new DJIUpStatus(dJIUpDeviceType0);
        this.iVG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.iVC = new UpAsyncObject();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpCollectorListener upCollectorListener0) {
        this.iVF = upCollectorListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpServerManager dJIUpServerManager0) {
    }

    public abstract void aD(boolean arg1);

    public abstract void cOJ();

    public abstract ArrayList cOK();

    public DJIUpStatus cOZ() {
    }

    public abstract void cOy();

    public UpAsyncObject cPa() {
    }
}

