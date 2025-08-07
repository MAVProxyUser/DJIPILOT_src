package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdCommon.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.List;

public class DataCommonGetPushLogExportProgress extends DataBase implements DJIDataSyncListener {
    static class Holder {
        private static DataCommonGetPushLogExportProgress INSTANCE;

        static {
            Holder.INSTANCE = new DataCommonGetPushLogExportProgress(null);
        }

        static DataCommonGetPushLogExportProgress access$000() {
        }
    }

    public static class SingleFtpZipStatus {
        public int doingPct;
        public String infoIdx;
        public String listId;
        public String logTag;
        public String moduleId;

    }

    private DataCommonGetPushLogExportProgress() {
    }

    DataCommonGetPushLogExportProgress(dji.midware.data.model.P3.DataCommonGetPushLogExportProgress.1 dataCommonGetPushLogExportProgress$10) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[]{1};
    }

    public int getDoneCnt() {
        return (int)(((Integer)this.get(35, 1, Integer.class)));
    }

    public static DataCommonGetPushLogExportProgress getInstance() {
        return Holder.access$000();
    }

    public String getLogDir() {
    }

    public int getLogNums() {
    }

    public int getMsgVer() {
        return (int)(((Integer)this.get(0, 1, Integer.class)));
    }

    private int getReceiverIdValue() {
        return this.pack == null ? 0 : this.pack.receiverId;
    }

    private int getReceiverTypeValue() {
    }

    public int getSenderIdValue() {
    }

    public int getSenderTypeValue() {
    }

    private int getSeqs() {
    }

    public List getSingleFtpZipStatus() {
    }

    public int getStartCnt() {
    }

    public int getTotalPct() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = this.getReceiverTypeValue();
        sendPack0.senderId = this.getReceiverIdValue();
        sendPack0.receiverType = this.getSenderTypeValue();
        sendPack0.receiverId = this.getSenderIdValue();
        sendPack0.cmdType = CMDTYPE.ACK.value();
        sendPack0.isNeedAck = NEEDACK.NO.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.seq = this.getSeqs();
        sendPack0.cmdSet = CmdSet.COMMON.value();
        sendPack0.cmdId = CmdIdType.GetPushLogExportProgress.value();
        this.start(sendPack0, dJIDataCallBack0);
    }

    class dji.midware.data.model.P3.DataCommonGetPushLogExportProgress.1 {
    }

}

