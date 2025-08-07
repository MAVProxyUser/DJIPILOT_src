package dji.midware.data.model.P3;

import dji.midware.data.model.common.DataAbstractGetPushActiveStatus;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;

public class DataFlycActiveStatus extends DataAbstractGetPushActiveStatus {
    public interface RetCode {
        public static final int FAILED;
        public static final int REDUNDANT;
        public static final int STATE_ERROR;
        public static final int SUCCESS;
        public static final int TIME_ERROR;

    }

    private static DataFlycActiveStatus instance;

    static {
    }

    public int getFirstByteWhenGet() {
    }

    public static DataFlycActiveStatus getInstance() {
    }

    public boolean isActive() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
        super.setPushRecPack(pack0);
    }

    @Override  // dji.midware.data.model.common.DataAbstractGetPushActiveStatus
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

