package dji.midware.data.model.P3;

import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.interfaces.DJIDataCallBack;

public class DataOsdActiveStatus extends DataAbstractGetPushActiveStatus {
    private static DataOsdActiveStatus instance;

    static {
    }

    public static DataOsdActiveStatus getInstance() {
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

