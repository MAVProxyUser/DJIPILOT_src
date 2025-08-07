package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataFlycRedundancyStatus extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class COLOR_STATUS extends Enum {
        public static final enum COLOR_STATUS GRAY;
        public static final enum COLOR_STATUS GREEN;
        public static final enum COLOR_STATUS GREEN_FLASH;
        public static final enum COLOR_STATUS RED;
        public static final enum COLOR_STATUS RED_FLASH;
        public static final enum COLOR_STATUS YELLOW;
        public static final enum COLOR_STATUS YELLOW_FLASH;
        private static final COLOR_STATUS[] ktV;
        private int mValue;

        static {
        }

        private COLOR_STATUS(String s, int v, int v1) {
        }

        public boolean belongs(int v) {
        }

        public static COLOR_STATUS ofValue(int v) {
        }

        public int value() {
            return this.mValue;
        }

        public static COLOR_STATUS valueOf(String s) {
        }

        public static COLOR_STATUS[] values() {
        }
    }

    public static class IMUStatus {
        public boolean canProduction;
        public boolean canRepairForFree;
        public int colorStatus;
        public int devErrCode;
        public int devIndex;
        public int devType;
        public int id;
        public int imuIndex;
        public boolean isCtrlUsed;
        public boolean isNSUsed;
        public boolean isNeedAnalyseByApp;
        public boolean isNeedRefreshLed;
        public boolean isNeedShowAtStatusBar;
        public boolean isRealInAir;
        public long time;
        public int userAction;

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RS_CMD_TYPE extends Enum {
        public static final enum RS_CMD_TYPE ASK_ERR_STATE;
        public static final enum RS_CMD_TYPE ASK_VERSION;
        public static final enum RS_CMD_TYPE SEND_ERR_STATE;
        public static final enum RS_CMD_TYPE SEND_SWITCH_STATE;
        private static final RS_CMD_TYPE[] ktW;
        private int mValue;

        static {
        }

        private RS_CMD_TYPE(String s, int v, int v1) {
        }

        public boolean belongs(int v) {
        }

        public static RS_CMD_TYPE ofValue(int v) {
            RS_CMD_TYPE[] arr_dataFlycRedundancyStatus$RS_CMD_TYPE = RS_CMD_TYPE.values();
            for(int v1 = 0; v1 < arr_dataFlycRedundancyStatus$RS_CMD_TYPE.length; ++v1) {
                RS_CMD_TYPE dataFlycRedundancyStatus$RS_CMD_TYPE0 = arr_dataFlycRedundancyStatus$RS_CMD_TYPE[v1];
                if(dataFlycRedundancyStatus$RS_CMD_TYPE0.belongs(v)) {
                    return dataFlycRedundancyStatus$RS_CMD_TYPE0;
                }
            }
            return RS_CMD_TYPE.ASK_VERSION;
        }

        public int value() {
        }

        public static RS_CMD_TYPE valueOf(String s) {
        }

        public static RS_CMD_TYPE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class USER_ACTION extends Enum {
        public static final enum USER_ACTION CALC_COMPASS;
        public static final enum USER_ACTION CALC_IMU;
        public static final enum USER_ACTION CHECK_CONNECTION;
        public static final enum USER_ACTION CHECK_INSTALL;
        public static final enum USER_ACTION FILL_INSTALL;
        public static final enum USER_ACTION FILL_RIGHT_PARAMS;
        public static final enum USER_ACTION FIND_LARGE_PLACE;
        public static final enum USER_ACTION LANDING_FOR_CHECKING;
        public static final enum USER_ACTION None;
        public static final enum USER_ACTION REBOOT_PILOT;
        public static final enum USER_ACTION REPAIR;
        public static final enum USER_ACTION REQUEST_PERMISSION;
        public static final enum USER_ACTION STABLE_FLY;
        public static final enum USER_ACTION STAY_GROUND;
        public static final enum USER_ACTION SWITCH_ATTI_MODE;
        public static final enum USER_ACTION SWITCH_IMU;
        public static final enum USER_ACTION UNLOCK;
        public static final enum USER_ACTION UPGRATE;
        public static final enum USER_ACTION WAIT_FILOT_COLD;
        public static final enum USER_ACTION WAIT_WARM_UP;
        private static final USER_ACTION[] ktX;
        private int mValue;

        static {
        }

        private USER_ACTION(String s, int v, int v1) {
            super(s, v);
            this.mValue = 0;
            this.mValue = v1;
        }

        public boolean belongs(int v) {
        }

        public static USER_ACTION ofValue(int v) {
            USER_ACTION[] arr_dataFlycRedundancyStatus$USER_ACTION = USER_ACTION.values();
            for(int v1 = 0; v1 < arr_dataFlycRedundancyStatus$USER_ACTION.length; ++v1) {
                USER_ACTION dataFlycRedundancyStatus$USER_ACTION0 = arr_dataFlycRedundancyStatus$USER_ACTION[v1];
                if(dataFlycRedundancyStatus$USER_ACTION0.belongs(v)) {
                    return dataFlycRedundancyStatus$USER_ACTION0;
                }
            }
            return USER_ACTION.None;
        }

        public int value() {
        }

        public static USER_ACTION valueOf(String s) {
        }

        public static USER_ACTION[] values() {
        }
    }

    public static class VersionResult {
        public int GPS;
        public int igc;
        public int ktY;
        public int ktZ;
        public int kua;
        public int kub;
        public int kuc;
        public int kud;
        public int kue;
        public int kuf;
        public int kug;

        public boolean dum() {
        }
    }

    private static DataFlycRedundancyStatus ktI;
    public static final int ktJ;
    public static final int ktK;
    public static final int ktL;
    public static final int ktM;
    public static final int ktN;
    public static final int ktO;
    public static final int ktP;
    public static final int ktQ;
    public static final int ktR;
    public static final int ktS;
    public static final int ktT;
    private RS_CMD_TYPE ktU;

    static {
    }

    public DataFlycRedundancyStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RS_CMD_TYPE dataFlycRedundancyStatus$RS_CMD_TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RS_CMD_TYPE dug() {
    }

    public VersionResult duk() {
    }

    public List dul() {
    }

    public static DataFlycRedundancyStatus getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

