package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataGimbalRollFinetune extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CallBackStatus extends Enum {
        private static final CallBackStatus[] $VALUES;
        public static final enum CallBackStatus MINUSMAX;
        public static final enum CallBackStatus NORMAL;
        public static final enum CallBackStatus OTHER;
        public static final enum CallBackStatus PLUSMAX;
        private final int value;

        static {
        }

        private CallBackStatus(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public boolean _equals(int v) {
        }

        public static CallBackStatus find(int v) {
        }

        public int value() {
        }

        public static CallBackStatus valueOf(String s) {
        }

        public static CallBackStatus[] values() {
            return (CallBackStatus[])CallBackStatus.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FineTuneAxis extends Enum {
        private static final FineTuneAxis[] $VALUES;
        public static final enum FineTuneAxis PITCH;
        public static final enum FineTuneAxis ROLL;
        public static final enum FineTuneAxis YAW;
        private final int cmdValue;

        static {
            FineTuneAxis.ROLL = new FineTuneAxis("ROLL", 0, 0);
            FineTuneAxis.PITCH = new FineTuneAxis("PITCH", 1, 2);
            FineTuneAxis.YAW = new FineTuneAxis("YAW", 2, 4);
            FineTuneAxis.$VALUES = new FineTuneAxis[]{FineTuneAxis.ROLL, FineTuneAxis.PITCH, FineTuneAxis.YAW};
        }

        private FineTuneAxis(String s, int v, int v1) {
        }

        static int access$000(FineTuneAxis dataGimbalRollFinetune$FineTuneAxis0) {
        }

        public static FineTuneAxis valueOf(String s) {
        }

        public static FineTuneAxis[] values() {
        }
    }

    public static final int CAMERA_GIMBAL_TYPE_FPV;
    public static final int CAMERA_GIMBAL_TYPE_NORMAL;
    private static DataGimbalRollFinetune instance;
    private int mAxis;
    private byte mData;
    private int mRepeatTimes;
    private int mTimeOut;
    private int mType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCameraGimbalType() {
    }

    public static DataGimbalRollFinetune getInstance() {
    }

    public CallBackStatus getPitchCallBackStatus() {
    }

    public CallBackStatus getRollCallBackStatus() {
    }

    public CallBackStatus getYawCallBackStatus() {
    }

    public void setCameraGimbalType(int v) {
    }

    public DataGimbalRollFinetune setFineTuneAxis(FineTuneAxis dataGimbalRollFinetune$FineTuneAxis0) {
    }

    public DataGimbalRollFinetune setFineTuneValue(byte b) {
    }

    public void setRepeatTimes(int v) {
        this.mRepeatTimes = v;
    }

    public void setTimeOut(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

