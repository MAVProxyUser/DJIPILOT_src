package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;
import java.util.ArrayList;

public class DataCommonGetPushUpgradeStatus extends DataBase implements DJIDataAsync2Listener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIUpgradeCompleteReason extends Enum {
        private static final DJIUpgradeCompleteReason[] $VALUES;
        public static final enum DJIUpgradeCompleteReason AddPushingItemErr;
        public static final enum DJIUpgradeCompleteReason BackupPackageErr;
        public static final enum DJIUpgradeCompleteReason CfgNotFound;
        public static final enum DJIUpgradeCompleteReason CheckAntirollbackErr;
        public static final enum DJIUpgradeCompleteReason CheckVersionWhiteListErr;
        public static final enum DJIUpgradeCompleteReason ClearModUpStatusErr;
        public static final enum DJIUpgradeCompleteReason ColdRebootErr;
        public static final enum DJIUpgradeCompleteReason CtrlChannelErr;
        public static final enum DJIUpgradeCompleteReason DelUpPackageErr;
        public static final enum DJIUpgradeCompleteReason Failure;
        public static final enum DJIUpgradeCompleteReason FirmNotMatch;
        public static final enum DJIUpgradeCompleteReason FirmwareError;
        public static final enum DJIUpgradeCompleteReason GetTargetModListErr;
        public static final enum DJIUpgradeCompleteReason IllegalDegrade;
        public static final enum DJIUpgradeCompleteReason MotorWorking;
        public static final enum DJIUpgradeCompleteReason MvPackageErr;
        public static final enum DJIUpgradeCompleteReason NoConnectRC;
        public static final enum DJIUpgradeCompleteReason OTHER;
        public static final enum DJIUpgradeCompleteReason PackForGlsErr;
        public static final enum DJIUpgradeCompleteReason PackForRtkErr;
        public static final enum DJIUpgradeCompleteReason PackForUavErr;
        public static final enum DJIUpgradeCompleteReason PackageExtraErr;
        public static final enum DJIUpgradeCompleteReason PackageManagerDeinitErr;
        public static final enum DJIUpgradeCompleteReason PackageParseErr;
        public static final enum DJIUpgradeCompleteReason PrepareModUpErr;
        public static final enum DJIUpgradeCompleteReason PreparePackageManagerErr;
        public static final enum DJIUpgradeCompleteReason RcGlsAftRevertBackErr;
        public static final enum DJIUpgradeCompleteReason RcGlsAftRevertErr;
        public static final enum DJIUpgradeCompleteReason RcRtkAftRevertErr;
        public static final enum DJIUpgradeCompleteReason RcRtkRevertBackErr;
        public static final enum DJIUpgradeCompleteReason RcSDRErr;
        public static final enum DJIUpgradeCompleteReason SameVersion;
        public static final enum DJIUpgradeCompleteReason SaveUpStatusErr;
        public static final enum DJIUpgradeCompleteReason SendDataToGlsErr;
        public static final enum DJIUpgradeCompleteReason SendDataToRtkErr;
        public static final enum DJIUpgradeCompleteReason SendDataToUAVErr;
        public static final enum DJIUpgradeCompleteReason Success;
        public static final enum DJIUpgradeCompleteReason TimeOut;
        public static final enum DJIUpgradeCompleteReason UavSDRErr;
        public static final enum DJIUpgradeCompleteReason UpSubDeviceErr;
        public static final enum DJIUpgradeCompleteReason UpdateCfgFileErr;
        public static final enum DJIUpgradeCompleteReason UserCancel;
        private int data;

        static {
        }

