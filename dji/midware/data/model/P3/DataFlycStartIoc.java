package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycStartIoc extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class IOCType extends Enum {
        private static final IOCType[] $VALUES;
        public static final enum IOCType Cinematic;
        public static final enum IOCType IOCTripod;
        public static final enum IOCType IOCTypeCourseLock;
        public static final enum IOCType IOCTypeHomeLock;
        public static final enum IOCType IOCTypeHomeLockA2;
        public static final enum IOCType IOCTypeOther;
        private int data;

        static {
        }

        private IOCType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static IOCType find(int v) {
            IOCType dataFlycStartIoc$IOCType0 = IOCType.IOCTypeOther;
            for(int v1 = 0; v1 < IOCType.values().length; ++v1) {
                if(IOCType.values()[v1]._equals(v)) {
                    return IOCType.values()[v1];
                }
            }
            return dataFlycStartIoc$IOCType0;
        }

        public int value() {
        }

        public static IOCType valueOf(String s) {
        }

        public static IOCType[] values() {
            return (IOCType[])IOCType.$VALUES.clone();
        }
    }

    private static DataFlycStartIoc instance;
    private IOCType mIocType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.mIocType.value();
    }

    public static DataFlycStartIoc getInstance() {
    }

    public int getResult() {
    }

    public DataFlycStartIoc setMode(IOCType dataFlycStartIoc$IOCType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.FLYC.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.FLYC.value();
        sendPack0.cmdId = CmdIdType.StartIoc.value();
        sendPack0.iYL = 3000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

