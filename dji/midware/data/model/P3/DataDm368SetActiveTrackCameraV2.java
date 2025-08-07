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
import dji.midware.liveview.DataStreamSource;
import java.util.List;

public class DataDm368SetActiveTrackCameraV2 extends DataBase implements DJIDataSyncListener {
    static class TrackStream {
        private int kqn;
        private DataStreamSource kqo;

        public TrackStream(int v, DataStreamSource dataStreamSource0) {
            this.kqn = v;
            this.kqo = dataStreamSource0;
        }

        public TrackStream(DataStreamSource dataStreamSource0) {
            this(0, dataStreamSource0);
        }

        public int dsY() {
        }

        public DataStreamSource dsZ() {
            return this.kqo;
        }

        public byte[] dta() {
            byte[] arr_b = new byte[this.getDataLen()];
            System.arraycopy(this.kqo.dta(), 0, arr_b, 0, 4);
            arr_b[4] = (byte)this.kqn;
            return arr_b;
        }

        public int getDataLen() {
        }
    }

    private List kqm;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DataStreamSource dataStreamSource0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int dsX() {
    }

    private int getDataLen() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.DM368.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.DM368.value();
        sendPack0.cmdId = CmdIdType.SetActiveTrackCameraV2.value();
        sendPack0.data = this.getSendData();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

