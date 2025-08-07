package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonSetMultiParam extends DataBase implements DJIDataSyncListener {
    private byte[] kom;
    private static DataCommonSetMultiParam kpv;
    private DeviceType mReceiverType;

    static {
    }

    public DataCommonSetMultiParam QQOOOOOOOOO(byte[] arr_b) {
        this.kom = arr_b;
        return this;
    }

    public DataCommonSetMultiParam Wwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsv() {
    }

    public static DataCommonSetMultiParam getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

