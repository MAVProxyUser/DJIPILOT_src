package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.transfer.base.ITransferFileObject.TransferCmdType;

public abstract class DataCommonTransferFile extends DataBase implements DJIDataSyncListener {
    protected final String TAG;
    protected final TransferCmdType kpz;
    protected int mReceiveId;
    protected DeviceType mReceiveType;

    protected DataCommonTransferFile(TransferCmdType iTransferFileObject$TransferCmdType0) {
    }

    public DataCommonTransferFile LD(int v) {
    }

    public DataCommonTransferFile Wwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

