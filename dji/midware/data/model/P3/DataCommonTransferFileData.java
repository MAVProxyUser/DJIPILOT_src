package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.packages.P3.Pack;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;
import java.util.List;

public class DataCommonTransferFileData extends DataCommonTransferFile {
    private static DataCommonTransferFileData kpA;
    protected byte[] kpB;
    protected int mSequence;

    private DataCommonTransferFileData(TransferCmdType iTransferFileObject$TransferCmdType0) {
        super(iTransferFileObject$TransferCmdType0);
        this.mSequence = 0;
    }

    public DataCommonTransferFileData LE(int v) {
    }

    public DataCommonTransferFileData QQOOOOOOOO(byte[] arr_b) {
        this.kpB = arr_b;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsA() {
    }

    public List dsB() {
    }

    public int dsz() {
    }

    public static DataCommonTransferFileData getInstance() {
    }

    public int getSequence() {
        return this.mSequence;
    }

    public static DataCommonTransferFileData newInstance(DeviceType deviceType0) {
    }

    public static DataCommonTransferFileData newInstance(DeviceType deviceType0, int v) {
        DataCommonTransferFileData dataCommonTransferFileData0 = new DataCommonTransferFileData(TransferCmdType.DATA);
        dataCommonTransferFileData0.Wwwwwwwwwwwwwwwwwww(deviceType0).LD(v);
        return dataCommonTransferFileData0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    public int start() {
    }
}

