package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdDm368.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm368SetGParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CmdId extends Enum {
        public static final enum CmdId AndroidPhoneCharge;
        public static final enum CmdId DisableUpgradeSound;
        public static final enum CmdId OTHER;
        public static final enum CmdId Set720PFps;
        public static final enum CmdId SetHDMIFormat;
        public static final enum CmdId SetOsdBottom;
        public static final enum CmdId SetOsdLeft;
        public static final enum CmdId SetOsdRight;
        public static final enum CmdId SetOsdTop;
        public static final enum CmdId SetOutputDevice;
        public static final enum CmdId SetOutputEnable;
        public static final enum CmdId SetOutputLoc;
        public static final enum CmdId SetOutputMode;
        public static final enum CmdId SetSDIFormat;
        public static final enum CmdId ShowDouble;
        public static final enum CmdId ShowOsd;
        public static final enum CmdId ShowUnit;
        private int data;
        private static final CmdId[] kqr;

        static {
        }

        private CmdId(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CmdId find(int v) {
        }

        public int value() {
        }

        public static CmdId valueOf(String s) {
        }

        public static CmdId[] values() {
            return (CmdId[])CmdId.kqr.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PhoneChargeConfig extends Enum {
        public static final enum PhoneChargeConfig HIGH_CURRENT;
        public static final enum PhoneChargeConfig OTHER;
        public static final enum PhoneChargeConfig SMALL_CURRENT;
        private int data;
        private static final PhoneChargeConfig[] kqs;

        static {
        }

        private PhoneChargeConfig(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static PhoneChargeConfig find(int v) {
            PhoneChargeConfig dataDm368SetGParams$PhoneChargeConfig0 = PhoneChargeConfig.OTHER;
            for(int v1 = 0; v1 < PhoneChargeConfig.values().length; ++v1) {
                if(PhoneChargeConfig.values()[v1]._equals(v)) {
                    return PhoneChargeConfig.values()[v1];
                }
            }
            return dataDm368SetGParams$PhoneChargeConfig0;
        }

        public int value() {
        }

        public static PhoneChargeConfig valueOf(String s) {
        }

        public static PhoneChargeConfig[] values() {
        }
    }

    private CmdId cmdId;
    private int value;

    public DataDm368SetGParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdId dataDm368SetGParams$CmdId0, int v) {
        this.cmdId = dataDm368SetGParams$CmdId0;
        this.value = v;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.DM368_G.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.DM368.value();
        sendPack0.cmdId = CmdIdType.SetGParams.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

