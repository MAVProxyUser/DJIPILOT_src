package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeEasySelfCalibration extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SelfRequest extends Enum {
        public static final enum SelfRequest ByUser;
        public static final enum SelfRequest Cancel;
        public static final enum SelfRequest None;
        public static final enum SelfRequest OTHER;
        private final int data;
        private static final SelfRequest[] kqQ;

        static {
        }

        private SelfRequest(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SelfRequest find(int v) {
            SelfRequest dataEyeEasySelfCalibration$SelfRequest0 = SelfRequest.None;
            SelfRequest[] arr_dataEyeEasySelfCalibration$SelfRequest = SelfRequest.values();
            for(int v1 = 0; v1 < arr_dataEyeEasySelfCalibration$SelfRequest.length; ++v1) {
                SelfRequest dataEyeEasySelfCalibration$SelfRequest1 = arr_dataEyeEasySelfCalibration$SelfRequest[v1];
                if(dataEyeEasySelfCalibration$SelfRequest1._equals(v)) {
                    return dataEyeEasySelfCalibration$SelfRequest1;
                }
            }
            return dataEyeEasySelfCalibration$SelfRequest0;
        }

        public int value() {
            return this.data;
        }

        public static SelfRequest valueOf(String s) {
        }

        public static SelfRequest[] values() {
        }
    }

    private static DataEyeEasySelfCalibration kqO;
    private SelfRequest kqP;

    static {
    }

    public DataEyeEasySelfCalibration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelfRequest dataEyeEasySelfCalibration$SelfRequest0) {
        this.kqP = dataEyeEasySelfCalibration$SelfRequest0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeEasySelfCalibration getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

