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
import dji.midware.util.BytesUtil;

public class DataCameraVideoControl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ControlType extends Enum {
        private static final ControlType[] $VALUES;
        public static final enum ControlType FastForword;
        public static final enum ControlType FastReverse;
        public static final enum ControlType OTHER;
        public static final enum ControlType Pause;
        public static final enum ControlType Start;
        public static final enum ControlType StepTo;
        public static final enum ControlType Stop;
        private int data;

        static {
        }

        private ControlType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ControlType find(int v) {
        }

        public int value() {
        }

        public static ControlType valueOf(String s) {
        }

        public static ControlType[] values() {
        }
    }

    private static DataCameraVideoControl instance;
    private int progress;
    private ControlType type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[5];
        this._sendData[0] = (byte)this.type.value();
        BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.getBytes(this.progress), this._sendData, 1);
    }

    public static DataCameraVideoControl getInstance() {
    }

    public DataCameraVideoControl setControlType(ControlType dataCameraVideoControl$ControlType0) {
    }

    public DataCameraVideoControl setProgress(int v) {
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
        sendPack0.cmdId = CmdIdType.VideoControl.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

