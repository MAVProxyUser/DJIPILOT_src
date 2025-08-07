package dji.midware.data.model.P3;

import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;

public class DataBatteryBoxActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataBatteryBoxActiveStatus kiM;

    static {
    }

    public static DataBatteryBoxActiveStatus getInstance() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

