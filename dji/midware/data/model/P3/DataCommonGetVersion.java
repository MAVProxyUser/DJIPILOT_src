package dji.midware.data.model.P3;

import android.util.SparseArray;
import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCommonGetVersion extends DataBase implements DJIDataSyncListener {
    public static class DJIVersionInfo {
        public boolean isProduction;
        public boolean isSupportSafeUpgrade;

    }

    private DeviceType deviceType;
    private boolean isClearCameraLose;
    private int modelId;
    private static final SparseArray versionList;

    static {
    }

    public DataCommonGetVersion() {
        super(true);
        this.isClearCameraLose = true;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public byte[] getCacheData() {
    }

    public DeviceType getDeviceType() {
    }

    public int getFirmByte(int v) {
    }

    public String getFirmVer(String s) {
    }

    public String getFirmVerSimple(String s) {
    }

    public String getHardwareVer() {
    }

    public DJIVersionInfo getInfo() {
    }

    private int getKey() {
        return this.deviceType.value() * 100 + this.modelId;
    }

    public String getLoader(String s) {
    }

    public int getLoaderByte(int v) {
    }

    public String getLoaderSimple(String s) {
    }

    public int getModelId() {
    }

    public DeviceType getWhoamI() {
        Pack pack0 = (Pack)DataCommonGetVersion.versionList.get(this.getKey());
        return pack0 == null ? DeviceType.OTHER : DeviceType.find(pack0.senderType);
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void onRecvPackSeted(RecvPack recvPack0) {
    }

    public void setClearCameraLose(boolean z) {
    }

    public DataCommonGetVersion setDeviceModel(int v) {
        this.modelId = v;
        return this;
    }

    public DataCommonGetVersion setDeviceType(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public void start(DJIDataCallBack dJIDataCallBack0, int v, int v1) {
        int v2 = this.getKey();
        if(DataCommonGetVersion.versionList.get(v2) != null) {
            int v3 = this.getKey();
            byte[] arr_b = ((RecvPack)DataCommonGetVersion.versionList.get(v3)).data;
            if(arr_b != null) {
                this._recData = arr_b;
                dJIDataCallBack0.onSuccess(this);
                return;
            }
        }
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverId = this.modelId;
        sendPack0.receiverType = this.deviceType.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.GetVersion.value();
        sendPack0.iYL = v;
        sendPack0.repeatTimes = v1;
        this.start(sendPack0, dJIDataCallBack0);
    }

    public void startForce(DJIDataCallBack dJIDataCallBack0) {
    }

    public void startForce(DJIDataCallBack dJIDataCallBack0, int v, int v1, boolean z) {
        if(!z && DataCommonGetVersion.versionList.get(this.getKey()) != null) {
            byte[] arr_b = ((RecvPack)DataCommonGetVersion.versionList.get(this.getKey())).data;
            if(arr_b != null) {
                this._recData = arr_b;
                dJIDataCallBack0.onSuccess(this);
                return;
            }
        }
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverId = this.modelId;
        sendPack0.receiverType = this.deviceType.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.GetVersion.value();
        sendPack0.iYL = v;
        sendPack0.repeatTimes = v1;
        this.start(sendPack0, dJIDataCallBack0);
    }
}

