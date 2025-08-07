package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;
import dji.midware.util.BytesUtil;

public class DataCommonTransferFileRealTimeData extends DataCommonTransferFile {
    protected int djn;
    protected byte[] kpB;
    private static DataCommonTransferFileRealTimeData kpD;
    protected int kpE;
    protected int mSequence;

    private DataCommonTransferFileRealTimeData(TransferCmdType iTransferFileObject$TransferCmdType0) {
    }

    public DataCommonTransferFileRealTimeData LG(int v) {
    }

    public DataCommonTransferFileRealTimeData LH(int v) {
        this.djn = v;
        return this;
    }

    public DataCommonTransferFileRealTimeData QQOOOOOO(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsA() {
        return this._recData == null ? -1 : BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this._recData, 0, 4);
    }

    public int dsz() {
    }

    public DataCommonTransferFileRealTimeData ej(Boolean boolean0) {
    }

    public static DataCommonTransferFileRealTimeData getInstance() {
        DataCommonTransferFileRealTimeData dataCommonTransferFileRealTimeData0;
        Class class0 = DataCommonTransferFileRealTimeData.class;
        synchronized(class0) {
            if(DataCommonTransferFileRealTimeData.kpD == null) {
                DataCommonTransferFileRealTimeData.kpD = new DataCommonTransferFileRealTimeData(TransferCmdType.REAL_TIME_DATA);
            }
            dataCommonTransferFileRealTimeData0 = DataCommonTransferFileRealTimeData.kpD;
        }
        return dataCommonTransferFileRealTimeData0;
    }

    public static DataCommonTransferFileRealTimeData newInstance(DeviceType deviceType0, int v) {
    }

    public void start() {
    }
}

