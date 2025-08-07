package dji.logic.camera;

import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.util.DJIEventBusUtil;

public class DJILogicCameraInfo {
    private static DJILogicCameraInfo jRN;
    private long jRO;
    private int version;

    static {
    }

    public void destroy() {
    }

    private void diF() {
    }

    public static DJILogicCameraInfo getInstance() {
    }

    public int getVersion() {
        return this.version;
    }

    public void init() {
        DJIEventBusUtil.register(this);
        if(DataCameraGetPushStateInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataCameraGetPushStateInfo.getInstance());
        }
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

