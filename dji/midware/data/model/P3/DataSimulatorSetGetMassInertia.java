package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSimulatorSetGetMassInertia extends DataBase implements DJIDataSyncListener {
    private static DataSimulatorSetGetMassInertia instance;
    private int mFlag;
    private float mInertiaX;
    private float mInertiaY;
    private float mInertiaZ;
    private float mMass;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataSimulatorSetGetMassInertia getInstance() {
    }

    public DataSimulatorSetGetMassInertia setAckFlag(boolean z) {
    }

    public DataSimulatorSetGetMassInertia setInertiaX(float f) {
    }

    public DataSimulatorSetGetMassInertia setInertiaY(float f) {
        this.mInertiaY = f;
        return this;
    }

    public DataSimulatorSetGetMassInertia setInertiaZ(float f) {
    }

    public DataSimulatorSetGetMassInertia setMass(float f) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

