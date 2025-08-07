package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdRc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.RcDataSyncListener;

public class DataRcGetPushDataSync extends DataBase implements RcDataSyncListener {
    static class Holder {
        public static final DataRcGetPushDataSync INSTANCE;

        static {
            Holder.INSTANCE = new DataRcGetPushDataSync();
        }
    }

    private static final int CUSTOM_DATA;
    private static final int DATA_SYNC_VERSION;
    private static final int SDK_KEY;

    @Override  // dji.midware.interfaces.RcDataSyncListener
    public void ack(Pack pack0) {
    }

    private void distribute(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int getCmdType() {
    }

    public static DataRcGetPushDataSync getInstance() {
    }

    private int getVersion() {
        return this.mapData(0, 1);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    private int mapData(int v, int v1) {
    }

    @Override  // dji.midware.interfaces.RcDataSyncListener
    public void send(DJIDataCallBack dJIDataCallBack0, byte[] arr_b) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.OFDM.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.RC.value();
        sendPack0.cmdId = CmdIdType.GetPushDataSync.value();
        sendPack0.iYL = 1000;
        this._sendData = arr_b;
        this.start(sendPack0, dJIDataCallBack0);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }
}

