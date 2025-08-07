package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.DJIDeviceUtils;
import java.util.Date;

public class DataCenterGetBatteryProductDate extends DataBase implements DJIDataSyncListener {
    private static final String TAG;
    private static DataCenterGetBatteryProductDate mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCenterGetBatteryProductDate getInstance() {
    }

    private int getProductDate() {
        return (int)(((Integer)this.get(10, 2, Integer.class)));
    }

    public Date getProductionCDate() {
        return DJIDeviceUtils.Si(this.getProductDate());
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

