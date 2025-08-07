package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcDeleteSlave extends DataBase implements DJIDataSyncListener {
    private int ID;
    private static DataRcDeleteSlave instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcDeleteSlave getInstance() {
        DataRcDeleteSlave dataRcDeleteSlave0;
        Class class0 = DataRcDeleteSlave.class;
        synchronized(class0) {
            if(DataRcDeleteSlave.instance == null) {
                DataRcDeleteSlave.instance = new DataRcDeleteSlave();
            }
            dataRcDeleteSlave0 = DataRcDeleteSlave.instance;
        }
        return dataRcDeleteSlave0;
    }

    public DataRcDeleteSlave setID(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

