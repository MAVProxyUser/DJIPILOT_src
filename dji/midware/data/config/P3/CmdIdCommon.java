package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdCommon extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType AckReceiveFiles;
        public static final enum CmdIdType AckUpgradeStop;
        public static final enum CmdIdType ActiveStatus;
        public static final enum CmdIdType CameraDebugCmd;
        public static final enum CmdIdType CheckMd5AndUpgrade;
        public static final enum CmdIdType CmdNeedEncrypt;
        public static final enum CmdIdType ControlUpgrade;
        public static final enum CmdIdType DataLocker;
        public static final enum CmdIdType DeleteFile;
        public static final enum CmdIdType EnterUpgradeModeAndGetInfo;
        public static final enum CmdIdType FirmwareAnalytics;
        public static final enum CmdIdType GetCfgFile;
        public static final enum CmdIdType GetDeviceInfo;
        public static final enum CmdIdType GetDeviceStatus;
        public static final enum CmdIdType GetPushAppGpsConfig;
        public static final enum CmdIdType GetPushCheckStatus;
        public static final enum CmdIdType GetPushFile;
        public static final enum CmdIdType GetPushFiles;
        public static final enum CmdIdType GetPushLog;
        public static final enum CmdIdType GetPushLogExportProgress;
        public static final enum CmdIdType GetPushLogInfoRequest;
        public static final enum CmdIdType GetPushRequestUpgrade;
        public static final enum CmdIdType GetPushUpgradeStatus;
        public static final enum CmdIdType GetSerialNum;
        public static final enum CmdIdType GetSerialNumberOfMavicRC;
        public static final enum CmdIdType GetVersion;
        public static final enum CmdIdType HeartBeat;
        public static final enum CmdIdType LockLicense;
        public static final enum CmdIdType NegotiateUpgradeInfo;
        public static final enum CmdIdType NewGetPushCheckStatus;
        public static final enum CmdIdType NotifyDisconnect;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType Ping;
        public static final enum CmdIdType PushAllDeviceInfo;
        public static final enum CmdIdType QueryDeviceInfo;
        public static final enum CmdIdType RequestFile;
        public static final enum CmdIdType RequestReceiveData;
        public static final enum CmdIdType RequestSendFiles;
        public static final enum CmdIdType RequestUpgrade;
        public static final enum CmdIdType RestartDevice;
        public static final enum CmdIdType SetAppGpsCyclic;
        public static final enum CmdIdType SetDate;
        public static final enum CmdIdType SetGetTipsAudio;
        public static final enum CmdIdType SetLogExportSelect;
        public static final enum CmdIdType SetLogExportStatus;
        public static final enum CmdIdType SetMultiParam;
        public static final enum CmdIdType SetNewestVersions;
        public static final enum CmdIdType SetResendFiles;
        public static final enum CmdIdType SetStartModuleChecking;
        public static final enum CmdIdType SetUpgradeParams;
        public static final enum CmdIdType TransferFile;
        public static final enum CmdIdType TranslateComplete;
        public static final enum CmdIdType TranslateData;
        public static final enum CmdIdType UpgradeDeviceRegister;
        public static final enum CmdIdType UpgradeSelfRequest;
        public static final enum CmdIdType UpgradeTransferRegister;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kda;
        private static final CmdIdType[] kdb;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0, DataBase dataBase0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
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
        }

        public static CmdIdType valueOf(String s) {
            return (CmdIdType)Enum.valueOf(CmdIdType.class, s);
        }

        public static CmdIdType[] values() {
            return (CmdIdType[])CmdIdType.kdb.clone();
        }
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    public String Illllllllllllllllllll(int v, int v1, int v2) {
        if(v2 == CmdIdType.GetPushLog.value()) {
            if(v == DeviceType.WIFI_G.value()) {
                return DataUtil.getDataModelNameNon("Rc", CmdIdType.find(v2).toString());
            }
            return v == DeviceType.DOUBLE.value() ? "dji.midware.data.model.P3.DataEyeGetPushLog" : this.cr(v, v2);
        }
        if(v2 != CmdIdType.GetPushCheckStatus.value() && v2 != CmdIdType.NewGetPushCheckStatus.value()) {
            return v2 != CmdIdType.ActiveStatus.value() || v != DeviceType.DM368.value() ? this.cr(v, v2) : DataUtil.getDataModelNameNon("Eagle", CmdIdType.find(v2).toString());
        }
        v2 = CmdIdType.GetPushCheckStatus.value();
        if(v == DeviceType.DM368.value()) {
            return 1 == v1 ? DataUtil.getDataModelNameNon("1860", CmdIdType.find(v2).toString()) : this.cr(v, v2);
        }
        if(v == DeviceType.DM368_G.value()) {
            return v1 == 1 ? "" : this.cr(v, v2);
        }
        if(v == DeviceType.DOUBLE.value()) {
            if(v1 == 0) {
                return DJIProductManager.getInstance().dpo() == ProductType.Mammoth ? DataUtil.getDataModelNameNon("2150", CmdIdType.find(v2).toString()) : DataUtil.getDataModelNameNon("2100", CmdIdType.find(v2).toString());
            }
            return this.cr(v, v2);
        }
        return v != DeviceType.RC.value() || v1 != 0 ? this.cr(v, v2) : DataUtil.getDataModelNameNon("Rc", CmdIdType.find(v2).toString());
    }

    public String cr(int v, int v1) {
    }

    @Override  // dji.midware.data.config.P3.DJICmdSetBase
    protected CmdIdInterface[] doO() {
    }
}

