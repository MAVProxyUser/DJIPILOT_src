package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycGetHPMaxAngularVelocity extends DataBase implements DJIDataSyncListener {
    private double radius;

    public DataFlycGetHPMaxAngularVelocity() {
        this.radius = 0.0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getMaxAngularVelocity() {
        return (float)(((Float)this.get(1, 4, Float.class)));
    }

    public int getResult() {
    }

    public DataFlycGetHPMaxAngularVelocity setRadius(double f) {
        this.radius = f;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

