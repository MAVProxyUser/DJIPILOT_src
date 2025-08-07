package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushPOIExecutionParams extends DataBase {
    private static DataEyeGetPushPOIExecutionParams instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean doesHaveException() {
    }

    public float getCircleRadius() {
        return (float)(((Float)this.get(15, 4, Float.class)));
    }

    public int getException() {
        return (int)(((Integer)this.get(2, 1, Integer.class)));
    }

    public float getHeight() {
    }

    public static DataEyeGetPushPOIExecutionParams getInstance() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public float getMaxSpeed() {
    }

    public float getSpeed() {
    }

    public int getState() {
    }

    public float getTargetHeight() {
    }

    public float getTargetRadius() {
        return (float)(((Float)this.get(35, 4, Float.class)));
    }

    public int getWorkMode() {
        return (int)(((Integer)this.get(1, 1, Integer.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }
}

