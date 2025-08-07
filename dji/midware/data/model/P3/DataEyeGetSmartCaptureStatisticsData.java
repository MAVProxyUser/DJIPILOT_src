package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdEYE.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataEyeGetSmartCaptureStatisticsData extends DataBase implements DJIDataSyncListener {
    public static class StatisticsData {
        public int interval;
        public int number;

        public StatisticsData(int v, int v1) {
            this.interval = v;
            this.number = v1;
        }
    }

    private static DataEyeGetSmartCaptureStatisticsData instance;
    private int type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetSmartCaptureStatisticsData getInstance() {
    }

    public int getNumberOfStatisticsData() {
    }

    public StatisticsData[] getStatisticsData() {
    }

    public long getTimeStamp() {
    }

    public DataEyeGetSmartCaptureStatisticsData setCmdTyp(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.SINGLE.value();
        sendPack0.receiverId = 7;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.EYE.value();
        sendPack0.cmdId = CmdIdType.GetSmartCaptureStatisticsData.value();
        this.start(sendPack0, dJIDataCallBack0);
    }
}

