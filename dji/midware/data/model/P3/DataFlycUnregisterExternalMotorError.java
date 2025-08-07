package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataFlycUnregisterExternalMotorError extends DataBase implements DJIDataSyncListener {
    private static DataFlycUnregisterExternalMotorError kvS;
    private int kvT;
    private List kvU;
    private long requestId;
    private boolean success;

    static {
    }

    public DataFlycUnregisterExternalMotorError W(long v) {
        this.requestId = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int duA() {
    }

    public DataFlycUnregisterExternalMotorError fX(List list0) {
    }

    public static DataFlycUnregisterExternalMotorError getInstance() {
    }

    public boolean isSuccess() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
        super.setRecData(arr_b);
        this.success = ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
        this.kvT = (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

