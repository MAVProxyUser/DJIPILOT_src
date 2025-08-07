package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICameraDataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetSaveOriginalPhoto extends DJICameraDataBase implements DJIDataSyncListener {
    private boolean kmL;
    private int kmM;
    private boolean kmN;
    private int kmO;

    public void Kx(int v) {
        this.kmM = v;
    }

    public void Ky(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public void rx(boolean z) {
    }

    public void ry(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

