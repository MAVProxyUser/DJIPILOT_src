package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycHotPointResetParams extends DataBase implements DJIDataSyncListener {
    private float angleSpeed;
    private static DataFlycHotPointResetParams instance;
    private ROTATION_DIR rotationDir;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycHotPointResetParams getInstance() {
    }

    public int getResult() {
    }

    public DataFlycHotPointResetParams setRotationDir(ROTATION_DIR dataFlycStartHotPointMissionWithInfo$ROTATION_DIR0) {
    }

    public DataFlycHotPointResetParams setVelocity(float f) {
        this.angleSpeed = f;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

