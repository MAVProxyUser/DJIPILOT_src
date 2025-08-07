package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferFileType;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferProtocolType;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferVerifyType;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;

public class DataCommonTransferFileRequest extends DataCommonTransferFile {
    private int kpF;
    private byte[] kpG;
    private CommonTransferFileType kpH;
    private byte[] kpI;

    private DataCommonTransferFileRequest(TransferCmdType iTransferFileObject$TransferCmdType0) {
    }

    public DataCommonTransferFileRequest LI(int v) {
    }

    public DataCommonTransferFileRequest QQOOOOO(byte[] arr_b) {
    }

    public DataCommonTransferFileRequest Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonTransferFileType iTransferFileObject$CommonTransferFileType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dsC() {
    }

    public int dsD() {
    }

    public CommonTransferVerifyType dsE() {
        return this._recData == null ? CommonTransferVerifyType.OTHER : CommonTransferVerifyType.find(this._recData[4]);
    }

    public CommonTransferProtocolType dsF() {
    }

    public static DataCommonTransferFileRequest newInstance(DeviceType deviceType0) {
        return DataCommonTransferFileRequest.newInstance(deviceType0, 0);
    }

    public static DataCommonTransferFileRequest newInstance(DeviceType deviceType0, int v) {
    }

    public DataCommonTransferFileRequest xV(String s) {
    }
}

