package dji.midware.data.config.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.CmdIdInterface;

public class CmdIdOsd extends DJICmdSetBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdIdType extends Enum implements CmdIdInterface {
        public static final enum CmdIdType Get9363;
        public static final enum CmdIdType GetFPGA;
        public static final enum CmdIdType GetHdtvPushException;
        public static final enum CmdIdType GetMainCameraBandwidthPercent;
        public static final enum CmdIdType GetMicEnable;
        public static final enum CmdIdType GetMicGain;
        public static final enum CmdIdType GetPushBasebandState;
        public static final enum CmdIdType GetPushChannelStatus;
        public static final enum CmdIdType GetPushCommon;
        public static final enum CmdIdType GetPushConfig;
        public static final enum CmdIdType GetPushDebugInfo;
        public static final enum CmdIdType GetPushDevicesState;
        public static final enum CmdIdType GetPushHome;
        public static final enum CmdIdType GetPushLinkMode;
        public static final enum CmdIdType GetPushMaxMcs;
        public static final enum CmdIdType GetPushMicInfo;
        public static final enum CmdIdType GetPushPowerStatus;
        public static final enum CmdIdType GetPushSDRBarDisturb;
        public static final enum CmdIdType GetPushSDRNfParams;
        public static final enum CmdIdType GetPushSdrConfigInfo;
        public static final enum CmdIdType GetPushSdrLteStatus;
        public static final enum CmdIdType GetPushSdrStatusGroundInfo;
        public static final enum CmdIdType GetPushSdrStatusInfo;
        public static final enum CmdIdType GetPushSdrSweepFrequency;
        public static final enum CmdIdType GetPushSdrUpwardSelectChannel;
        public static final enum CmdIdType GetPushSdrUpwardSweepFrequency;
        public static final enum CmdIdType GetPushSignalQuality;
        public static final enum CmdIdType GetPushSweepFrequency;
        public static final enum CmdIdType GetPushWirelessState;
        public static final enum CmdIdType GetSDRImageTransmissionMode;
        public static final enum CmdIdType GetSDRPushCustomCodeRate;
        public static final enum CmdIdType GetSdrConfig;
        public static final enum CmdIdType GetSdrLBT;
        public static final enum CmdIdType GetSdrUplinkBandwidth;
        public static final enum CmdIdType OsmoCalibration;
        public static final enum CmdIdType OsmoPushCalibration;
        public static final enum CmdIdType Other;
        public static final enum CmdIdType SdrUpBandwidth;
        public static final enum CmdIdType SendRtcmPack;
        public static final enum CmdIdType Set9363;
        public static final enum CmdIdType SetConfig;
        public static final enum CmdIdType SetDebugVideo;
        public static final enum CmdIdType SetFPGA;
        public static final enum CmdIdType SetLED;
        public static final enum CmdIdType SetMainCameraBandwidthPercent;
        public static final enum CmdIdType SetMaxMcs;
        public static final enum CmdIdType SetMicEnable;
        public static final enum CmdIdType SetMicGain;
        public static final enum CmdIdType SetPower;
        public static final enum CmdIdType SetReverseLink;
        public static final enum CmdIdType SetSDRConfigInfo;
        public static final enum CmdIdType SetSDRForceBoost;
        public static final enum CmdIdType SetSDRImageTransmissionMode;
        public static final enum CmdIdType SetSdrAssitantRead;
        public static final enum CmdIdType SetSdrAssitantWrite;
        public static final enum CmdIdType SetSdrLBT;
        public static final enum CmdIdType SetSdrLinkMode;
        public static final enum CmdIdType SetSdrStartLog;
        public static final enum CmdIdType SetSdrStatus;
        public static final enum CmdIdType SetSweepFrequency;
        public static final enum CmdIdType SetUpgradeTip;
        public static final enum CmdIdType SetUsbTransform;
        public static final enum CmdIdType SwitchSetSdrOrLte;
        public static final enum CmdIdType calibrationAmt;
        private Class cls;
        private int data;
        private DataBase dataBase;
        private boolean isBlock;
        private boolean isMix;
        private static CmdIdType[] kdy;
        private static final CmdIdType[] kdz;

        static {
        }

        private CmdIdType(String s, int v, int v1) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, Class class0) {
        }

        private CmdIdType(String s, int v, int v1, boolean z, boolean z1, Class class0) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static CmdIdType find(int v) {
            CmdIdType cmdIdOsd$CmdIdType0 = CmdIdType.Other;
            for(int v1 = 0; true; ++v1) {
                CmdIdType[] arr_cmdIdOsd$CmdIdType = CmdIdType.kdy;
                if(v1 >= arr_cmdIdOsd$CmdIdType.length) {
                    return cmdIdOsd$CmdIdType0;
                }
                if(arr_cmdIdOsd$CmdIdType[v1]._equals(v)) {
                    return CmdIdType.kdy[v1];
                }
            }
            return cmdIdOsd$CmdIdType0;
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
    protected CmdIdInterface[] doO() {
    }
}

