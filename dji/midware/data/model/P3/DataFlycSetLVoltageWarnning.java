package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetLVoltageWarnning extends DataBase implements DJIDataSyncListener {
    private static DataFlycSetLVoltageWarnning kvw;
    private boolean kvx;
    private WarnningLevel level;
    private int value;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[3];
        this._sendData[0] = (byte)this.level.value();
        this._sendData[1] = (byte)this.value;
        this._sendData[2] = (byte)this.kvx;
    }

    public static DataFlycSetLVoltageWarnning getInstance() {
        DataFlycSetLVoltageWarnning dataFlycSetLVoltageWarnning0;
        Class class0 = DataFlycSetLVoltageWarnning.class;
        synchronized(class0) {
            if(DataFlycSetLVoltageWarnning.kvw == null) {
                DataFlycSetLVoltageWarnning.kvw = new DataFlycSetLVoltageWarnning();
            }
            dataFlycSetLVoltageWarnning0 = DataFlycSetLVoltageWarnning.kvw;
        }
        return dataFlycSetLVoltageWarnning0;
    }

    public void setValue(int v) {
        this.value = v;
    }

    public void setWarnningLevel(WarnningLevel dataFlycGetVoltageWarnning$WarnningLevel0) {
    }

    public void sq(boolean z) {
    }

    public void sr(boolean z) {
        this.kvx = z;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

