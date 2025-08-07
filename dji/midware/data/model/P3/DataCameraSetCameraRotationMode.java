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

public class DataCameraSetCameraRotationMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RotationAngleType extends Enum {
        public static final enum RotationAngleType Rotate0;
        public static final enum RotationAngleType Rotate180;
        public static final enum RotationAngleType Rotate270;
        public static final enum RotationAngleType Rotate90;
        public static final enum RotationAngleType Unknown;
        private int data;
        private static final RotationAngleType[] kjQ;

        static {
            RotationAngleType.Rotate0 = new RotationAngleType("Rotate0", 0, 0);
            RotationAngleType.Rotate90 = new RotationAngleType("Rotate90", 1, 1);
            RotationAngleType.Rotate180 = new RotationAngleType("Rotate180", 2, 2);
            RotationAngleType.Rotate270 = new RotationAngleType("Rotate270", 3, 3);
            RotationAngleType.Unknown = new RotationAngleType("Unknown", 4, 0xFF);
            RotationAngleType.kjQ = new RotationAngleType[]{RotationAngleType.Rotate0, RotationAngleType.Rotate90, RotationAngleType.Rotate180, RotationAngleType.Rotate270, RotationAngleType.Unknown};
        }

        private RotationAngleType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static RotationAngleType find(int v) {
        }

        public int value() {
        }

        public static RotationAngleType valueOf(String s) {
        }

        public static RotationAngleType[] values() {
        }
    }

    private static DataCameraSetCameraRotationMode kjN;
    private int kjO;
    private RotationAngleType kjP;

    static {
    }

    public DataCameraSetCameraRotationMode Jx(int v) {
        this.kjO = v;
        return this;
    }

    public DataCameraSetCameraRotationMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotationAngleType dataCameraSetCameraRotationMode$RotationAngleType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetCameraRotationMode getInstance() {
        DataCameraSetCameraRotationMode dataCameraSetCameraRotationMode0;
        Class class0 = DataCameraSetCameraRotationMode.class;
        synchronized(class0) {
            if(DataCameraSetCameraRotationMode.kjN == null) {
                DataCameraSetCameraRotationMode.kjN = new DataCameraSetCameraRotationMode();
            }
            dataCameraSetCameraRotationMode0 = DataCameraSetCameraRotationMode.kjN;
        }
        return dataCameraSetCameraRotationMode0;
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
        sendPack0.cmdId = CmdIdType.SetCameraRotationMode.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

