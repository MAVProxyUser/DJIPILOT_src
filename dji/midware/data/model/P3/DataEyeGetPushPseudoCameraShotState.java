package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;

public class DataEyeGetPushPseudoCameraShotState extends DJICommonDataBase {
    private static DataEyeGetPushPseudoCameraShotState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushPseudoCameraShotState getInstance() {
        DataEyeGetPushPseudoCameraShotState dataEyeGetPushPseudoCameraShotState0;
        Class class0 = DataEyeGetPushPseudoCameraShotState.class;
        synchronized(class0) {
            if(DataEyeGetPushPseudoCameraShotState.instance == null) {
                DataEyeGetPushPseudoCameraShotState.instance = new DataEyeGetPushPseudoCameraShotState();
            }
            dataEyeGetPushPseudoCameraShotState0 = DataEyeGetPushPseudoCameraShotState.instance;
        }
        return dataEyeGetPushPseudoCameraShotState0;
    }

    public PseudoCameraCmdResult getPseudoCameraCmdResult() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }
}

