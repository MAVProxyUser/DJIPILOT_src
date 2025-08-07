package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSlaveStickMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OperationMode extends Enum {
        public static final enum OperationMode GET;
        public static final enum OperationMode SET;
        private static final OperationMode[] kDM;
        private int value;

        static {
            OperationMode.GET = new OperationMode("GET", 0, 0);
            OperationMode.SET = new OperationMode("SET", 1, 1);
            OperationMode.kDM = new OperationMode[]{OperationMode.GET, OperationMode.SET};
        }

        private OperationMode(String s, int v, int v1) {
        }

        public int value() {
        }

        public static OperationMode valueOf(String s) {
        }

        public static OperationMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StickMode extends Enum {
        public static final enum StickMode LEFT_PITCH_AND_YAW;
        public static final enum StickMode LEFT_PITCH_RIGHT_YAW;
        public static final enum StickMode LEFT_YAW_RIGHT_PITCH;
        public static final enum StickMode RIGHT_PITCH_AND_YAW;
        public static final enum StickMode UNKNOWN;
        private static final StickMode[] kDN;
        private int value;

        static {
            StickMode.LEFT_PITCH_RIGHT_YAW = new StickMode("LEFT_PITCH_RIGHT_YAW", 0, 1);
            StickMode.LEFT_YAW_RIGHT_PITCH = new StickMode("LEFT_YAW_RIGHT_PITCH", 1, 2);
            StickMode.LEFT_PITCH_AND_YAW = new StickMode("LEFT_PITCH_AND_YAW", 2, 3);
            StickMode.RIGHT_PITCH_AND_YAW = new StickMode("RIGHT_PITCH_AND_YAW", 3, 4);
            StickMode.UNKNOWN = new StickMode("UNKNOWN", 4, 0xFF);
            StickMode.kDN = new StickMode[]{StickMode.LEFT_PITCH_RIGHT_YAW, StickMode.LEFT_YAW_RIGHT_PITCH, StickMode.LEFT_PITCH_AND_YAW, StickMode.RIGHT_PITCH_AND_YAW, StickMode.UNKNOWN};
        }

        private StickMode(String s, int v, int v1) {
        }

        public static StickMode find(int v) {
        }

        public int value() {
        }

        public static StickMode valueOf(String s) {
        }

        public static StickMode[] values() {
        }
    }

    private OperationMode kDK;
    private StickMode kDL;

    public DataRcSlaveStickMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OperationMode dataRcSlaveStickMode$OperationMode0) {
    }

    public DataRcSlaveStickMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StickMode dataRcSlaveStickMode$StickMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static StickMode getStickMode(DataRcSlaveStickMode dataRcSlaveStickMode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

