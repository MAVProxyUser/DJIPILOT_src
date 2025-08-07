package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataAppPushLogItems;
import dji.midware.data.model.P3.DataCameraGetPushLogExportStatus;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus;
import dji.midware.data.model.P3.DataMultiRcControlAuthorityLostNotice;
import dji.midware.data.model.P3.DataOnBoardSDKGetPushAccessoryInfo;
import dji.midware.data.model.P3.DataOnBoardSDKGetPushPingData;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdOnBoardSDK extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType MultiRcControlAuthorityLock;
        public static final enum CmdIdType MultiRcControlAuthorityOwner;
        public static final enum CmdIdType MultiRcControlAuthoritySurpass;
        public static final enum CmdIdType MultiRcControlAuthoritySurpassNotice;
        public static final enum CmdIdType MultiRcExecuteAircraftLostLogic;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType PushDebugLogItem;
        public static final enum CmdIdType SetDebugLogShow;
        public static final enum CmdIdType activateControlGimbalSimultanously;
        private Class cls;
        private int data;
        private DataBase dataBase;
        public static final enum CmdIdType getMappedGimbal;
        public static final enum CmdIdType getPushAccessoryInfo;
        public static final enum CmdIdType getPushDualGimbals;
        public static final enum CmdIdType getPushExportLogStatus;
        private boolean isBlock;
        private boolean isMix;
        private static CmdIdType[] kdw;
        private static final CmdIdType[] kdx;
        public static final enum CmdIdType setAccessoryCommonParams;
        public static final enum CmdIdType setExternalIO;
        public static final enum CmdIdType setLogExportControl;
        public static final enum CmdIdType setMappedGimbal;
        public static final enum CmdIdType setOsdkEnabled;
        public static final enum CmdIdType setPPSEnabled;
        public static final enum CmdIdType setPowerInf;
        public static final enum CmdIdType setVisionEnabled;
        public static final enum CmdIdType startLinkDebug;
        public static final enum CmdIdType stopLinkDebug;
        public static final enum CmdIdType totalLinkDebug;

        static {
            CmdIdType.setExternalIO = new CmdIdType("setExternalIO", 0, 1);
            CmdIdType.setPowerInf = new CmdIdType("setPowerInf", 1, 2);
            CmdIdType.setOsdkEnabled = new CmdIdType("setOsdkEnabled", 2, 3);
            CmdIdType.setPPSEnabled = new CmdIdType("setPPSEnabled", 3, 12);
            CmdIdType.setVisionEnabled = new CmdIdType("setVisionEnabled", 4, 33);
            CmdIdType.setMappedGimbal = new CmdIdType("setMappedGimbal", 5, 5);
            CmdIdType.getMappedGimbal = new CmdIdType("getMappedGimbal", 6, 6, false, DataOnboardGetPushMixInfo.class);
            CmdIdType.activateControlGimbalSimultanously = new CmdIdType("activateControlGimbalSimultanously", 7, 7);
            CmdIdType.getPushDualGimbals = new CmdIdType("getPushDualGimbals", 8, 15, false, DataOnboardGetPushDualGimbals.class);
            CmdIdType.getPushAccessoryInfo = new CmdIdType("getPushAccessoryInfo", 9, 16, false, DataOnBoardSDKGetPushAccessoryInfo.class);
            CmdIdType.setAccessoryCommonParams = new CmdIdType("setAccessoryCommonParams", 10, 18);
            CmdIdType.SetDebugLogShow = new CmdIdType("SetDebugLogShow", 11, 35);
            CmdIdType.PushDebugLogItem = new CmdIdType("PushDebugLogItem", 12, 36, false, DataAppPushLogItems.class);
            CmdIdType.totalLinkDebug = new CmdIdType("totalLinkDebug", 13, 0xE0, false, DataOnBoardSDKGetPushPingData.class);
            CmdIdType.startLinkDebug = new CmdIdType("startLinkDebug", 14, 0xE1);
            CmdIdType.stopLinkDebug = new CmdIdType("stopLinkDebug", 15, 0xE2);
            CmdIdType.getPushExportLogStatus = new CmdIdType("getPushExportLogStatus", 16, 0x30, false, DataCameraGetPushLogExportStatus.class);
            CmdIdType.setLogExportControl = new CmdIdType("setLogExportControl", 17, 49);
            CmdIdType.MultiRcControlAuthorityLock = new CmdIdType("MultiRcControlAuthorityLock", 18, 0x40);
            CmdIdType.MultiRcControlAuthoritySurpass = new CmdIdType("MultiRcControlAuthoritySurpass", 19, 65);
            CmdIdType.MultiRcControlAuthoritySurpassNotice = new CmdIdType("MultiRcControlAuthoritySurpassNotice", 20, 66, false, DataMultiRcControlAuthorityLostNotice.class);
            CmdIdType.MultiRcControlAuthorityOwner = new CmdIdType("MultiRcControlAuthorityOwner", 21, 67, false, DataGetPushMultiRcAuthOwnerStatus.class);
            CmdIdType.MultiRcExecuteAircraftLostLogic = new CmdIdType("MultiRcExecuteAircraftLostLogic", 22, 69);
            CmdIdType.Other = new CmdIdType("Other", 23, 0x1FF);
            CmdIdType.kdx = new CmdIdType[]{CmdIdType.setExternalIO, CmdIdType.setPowerInf, CmdIdType.setOsdkEnabled, CmdIdType.setPPSEnabled, CmdIdType.setVisionEnabled, CmdIdType.setMappedGimbal, CmdIdType.getMappedGimbal, CmdIdType.activateControlGimbalSimultanously, CmdIdType.getPushDualGimbals, CmdIdType.getPushAccessoryInfo, CmdIdType.setAccessoryCommonParams, CmdIdType.SetDebugLogShow, CmdIdType.PushDebugLogItem, CmdIdType.totalLinkDebug, CmdIdType.startLinkDebug, CmdIdType.stopLinkDebug, CmdIdType.getPushExportLogStatus, CmdIdType.setLogExportControl, CmdIdType.MultiRcControlAuthorityLock, CmdIdType.MultiRcControlAuthoritySurpass, CmdIdType.MultiRcControlAuthoritySurpassNotice, CmdIdType.MultiRcControlAuthorityOwner, CmdIdType.MultiRcExecuteAircraftLostLogic, CmdIdType.Other};
            CmdIdType.kdw = CmdIdType.values();
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
            CmdIdType cmdIdOnBoardSDK$CmdIdType0 = CmdIdType.Other;
            for(int v1 = 0; true; ++v1) {
                CmdIdType[] arr_cmdIdOnBoardSDK$CmdIdType = CmdIdType.kdw;
                if(v1 >= arr_cmdIdOnBoardSDK$CmdIdType.length) {
                    return cmdIdOnBoardSDK$CmdIdType0;
                }
                if(arr_cmdIdOnBoardSDK$CmdIdType[v1]._equals(v)) {
                    return CmdIdType.kdw[v1];
                }
            }
            return cmdIdOnBoardSDK$CmdIdType0;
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
        return this.cr(v, v2);
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

