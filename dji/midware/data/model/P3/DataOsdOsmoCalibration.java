package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdOsmoCalibration extends DataBase implements DJIDataSyncListener {
    private byte kzj;
    private static DataOsdOsmoCalibration kzk;

    static {
    }

    public void Oq(int v) {
        this.kzj = (byte)v;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdOsmoCalibration getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

