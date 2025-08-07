package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushPerceptionInformation extends DJICommonDataBase {
    private static DataEyeGetPushPerceptionInformation instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getDirectionIndex() {
    }

    public int getGestureStatus() {
    }

    public static DataEyeGetPushPerceptionInformation getInstance() {
    }

    public int getPerceptionGestureEnableValue() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isPerceptionGestureEnabled() {
    }
}

