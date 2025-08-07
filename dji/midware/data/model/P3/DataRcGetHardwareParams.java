package dji.midware.data.model.P3;

import android.util.SparseIntArray;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetHardwareParams extends DataBase implements DJIDataSyncListener {
    private static DataRcGetHardwareParams instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetHardwareParams getInstance() {
    }

    public SparseIntArray getList() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

