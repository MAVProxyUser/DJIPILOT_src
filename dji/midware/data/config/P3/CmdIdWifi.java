package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdWifi extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType ConnectMasterWithIdAuthCode;
        public static final enum CmdIdType GetAuthCode;
        public static final enum CmdIdType GetChannelList;
        public static final enum CmdIdType GetCountryCode;
        public static final enum CmdIdType GetPassword;
        public static final enum CmdIdType GetPushElectricSignal;
        public static final enum CmdIdType GetPushFirstAppMac;
        public static final enum CmdIdType GetPushLog;
        public static final enum CmdIdType GetPushMSErrorInfo;
        public static final enum CmdIdType GetPushMasterSlaveStatus;
        public static final enum CmdIdType GetPushSweepFrequency;
        public static final enum CmdIdType GetSSID;
        public static final enum CmdIdType GetSelectionMode;
        public static final enum CmdIdType GetSignalPush;
        public static final enum CmdIdType GetWifiCurCodeRate;
        public static final enum CmdIdType GetWifiFreqMode;
        public static final enum CmdIdType GetWifiFrequency;
        public static final enum CmdIdType IsSupportCountryCode;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType RequestSnrPush;
        public static final enum CmdIdType RestartWifi;
        public static final enum CmdIdType ScanMasterList;
        public static final enum CmdIdType SetMasterSlaveAuthCode;
        public static final enum CmdIdType SetNoiseCheckAdapt;
        public static final enum CmdIdType SetPassword;
        public static final enum CmdIdType SetPowerMode;
        public static final enum CmdIdType SetSSID;
        public static final enum CmdIdType SetSelectionMode;
        public static final enum CmdIdType SetSweepFrequency;
        public static final enum CmdIdType SetWiFiCountryCode;
        public static final enum CmdIdType SetWifiCodeRate;
        public static final enum CmdIdType SetWifiFreq5GMode;
        public static final enum CmdIdType SetWifiFrequency;
        public static final enum CmdIdType SetWifiModeChannel;
        public static final enum CmdIdType SwitchSDR;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isNeedCcode;
        private static CmdIdType[] kdT;
        private static final CmdIdType[] kdU;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
            super(s, v);
            this.isBlock = true;
            this.isNeedCcode = true;
            this.data = v1;
        }

        private CmdIdType(String s, int v, int v1, boolean z) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        public boolean _equals(int v) {
        }

        public static CmdIdType find(int v) {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public DataBase getDataBase() {
            return this.dataBase;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public Class getDataModel() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isBlock() {
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isMix() {
            return false;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public boolean isNeedCcode() {
            return this.isNeedCcode;
        }

        @Override  // dji.midware.interfaces.CmdIdInterface
        public int value() {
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

