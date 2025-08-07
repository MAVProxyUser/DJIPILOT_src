package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataDm368GetPushCheckStatus extends DataBase {
    private static DataDm368GetPushCheckStatus instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean get68013ConnectStatus() {
    }

    public boolean getAppConnectStatus() {
    }

    public boolean getEncryptStatus() {
    }

    public boolean getHDMIConnectStatus() {
    }

    public static DataDm368GetPushCheckStatus getInstance() {
        DataDm368GetPushCheckStatus dataDm368GetPushCheckStatus0;
        Class class0 = DataDm368GetPushCheckStatus.class;
        synchronized(class0) {
            if(DataDm368GetPushCheckStatus.instance == null) {
                DataDm368GetPushCheckStatus.instance = new DataDm368GetPushCheckStatus();
                DataDm368GetPushCheckStatus.instance.isNeedPushLosed = true;
                DataDm368GetPushCheckStatus.instance.isRemoteModel = true;
            }
            dataDm368GetPushCheckStatus0 = DataDm368GetPushCheckStatus.instance;
        }
        return dataDm368GetPushCheckStatus0;
    }

    public int getVideoBps() {
    }
}

