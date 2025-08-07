package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataADSBGetFlycKeyVersion extends DataBase implements DJIDataSyncListener {
    private static DataADSBGetFlycKeyVersion mInstance;
    private int mRepeatTime;

    static {
    }

    public DataADSBGetFlycKeyVersion() {
        this.mRepeatTime = -1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBGetFlycKeyVersion getInstance() {
    }

    public int getRetKeyVersion() {
    }

    public boolean isSuccess() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
    }

    public DataADSBGetFlycKeyVersion setRepeatTime(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

