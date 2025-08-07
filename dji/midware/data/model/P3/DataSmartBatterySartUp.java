package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSmartBatterySartUp extends DataBase implements DJIDataSyncListener {
    private int index;
    private static DataSmartBatterySartUp kFz;

    static {
    }

    public DataSmartBatterySartUp PS(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getIndex() {
    }

    public static DataSmartBatterySartUp getInstance() {
        if(DataSmartBatterySartUp.kFz == null) {
            DataSmartBatterySartUp.kFz = new DataSmartBatterySartUp();
        }
        return DataSmartBatterySartUp.kFz;
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

