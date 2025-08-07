package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.util.BytesUtil;

public class DataFlycResetParams extends DataBase implements DJIDataSyncListener {
    private String[] indexs;
    private static DataFlycResetParams instance;
    private ParamInfo paramInfo;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        if(this.indexs != null) {
            int v2 = 0;
            for(int v1 = 0; true; ++v1) {
                String[] arr_s = this.indexs;
                if(v1 >= arr_s.length) {
                    break;
                }
                this.paramInfo = DJIFlycParamInfoManager.read(arr_s[v1]);
                v2 += 4;
            }
            this._sendData = new byte[v2];
            int v3 = 0;
            for(int v = 0; true; ++v) {
                String[] arr_s1 = this.indexs;
                if(v >= arr_s1.length) {
                    return;
                }
                this.paramInfo = DJIFlycParamInfoManager.read(arr_s1[v]);
                BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BytesUtil.am(this.paramInfo.hash), this._sendData, v3);
                v3 += 4;
            }
        }
    }

    public static DataFlycResetParams getInstance() {
    }

    public DataFlycResetParams setIndexs(String[] arr_s) {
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
        sendPack0.cmdId = CmdIdType.ResetParamsByHash.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

