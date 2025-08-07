package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetRcUnitNLang extends DataBase implements DJIDataSyncListener {
    private int kDA;
    private int kDB;
    private static DataRcSetRcUnitNLang kDz;

    static {
    }

    public DataRcSetRcUnitNLang Pr(int v) {
    }

    public DataRcSetRcUnitNLang Ps(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetRcUnitNLang getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

