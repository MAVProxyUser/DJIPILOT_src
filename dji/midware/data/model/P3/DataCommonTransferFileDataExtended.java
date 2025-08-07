package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;

public class DataCommonTransferFileDataExtended extends DataCommonTransferFile {
    private byte[] kpB;
    private static DataCommonTransferFileDataExtended kpC;
    private int mSequence;

    protected DataCommonTransferFileDataExtended(TransferCmdType iTransferFileObject$TransferCmdType0) {
    }

    public DataCommonTransferFileDataExtended LF(int v) {
        this.mSequence = v;
        return this;
    }

    public DataCommonTransferFileDataExtended QQOOOOOOO(byte[] arr_b) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCommonTransferFileDataExtended getInstance() {
        DataCommonTransferFileDataExtended dataCommonTransferFileDataExtended0;
        Class class0 = DataCommonTransferFileDataExtended.class;
        synchronized(class0) {
            if(DataCommonTransferFileDataExtended.kpC == null) {
                DataCommonTransferFileDataExtended.kpC = new DataCommonTransferFileDataExtended(TransferCmdType.DATA_EXTENDED);
            }
            dataCommonTransferFileDataExtended0 = DataCommonTransferFileDataExtended.kpC;
        }
        return dataCommonTransferFileDataExtended0;
    }

    public int getSequence() {
    }

    public static DataCommonTransferFileDataExtended newInstance(DeviceType deviceType0) {
    }

    public static DataCommonTransferFileDataExtended newInstance(DeviceType deviceType0, int v) {
    }

    public int start() {
    }
}

