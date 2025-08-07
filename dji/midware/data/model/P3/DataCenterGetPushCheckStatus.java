package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataCenterGetPushCheckStatus extends DataBase {
    private static DataCenterGetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getBatteryConnectStatus() {
    }

    public boolean getGpsConnectStatus() {
    }

    public static DataCenterGetPushCheckStatus getInstance() {
        DataCenterGetPushCheckStatus dataCenterGetPushCheckStatus0;
        Class class0 = DataCenterGetPushCheckStatus.class;
        synchronized(class0) {
            if(DataCenterGetPushCheckStatus.instance == null) {
                DataCenterGetPushCheckStatus.instance = new DataCenterGetPushCheckStatus();
            }
            dataCenterGetPushCheckStatus0 = DataCenterGetPushCheckStatus.instance;
        }
        return dataCenterGetPushCheckStatus0;
    }

    public boolean getMcConnectStatus() {
    }

    public boolean isOK() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

