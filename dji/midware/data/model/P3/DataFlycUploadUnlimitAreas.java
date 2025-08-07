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

public class DataFlycUploadUnlimitAreas extends DataBase implements DJIDataSyncListener {
    private byte[] data;
    private static DataFlycUploadUnlimitAreas kvZ;
    private int kwa;

    static {
    }

    public DataFlycUploadUnlimitAreas MU(int v) {
        this.kwa = v;
        return this;
    }

    public DataFlycUploadUnlimitAreas Sssssssss(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[0x85];
        if(this.data == null) {
            this._sendData[0] = 0;
        }
        else {
            this._sendData[0] = (byte)this.data.length;
            for(int v = 0; true; ++v) {
                byte[] arr_b = this.data;
                if(v >= arr_b.length || v >= 0x80) {
                    break;
                }
                this._sendData[v + 5] = v < arr_b.length ? this.data[v] : 0;
            }
        }
        this._sendData[1] = (byte)this.kwa;
    }

    public static DataFlycUploadUnlimitAreas getInstance() {
    }

    public int getResult() {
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
        sendPack0.cmdId = CmdIdType.UploadUnlimitAreas.value();
        sendPack0.iYL = 3000;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

