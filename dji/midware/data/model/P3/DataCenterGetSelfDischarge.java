package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCenterGetSelfDischarge extends DataBase implements DJIDataSyncListener {
    private static DataCenterGetSelfDischarge instance;
    private int mEncrypt;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDay() {
    }

    public static DataCenterGetSelfDischarge getInstance() {
        DataCenterGetSelfDischarge dataCenterGetSelfDischarge0;
        Class class0 = DataCenterGetSelfDischarge.class;
        synchronized(class0) {
            if(DataCenterGetSelfDischarge.instance == null) {
                DataCenterGetSelfDischarge.instance = new DataCenterGetSelfDischarge();
            }
            dataCenterGetSelfDischarge0 = DataCenterGetSelfDischarge.instance;
        }
        return dataCenterGetSelfDischarge0;
    }

    public DataCenterGetSelfDischarge setEncrypt(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

