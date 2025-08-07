package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferVerifyType;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;

public class DataCommonTransferFileVerify extends DataCommonTransferFile {
    private CommonTransferVerifyType kpJ;
    private byte[] kpK;

    protected DataCommonTransferFileVerify(TransferCmdType iTransferFileObject$TransferCmdType0) {
        super(iTransferFileObject$TransferCmdType0);
        this.kpJ = CommonTransferVerifyType.OTHER;
    }

    public DataCommonTransferFileVerify QQOOOO(byte[] arr_b) {
    }

    public DataCommonTransferFileVerify Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonTransferVerifyType iTransferFileObject$CommonTransferVerifyType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getIndex() {
    }

    public static DataCommonTransferFileVerify newInstance(DeviceType deviceType0) {
    }

    public static DataCommonTransferFileVerify newInstance(DeviceType deviceType0, int v) {
    }

    @Override  // dji.midware.data.model.P3.DataCommonTransferFile
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    class dji.midware.data.model.P3.DataCommonTransferFileVerify.1 {
        static final int[] jma;

        static {
        }
    }

}

