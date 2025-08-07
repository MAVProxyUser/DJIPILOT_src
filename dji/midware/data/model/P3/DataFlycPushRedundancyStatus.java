package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycPushRedundancyStatus extends DataBase {
    public static class NavigationSystemState {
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

    public static class RedundancySwitchInfo {
        public long dstErrCode;
        public int dstImuIndex;
        public int id;
        public int reqID;
        public int resultCode;
        public long srcErrCode;
        public int srcImuIndex;
        public long time;

    }

    private static DataFlycPushRedundancyStatus ktF;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public RS_CMD_TYPE dug() {
    }

    public IMUStatus duh() {
    }

    public RedundancySwitchInfo dui() {
    }

    public NavigationSystemState duj() {
    }

    public static DataFlycPushRedundancyStatus getInstance() {
    }
}

