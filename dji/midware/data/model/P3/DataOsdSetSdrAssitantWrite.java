package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdOsd.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetSdrAssitantWrite extends DataBase implements DJIDataSyncListener {
    private int address;
    private SdrDeviceType kAf;
    private SdrCpuType kAg;
    private SdrDataType kAh;
    private static DataOsdSetSdrAssitantWrite kAl;
    private int kAm;
    private boolean kAn;
    private boolean kAo;

    static {
    }

    public DataOsdSetSdrAssitantWrite OE(int v) {
    }

    public DataOsdSetSdrAssitantWrite OF(int v) {
        this.kAm = v;
        return this;
    }

    public DataOsdSetSdrAssitantWrite Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrCpuType dataOsdSetSdrAssitantRead$SdrCpuType0) {
    }

    public DataOsdSetSdrAssitantWrite Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDataType dataOsdSetSdrAssitantRead$SdrDataType0) {
    }

    public DataOsdSetSdrAssitantWrite Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrDeviceType dataOsdSetSdrAssitantRead$SdrDeviceType0) {
        this.kAf = dataOsdSetSdrAssitantRead$SdrDeviceType0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataOsdSetSdrAssitantWrite dvV() {
    }

    public DataOsdSetSdrAssitantWrite dvW() {
    }

    public DataOsdSetSdrAssitantWrite dvX() {
    }

    private void dvY() {
        this.kAn = false;
        this.kAo = false;
    }

    public static DataOsdSetSdrAssitantWrite getInstance() {
    }

    public int getResult() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = this.kAf == SdrDeviceType.Sky ? DeviceType.OFDM.value() : DeviceType.OSD.value();
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.OSD.value();
        sendPack0.cmdId = CmdIdType.SetSdrAssitantWrite.value();
        this.start(sendPack0, dJIDataCallBack0);
        this.dvY();
    }
}

