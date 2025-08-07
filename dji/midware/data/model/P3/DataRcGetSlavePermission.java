package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetSlavePermission extends DataBase implements DJIDataSyncListener {
    private static DataRcGetSlavePermission instance;
    private SparseArray result;

    static {
    }

    public DataRcGetSlavePermission() {
        this.result = new SparseArray();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetSlavePermission getInstance() {
    }

    public RcSlavePermission getPermission(int v) {
        return this.result == null ? null : ((RcSlavePermission)this.result.get(v));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

