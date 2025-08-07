package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcVibratingMotorCtrl extends DataBase implements DJIDataSyncListener {
    public @interface RcVibratingMotorCmd {
        public static final int MOTOR_SHOCKING_ONE_SHOT;

    }

    int kDO;

    public DataRcVibratingMotorCtrl Pu(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
        this._sendData = new byte[1];
        this._sendData[0] = (byte)this.kDO;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

