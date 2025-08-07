package dji.midware.data.model.P3;

import dji.midware.data.model.base.DJICommonDataBase;
import java.util.ArrayList;

public class DataEyeGetPushMultiTrackingInformation extends DJICommonDataBase {
    public static class MultiTrackingTargetInformation {
        public float centerX;
        public float centerY;
        public float height;
        public int index;
        public int mode;
        public int type;
        public float width;

    }

    private static final int TRACKING_INFORMATION_LENGTH;
    private static DataEyeGetPushMultiTrackingInformation instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushMultiTrackingInformation getInstance() {
    }

    public ArrayList getMultiTrackingTargetsInformation() {
    }

    public int getNumberOfTarget() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

