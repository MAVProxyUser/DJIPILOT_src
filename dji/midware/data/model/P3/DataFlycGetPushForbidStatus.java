package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;
import java.util.List;

public class DataFlycGetPushForbidStatus extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIFlightLimitActionEvent extends Enum {
        private static final DJIFlightLimitActionEvent[] $VALUES;
        public static final enum DJIFlightLimitActionEvent Collision;
        public static final enum DJIFlightLimitActionEvent ExitLanding;
        public static final enum DJIFlightLimitActionEvent None;
        public static final enum DJIFlightLimitActionEvent OTHER;
        public static final enum DJIFlightLimitActionEvent StartLanding;
        public static final enum DJIFlightLimitActionEvent StopMotor;
        private int data;

        static {
        }

        private DJIFlightLimitActionEvent(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIFlightLimitActionEvent find(int v) {
        }

        public int value() {
        }

        public static DJIFlightLimitActionEvent valueOf(String s) {
        }

        public static DJIFlightLimitActionEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIFlightLimitAreaState extends Enum {
        private static final DJIFlightLimitAreaState[] $VALUES;
        public static final enum DJIFlightLimitAreaState InHalfLimit;
        public static final enum DJIFlightLimitAreaState InSlowDownArea;
        public static final enum DJIFlightLimitAreaState InnerLimit;
        public static final enum DJIFlightLimitAreaState InnerUnLimit;
        public static final enum DJIFlightLimitAreaState NearLimit;
        public static final enum DJIFlightLimitAreaState None;
        public static final enum DJIFlightLimitAreaState OTHER;
        private int data;

        static {
        }

        private DJIFlightLimitAreaState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIFlightLimitAreaState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DJIFlightLimitAreaState valueOf(String s) {
        }

        public static DJIFlightLimitAreaState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class GohomeFrbAreaState extends Enum {
        private static final GohomeFrbAreaState[] $VALUES;
        public static final enum GohomeFrbAreaState CROSS_AREA;
        public static final enum GohomeFrbAreaState NORMAL;
        public static final enum GohomeFrbAreaState OTHER;
        public static final enum GohomeFrbAreaState TANGENT_AREA;
        private int data;

        static {
        }

        private GohomeFrbAreaState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static GohomeFrbAreaState find(int v) {
        }

        public int value() {
        }

        public static GohomeFrbAreaState valueOf(String s) {
        }

        public static GohomeFrbAreaState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NewFlyfrbState extends Enum {
        private static final NewFlyfrbState[] $VALUES;
        public static final enum NewFlyfrbState IN_WHITE_AREA;
        public static final enum NewFlyfrbState LOCATION_UNKNOWN;
        public static final enum NewFlyfrbState OTHER;
        public static final enum NewFlyfrbState OUTSIDE_LIMIT;
        public static final enum NewFlyfrbState PHONE_IN_LIMIT;
        public static final enum NewFlyfrbState PHONE_IN_LIMIT_HEIGHT;
        public static final enum NewFlyfrbState SEEM_IN_LIMIT;
        public static final enum NewFlyfrbState SEEM_IN_LIMIT_HEIGHT;
        public static final enum NewFlyfrbState UAV_IN_LIMIT;
        public static final enum NewFlyfrbState UAV_IN_LIMIT_HEIGHT;
        private int data;

        static {
            NewFlyfrbState.OUTSIDE_LIMIT = new NewFlyfrbState("OUTSIDE_LIMIT", 0, 0);
            NewFlyfrbState.LOCATION_UNKNOWN = new NewFlyfrbState("LOCATION_UNKNOWN", 1, 1);
            NewFlyfrbState.SEEM_IN_LIMIT = new NewFlyfrbState("SEEM_IN_LIMIT", 2, 2);
            NewFlyfrbState.PHONE_IN_LIMIT = new NewFlyfrbState("PHONE_IN_LIMIT", 3, 3);
            NewFlyfrbState.UAV_IN_LIMIT = new NewFlyfrbState("UAV_IN_LIMIT", 4, 4);
            NewFlyfrbState.SEEM_IN_LIMIT_HEIGHT = new NewFlyfrbState("SEEM_IN_LIMIT_HEIGHT", 5, 5);
            NewFlyfrbState.PHONE_IN_LIMIT_HEIGHT = new NewFlyfrbState("PHONE_IN_LIMIT_HEIGHT", 6, 6);
            NewFlyfrbState.UAV_IN_LIMIT_HEIGHT = new NewFlyfrbState("UAV_IN_LIMIT_HEIGHT", 7, 7);
            NewFlyfrbState.IN_WHITE_AREA = new NewFlyfrbState("IN_WHITE_AREA", 8, 8);
            NewFlyfrbState.OTHER = new NewFlyfrbState("OTHER", 9, 100);
            NewFlyfrbState.$VALUES = new NewFlyfrbState[]{NewFlyfrbState.OUTSIDE_LIMIT, NewFlyfrbState.LOCATION_UNKNOWN, NewFlyfrbState.SEEM_IN_LIMIT, NewFlyfrbState.PHONE_IN_LIMIT, NewFlyfrbState.UAV_IN_LIMIT, NewFlyfrbState.SEEM_IN_LIMIT_HEIGHT, NewFlyfrbState.PHONE_IN_LIMIT_HEIGHT, NewFlyfrbState.UAV_IN_LIMIT_HEIGHT, NewFlyfrbState.IN_WHITE_AREA, NewFlyfrbState.OTHER};
        }

        private NewFlyfrbState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static NewFlyfrbState find(int v) {
        }

        public int value() {
        }

        public static NewFlyfrbState valueOf(String s) {
        }

        public static NewFlyfrbState[] values() {
        }
    }

    private static final int DYNAMIC_DATA_START_INDEX;
    private static DataFlycGetPushForbidStatus instance;
    private boolean isDataRealChanged;
    private ArrayList limitAreaModels;
    private int mCurNewStartIndex;
    private int mCurVersion;
    private List mNewNfzDescs;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private void extractLimitArea() {
    }

    private void extractNewNfzDesc() {
    }

    private void generateNewStartIndex() {
    }

    public DJIFlightLimitActionEvent getDJIFlightLimitActionEvent() {
    }

    public ArrayList getFlightLimitAreaModels() {
        return this.limitAreaModels;
    }

    public DJIFlightLimitAreaState getFlightLimitAreaState() {
    }

    public GohomeFrbAreaState getGohomeFrbAreaState() {
    }

    public static DataFlycGetPushForbidStatus getInstance() {
    }

    public int getLandingCountdown() {
    }

    public int getLicenseUnlockVer() {
    }

    public int getLimitMaxHeight() {
    }

    public List getNewNfzDescs() {
    }

    public NewFlyfrbState getNewState() {
    }

    public int getNfzNum() {
        return (int)(((Integer)this.get(this.mCurNewStartIndex + 8, 1, Integer.class)));
    }

    public int getTfrDataType() {
    }

    public int getVersion() {
    }

    public int getlimitSpaceNum() {
    }

    public boolean has1860Db() {
        return (((int)(((Integer)this.get(3, 1, Integer.class)))) & 0x80) == 0x80;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isStuckMovingSlowly() {
    }

    public boolean isStuckStopMoving() {
        return (((int)(((Integer)this.get(4, 1, Integer.class)))) & 2) == 2;
    }

    public boolean isSupportDetectionV3() {
    }

    public boolean isSupportLicenseUnlock() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void post() {
    }
}

