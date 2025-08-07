package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdPayloadSDK.CmdIdType;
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
import java.util.Calendar;

public class DataPayloadSetDate extends DataBase implements DJIDataSyncListener {
    private static DataPayloadSetDate kAO;
    private int receiverType;

    static {
    }

    public DataPayloadSetDate OM(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        Calendar calendar0 = Calendar.getInstance();
        this._sendData = new byte[7];
        byte[] arr_b = BytesUtil.Rr(calendar0.get(1));
        this._sendData[0] = arr_b[0];
        this._sendData[1] = arr_b[1];
        byte[] arr_b1 = this._sendData;
        arr_b1[2] = (byte)(calendar0.get(2) + 1);
        byte[] arr_b2 = this._sendData;
        arr_b2[3] = (byte)calendar0.get(5);
        byte[] arr_b3 = this._sendData;
        arr_b3[4] = (byte)calendar0.get(11);
        byte[] arr_b4 = this._sendData;
        arr_b4[5] = (byte)calendar0.get(12);
        byte[] arr_b5 = this._sendData;
        arr_b5[6] = (byte)calendar0.get(13);
    }

    public static DataPayloadSetDate getInstance() {
        DataPayloadSetDate dataPayloadSetDate0;
        Class class0 = DataPayloadSetDate.class;
        synchronized(class0) {
            if(DataPayloadSetDate.kAO == null) {
                DataPayloadSetDate.kAO = new DataPayloadSetDate();
            }
            dataPayloadSetDate0 = DataPayloadSetDate.kAO;
        }
        return dataPayloadSetDate0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.receiverType;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.PayloadSDK.value();
        sendPack0.cmdId = CmdIdType.syncDateofAppToPayload.value();
        sendPack0.repeatTimes = 3;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

