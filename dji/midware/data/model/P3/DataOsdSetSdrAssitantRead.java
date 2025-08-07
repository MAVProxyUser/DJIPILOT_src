package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdOsd.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetSdrAssitantRead extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SdrCpuType extends Enum {
        public static final enum SdrCpuType AP;
        public static final enum SdrCpuType CP_A7;
        public static final enum SdrCpuType CP_X1643;
        public static final enum SdrCpuType CP_XC4210;
        public static final enum SdrCpuType OTHER;
        private int data;
        private static final SdrCpuType[] kAi;

        static {
        }

        private SdrCpuType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SdrCpuType find(int v) {
        }

        public int value() {
        }

        public static SdrCpuType valueOf(String s) {
        }

        public static SdrCpuType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SdrDataType extends Enum {
        public static final enum SdrDataType Byte_Data;
        public static final enum SdrDataType Int_Data;
        public static final enum SdrDataType OTHER;
        public static final enum SdrDataType Short_Data;
        private int data;
        private static final SdrDataType[] kAj;

        static {
        }

        private SdrDataType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SdrDataType find(int v) {
        }

        public int value() {
        }

        public static SdrDataType valueOf(String s) {
        }

        public static SdrDataType[] values() {
            return (SdrDataType[])SdrDataType.kAj.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SdrDeviceType extends Enum {
        public static final enum SdrDeviceType Ground;
        public static final enum SdrDeviceType OTHER;
        public static final enum SdrDeviceType Sky;
        private int data;
        private static final SdrDeviceType[] kAk;

        static {
        }

        private SdrDeviceType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static SdrDeviceType find(int v) {
        }

        public int value() {
        }

        public static SdrDeviceType valueOf(String s) {
        }

        public static SdrDeviceType[] values() {
        }
    }

    private int address;
    private static DataOsdSetSdrAssitantRead kAe;
    private SdrDeviceType kAf;
    private SdrCpuType kAg;
    private SdrDataType kAh;

    static {
    }

    public DataOsdSetSdrAssitantRead OD(int v) {
        this.address = v;
        return this;
    }

    public DataOsdSetSdrAssitantRead Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrCpuType dataOsdSetSdrAssitantRead$SdrCpuType0) {
        this.kAg = dataOsdSetSdrAssitantRead$SdrCpuType0;
        return this;
    }

    public DataOsdSetSdrAssitantRead Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDataType dataOsdSetSdrAssitantRead$SdrDataType0) {
        this.kAh = dataOsdSetSdrAssitantRead$SdrDataType0;
        return this;
    }

    public DataOsdSetSdrAssitantRead Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0) {
        this.kAf = dataOsdSetSdrAssitantRead$SdrDeviceType0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public short dvU() {
    }

    public static DataOsdSetSdrAssitantRead getInstance() {
    }

    public int getIntValue() {
        return (int)(((Integer)this.get(0, 4, Integer.class)));
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.kAf == SdrDeviceType.Sky ? DeviceType.OFDM.value() : DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.OSD.value();
        sendPack0.cmdId = CmdIdType.SetSdrAssitantRead.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

