package dji.midware.data.model.P3;

import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;

public class DataBatteryActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataBatteryActiveStatus instance;
    private int mIndexMultiBattery;

    static {
    }

    public static DataBatteryActiveStatus getInstance() {
    }

    public int getSenderIndex() {
    }

    public DataBatteryActiveStatus setIndexMultiBattery(int v) {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

