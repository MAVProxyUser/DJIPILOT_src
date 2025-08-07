package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetShutterSpeed extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        public static final enum TYPE AUTO;
        public static final enum TYPE Manual;
        public static final enum TYPE OTHER;
        private int data;
        private static final TYPE[] kmV;

        static {
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
            TYPE dataCameraSetShutterSpeed$TYPE0 = TYPE.OTHER;
            for(int v1 = 0; v1 < TYPE.values().length; ++v1) {
                if(TYPE.values()[v1]._equals(v)) {
                    return TYPE.values()[v1];
                }
            }
            return dataCameraSetShutterSpeed$TYPE0;
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
            return (TYPE)Enum.valueOf(TYPE.class, s);
        }

        public static TYPE[] values() {
        }
    }

    private static DataCameraSetShutterSpeed kmP;
    private TYPE kmQ;
    private int kmR;
    private int kmS;
    private int kmT;

    static {
    }

    public DataCameraSetShutterSpeed Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1) {
        this.kmQ = TYPE.Manual;
        this.kmR = z;
        this.kmS = v;
        this.kmT = v1;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataCameraSetShutterSpeed dqM() {
    }

    public static DataCameraSetShutterSpeed getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.CAMERA.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.CAMERA.value();
        sendPack0.cmdId = CmdIdType.SetShutterSpeed.value();
        this.start(sendPack0, dJIDataCallBack0);
    }

    class dji.midware.data.model.P3.DataCameraSetShutterSpeed.1 {
        static final int[] kmU;

        static {
        }
    }

}

