package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdFlyc2 extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType DownloadActionConfig;
        public static final enum CmdIdType DownloadInitInfo;
        public static final enum CmdIdType DownloadWaypointMission;
        public static final enum CmdIdType GetBreakPointInfo;
        public static final enum CmdIdType GetGlobalCruiseSpeed;
        public static final enum CmdIdType GetMaxWaypointCount;
        public static final enum CmdIdType GetStorageActionStartEndIndex;
        public static final enum CmdIdType GetStorageWaypointStartEndIndex;
        public static final enum CmdIdType GetWaypoint2InterruptStatus;
        public static final enum CmdIdType GetWaypointInfo;
        public static final enum CmdIdType GetWaypointVersionInfo;
        public static final enum CmdIdType InitWaypointMission;
        public static final enum CmdIdType InterruptRecoverMission;
        public static final enum CmdIdType MASS_CENTER_CALI_STATUS;
        public static final enum CmdIdType MissionEventDataInfoPush;
        public static final enum CmdIdType MissionStateDataInfoPush;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PauseResumeWaypointMission;
        public static final enum CmdIdType RTK_ABNORMAL_STATUS;
        public static final enum CmdIdType RequestSalesStrategy;
        public static final enum CmdIdType SetClimbCircleInfo;
        public static final enum CmdIdType SetGlobalCruiseSpeed;
        public static final enum CmdIdType SetLimitLiftedGoHomeHeight;
        public static final enum CmdIdType StopWaypointMission;
        public static final enum CmdIdType UploadActionConfig;
        public static final enum CmdIdType UploadWaypointsInfo;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdl;
        private static final CmdIdType[] kdm;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
            super(s, v);
            this.isBlock = true;
            this.isMix = false;
            this.isNeedCcode = false;
            this.data = v1;
            this.isBlock = z;
            this.cls = class0;
            this.dataBase = DataUtil.getDataBaseInstRefl(class0);
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, boolean z2, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
            return this.isMix;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
            return this.data;
        }

        public static CmdIdType valueOf(String s) {
        }

        public static CmdIdType[] values() {
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public CmdIdInterface[] doO() {
        return CmdIdType.values();
    }
}

