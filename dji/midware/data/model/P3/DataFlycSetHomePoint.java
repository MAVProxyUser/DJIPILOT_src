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

public class DataFlycSetHomePoint extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HOMETYPE extends Enum {
        public static final enum HOMETYPE AIRCRAFT;
        public static final enum HOMETYPE APP;
        public static final enum HOMETYPE FOLLOW;
        public static final enum HOMETYPE RC;
        private static final HOMETYPE[] kuX;
        private byte mValue;

        static {
        }

        private HOMETYPE(String s, int v, byte b) {
        }

        public boolean belongs(byte b) {
        }

        public static HOMETYPE ofValue(byte b) {
        }

        public byte value() {
        }

        public static HOMETYPE valueOf(String s) {
        }

        public static HOMETYPE[] values() {
        }
    }

    private byte kiB;
    private HOMETYPE kiy;
    private double krh;
    private double kri;
    private static DataFlycSetHomePoint kuW;

    static {
    }

    public DataFlycSetHomePoint Il(double f, double f1) {
    }

    public DataFlycSetHomePoint Wwwwwwwwwwwwww(byte b) {
    }

    public DataFlycSetHomePoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HOMETYPE dataFlycSetHomePoint$HOMETYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycSetHomePoint getInstance() {
        DataFlycSetHomePoint dataFlycSetHomePoint0;
        Class class0 = DataFlycSetHomePoint.class;
        synchronized(class0) {
            if(DataFlycSetHomePoint.kuW == null) {
                DataFlycSetHomePoint.kuW = new DataFlycSetHomePoint();
            }
            dataFlycSetHomePoint0 = DataFlycSetHomePoint.kuW;
        }
        return dataFlycSetHomePoint0;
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
        sendPack0.cmdId = CmdIdType.SetHomePoint.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