        private DJIUpgradeCompleteReason(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIUpgradeCompleteReason find(int v) {
        }

        public int value() {
        }

        public static DJIUpgradeCompleteReason valueOf(String s) {
        }

        public static DJIUpgradeCompleteReason[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIUpgradeStep extends Enum {
        private static final DJIUpgradeStep[] $VALUES;
        public static final enum DJIUpgradeStep Complete;
        public static final enum DJIUpgradeStep DataUpgrading;
        public static final enum DJIUpgradeStep OTHER;
        public static final enum DJIUpgradeStep Upgrading;
        public static final enum DJIUpgradeStep UserConfirm;
        public static final enum DJIUpgradeStep Verify;
        private int data;

        static {
        }

        private DJIUpgradeStep(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIUpgradeStep find(int v) {
            DJIUpgradeStep dataCommonGetPushUpgradeStatus$DJIUpgradeStep0 = DJIUpgradeStep.OTHER;
            for(int v1 = 0; v1 < DJIUpgradeStep.values().length; ++v1) {
                if(DJIUpgradeStep.values()[v1]._equals(v)) {
                    return DJIUpgradeStep.values()[v1];
                }
            }
            return dataCommonGetPushUpgradeStatus$DJIUpgradeStep0;
        }

        public int value() {
            return this.data;
        }

        public static DJIUpgradeStep valueOf(String s) {
        }

        public static DJIUpgradeStep[] values() {
        }
    }

    public static class DataCommonGetPushUpgradeStatusDescInfo {
        public int mDeviceId;
        public int mDeviceType;
        public int mFirmwareType;
        public int mFirmwareVersion;
        public int mUpgradeProcess;
        public int mUpgradeStatus;

        static DataCommonGetPushUpgradeStatusDescInfo parseItem(byte[] arr_b, int v) {
        }

        @Override
        public String toString() {
        }
    }

    public static class DataCommonGetPushUpgradeStatusInfo {
        public DJIUpgradeCompleteReason completeReason;
        public DataUpgradeStatusInfo dataUpgradeStatusInfo;
        public int mCurUpgradeIndex;
        public ArrayList mUpgradeDescList;
        public int mUpgradeProcess;
        public int mUpgradeResult;
        public int mUpgradeState;
        public DJIUpgradeStep mUpgradeStep;
        public int mUpgradeTimes;
        public int mUserReserve;
        public int mUserTime;

        public void parse(byte[] arr_b) {
        }

        private void reset() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpgradeStatus extends Enum {
        private static final DataUpgradeStatus[] $VALUES;
        public static final enum DataUpgradeStatus AirCtrLinkError;
        public static final enum DataUpgradeStatus AirDataLinkError;
        public static final enum DataUpgradeStatus AirSdrError;
        public static final enum DataUpgradeStatus DataCopyError;
        public static final enum DataUpgradeStatus DataParseError;
        public static final enum DataUpgradeStatus Failure;
        public static final enum DataUpgradeStatus FirmwareErr;
        public static final enum DataUpgradeStatus FtpError;
        public static final enum DataUpgradeStatus GdSdrError;
        public static final enum DataUpgradeStatus OTHER;
        public static final enum DataUpgradeStatus ReqAirToRecvError;
        public static final enum DataUpgradeStatus Success;
        public static final enum DataUpgradeStatus TimeOut;
        public static final enum DataUpgradeStatus TransFromAirToGdError;
        private int data;
        public static final enum DataUpgradeStatus verifyError;

        static {
        }

        private DataUpgradeStatus(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DataUpgradeStatus find(int v) {
        }

        public int value() {
        }

        public static DataUpgradeStatus valueOf(String s) {
        }

        public static DataUpgradeStatus[] values() {
        }
    }

    public static class DataUpgradeStatusInfo {
        public int mUpgradeProcess;
        public DataUpgradeStatus mUpgradeState;

        public void parse(byte[] arr_b) {
        }
    }

    private DataCommonGetPushUpgradeStatusInfo info;
    private static DataCommonGetPushUpgradeStatus instance;
    private int receiverId;
    private int receiverType;
    private UpgradeStep upgradeStep;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getBytes() {
    }

    public DataCommonGetPushUpgradeStatusInfo getDescList() {
        if(this.info == null) {
            this.info = new DataCommonGetPushUpgradeStatusInfo();
        }
        this.info.parse(this._recData);
        return this.info;
    }

    public static DataCommonGetPushUpgradeStatus getInstance() {
    }

    public int getSenderDeviceId() {
    }

    public DeviceType getSenderDeviceType() {
        return this.pack == null ? null : DeviceType.find(this.pack.senderType);
    }

    public boolean isBatteryFailed() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public void pushStatus(UpgradeStep dataCameraGetPushUpgradeStatus$UpgradeStep0, int v, int v1) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }

    class dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.1 {
        static final int[] $SwitchMap$dji$midware$data$model$P3$DataCommonGetPushUpgradeStatus$DJIUpgradeStep;

        static {
        }
    }

}

