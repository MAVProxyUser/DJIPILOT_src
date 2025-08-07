package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdRc extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType AckGimbalCtrPermission;
        public static final enum CmdIdType AppSpecailControl;
        public static final enum CmdIdType CoachMode;
        public static final enum CmdIdType DeleteMaster;
        public static final enum CmdIdType DeleteSlave;
        public static final enum CmdIdType EnableBaseStationRTK;
        public static final enum CmdIdType GetButtonFunction;
        public static final enum CmdIdType GetChannelParams;
        public static final enum CmdIdType GetConnectMaster;
        public static final enum CmdIdType GetControlMode;
        public static final enum CmdIdType GetCustomFuction;
        public static final enum CmdIdType GetFDPushConnectStatus;
        public static final enum CmdIdType GetFDRcCalibrationStatue;
        public static final enum CmdIdType GetFreqModeInfo;
        public static final enum CmdIdType GetGimbalControlMode;
        public static final enum CmdIdType GetGimbalSpeed;
        public static final enum CmdIdType GetHardwareParams;
        public static final enum CmdIdType GetMaster;
        public static final enum CmdIdType GetName;
        public static final enum CmdIdType GetNewControlFunction;
        public static final enum CmdIdType GetPassword;
        public static final enum CmdIdType GetPushBatteryInfo;
        public static final enum CmdIdType GetPushConnectStatus;
        public static final enum CmdIdType GetPushDataSync;
        public static final enum CmdIdType GetPushFollowFocus;
        public static final enum CmdIdType GetPushFollowFocus2;
        public static final enum CmdIdType GetPushGpsInfo;
        public static final enum CmdIdType GetPushMultiRcPairingStatus;
        public static final enum CmdIdType GetPushParams;
        public static final enum CmdIdType GetPushRcCustomButtonsStatus;
        public static final enum CmdIdType GetPushRcFlowControl;
        public static final enum CmdIdType GetPushRcProCustomButtonsStatus;
        public static final enum CmdIdType GetRCParam;
        public static final enum CmdIdType GetRTC;
        public static final enum CmdIdType GetRcRole;
        public static final enum CmdIdType GetRcUnitNLang;
        public static final enum CmdIdType GetSearchMasters;
        public static final enum CmdIdType GetSearchMode;
        public static final enum CmdIdType GetSimFlyStatus;
        public static final enum CmdIdType GetSimPushParams;
        public static final enum CmdIdType GetSlaveList;
        public static final enum CmdIdType GetSlaveMode;
        public static final enum CmdIdType GetSlavePermission;
        public static final enum CmdIdType GetToggle;
        public static final enum CmdIdType GetWheelGain;
        public static final enum CmdIdType HandShake;
        public static final enum CmdIdType MaterSlaveId;
        public static final enum CmdIdType MultiRcPairing;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType RcSlaveStickMode;
        public static final enum CmdIdType RequestGimbalCtrPermission;
        public static final enum CmdIdType RequestSlaveJoin;
        public static final enum CmdIdType SetButtonFunction;
        public static final enum CmdIdType SetCalibration;
        public static final enum CmdIdType SetChannelParams;
        public static final enum CmdIdType SetConnectMaster;
        public static final enum CmdIdType SetControlMode;
        public static final enum CmdIdType SetCustomFuction;
        public static final enum CmdIdType SetFollowFocusInfo;
        public static final enum CmdIdType SetFrequency;
        public static final enum CmdIdType SetGimbalControlMode;
        public static final enum CmdIdType SetGimbalSpeed;
        public static final enum CmdIdType SetMCU407;
        public static final enum CmdIdType SetMaster;
        public static final enum CmdIdType SetName;
        public static final enum CmdIdType SetNewControlFunction;
        public static final enum CmdIdType SetPassword;
        public static final enum CmdIdType SetPowerMode;
        public static final enum CmdIdType SetRTC;
        public static final enum CmdIdType SetRcIndex;
        public static final enum CmdIdType SetRcUnitNLang;
        public static final enum CmdIdType SetSearchMode;
        public static final enum CmdIdType SetSimulation;
        public static final enum CmdIdType SetSlaveMode;
        public static final enum CmdIdType SetSlavePermission;
        public static final enum CmdIdType SetToggle;
        public static final enum CmdIdType SetWheelGain;
        public static final enum CmdIdType VibratingMotorCtrl;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private boolean isNeedCcode;
        private static CmdIdType[] kdH;
        private static final CmdIdType[] kdI;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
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
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
            return this.isNeedCcode;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
        }

        public static CmdIdType valueOf(String s) {
            return (CmdIdType)Enum.valueOf(CmdIdType.class, s);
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
    protected CmdIdInterface[] doO() {
    }
}

