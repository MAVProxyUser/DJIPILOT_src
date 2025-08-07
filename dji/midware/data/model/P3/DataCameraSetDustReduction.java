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

public class DataCameraSetDustReduction extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State ENTER;
        public static final enum State EXIT;
        public static final enum State START;
        private static final State[] kko;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private static DataCameraSetDustReduction kkn;
    private int state;

    static {
    }

    public DataCameraSetDustReduction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State dataCameraSetDustReduction$State0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetDustReduction getInstance() {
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
        sendPack0.cmdId = CmdIdType.SetDustReductionState.value();
        sendPack0.doPack();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

