package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycRegisterExternalMotorError extends DataBase implements DJIDataSyncListener {
    private static final int TIME_OUT;
    private int id;
    private int jjN;
    private int jjO;
    private String jjP;
    private static final int kuh;
    private static DataFlycRegisterExternalMotorError kui;
    private long requestId;

    static {
    }

    public DataFlycRegisterExternalMotorError Mz(int v) {
        this.id = v;
        return this;
    }

    public int cUW() {
        return this.jjN;
    }

    public int cUX() {
        return this.jjO;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getId() {
    }

    public static DataFlycRegisterExternalMotorError getInstance() {
    }

    public long getRequestId() {
    }

    public boolean isSuccess() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataFlycRegisterExternalMotorError xY(String s) {
        this.jjP = s;
        return this;
    }
}

