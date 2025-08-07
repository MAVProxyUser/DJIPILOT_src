package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetSlaveList extends DataBase implements DJIDataSyncListener {
    public static class RcModel {
        public int id;
        public boolean isOpen;
        public String name;
        public int password;
        public boolean pitch;
        public boolean playback;
        public int quality;
        public boolean record;
        public boolean roll;
        public boolean takephoto;
        public boolean yaw;

    }

    private static DataRcGetSlaveList instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetSlaveList getInstance() {
        DataRcGetSlaveList dataRcGetSlaveList0;
        Class class0 = DataRcGetSlaveList.class;
        synchronized(class0) {
            if(DataRcGetSlaveList.instance == null) {
                DataRcGetSlaveList.instance = new DataRcGetSlaveList();
            }
            dataRcGetSlaveList0 = DataRcGetSlaveList.instance;
        }
        return dataRcGetSlaveList0;
    }

    public SparseArray getList() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

