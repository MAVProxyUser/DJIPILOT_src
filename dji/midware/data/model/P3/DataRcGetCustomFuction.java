package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetCustomFuction extends DataBase implements DJIDataSyncListener {
    private static DataRcGetCustomFuction instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getC1() {
    }

    public int getC2() {
    }

    public int getC3() {
    }

    public int getCustomButton(ProCustomButton dataRcSetCustomFuction$ProCustomButton0) {
    }

    public static DataRcGetCustomFuction getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

