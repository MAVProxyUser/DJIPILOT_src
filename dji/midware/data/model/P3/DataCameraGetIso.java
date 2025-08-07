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

public class DataCameraGetIso extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        private static final TYPE[] $VALUES;
        public static final enum TYPE AUTO;
        public static final enum TYPE AUTOHIGH;
        public static final enum TYPE ISO100;
        public static final enum TYPE ISO12800;
        public static final enum TYPE ISO1600;
        public static final enum TYPE ISO200;
        public static final enum TYPE ISO25600;
        public static final enum TYPE ISO3200;
        public static final enum TYPE ISO400;
        public static final enum TYPE ISO50;
        public static final enum TYPE ISO6400;
        public static final enum TYPE ISO800;
        public static final enum TYPE LOCK;
        public static final enum TYPE OTHER;
        private int data;

        static {
            TYPE.AUTO = new TYPE("AUTO", 0, 0);
            TYPE.AUTOHIGH = new TYPE("AUTOHIGH", 1, 1);
            TYPE.ISO50 = new TYPE("ISO50", 2, 2);
            TYPE.ISO100 = new TYPE("ISO100", 3, 3);
            TYPE.ISO200 = new TYPE("ISO200", 4, 4);
            TYPE.ISO400 = new TYPE("ISO400", 5, 5);
            TYPE.ISO800 = new TYPE("ISO800", 6, 6);
            TYPE.ISO1600 = new TYPE("ISO1600", 7, 7);
            TYPE.ISO3200 = new TYPE("ISO3200", 8, 8);
            TYPE.ISO6400 = new TYPE("ISO6400", 9, 9);
            TYPE.ISO12800 = new TYPE("ISO12800", 10, 10);
            TYPE.ISO25600 = new TYPE("ISO25600", 11, 11);
            TYPE.LOCK = new TYPE("LOCK", 12, 0xFF);
            TYPE.OTHER = new TYPE("OTHER", 13, 100);
            TYPE.$VALUES = new TYPE[]{TYPE.AUTO, TYPE.AUTOHIGH, TYPE.ISO50, TYPE.ISO100, TYPE.ISO200, TYPE.ISO400, TYPE.ISO800, TYPE.ISO1600, TYPE.ISO3200, TYPE.ISO6400, TYPE.ISO12800, TYPE.ISO25600, TYPE.LOCK, TYPE.OTHER};
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
            return (TYPE)Enum.valueOf(TYPE.class, s);
        }

        public static TYPE[] values() {
        }
    }

    private static DataCameraGetIso instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetIso getInstance() {
        DataCameraGetIso dataCameraGetIso0;
        Class class0 = DataCameraGetIso.class;
        synchronized(class0) {
            if(DataCameraGetIso.instance == null) {
                DataCameraGetIso.instance = new DataCameraGetIso();
            }
            dataCameraGetIso0 = DataCameraGetIso.instance;
        }
        return dataCameraGetIso0;
    }

    public TYPE getType() {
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
        sendPack0.cmdId = CmdIdType.GetIso.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

