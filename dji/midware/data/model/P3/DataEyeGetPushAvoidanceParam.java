package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushAvoidanceParam extends DataBase {
    private static DataEyeGetPushAvoidanceParam instance;

    static {
    }

    public boolean allowBack() {
        DataEyeGetPushFunctionList dataEyeGetPushFunctionList0 = DataEyeGetPushFunctionList.getInstance();
        return !dataEyeGetPushFunctionList0.isGetted() || !dataEyeGetPushFunctionList0.sensorStatusSource() || (((int)(((Integer)this.get(5, 1, Integer.class)))) & 4) != 0;
    }

    public boolean allowFront() {
    }

    public boolean allowLeft() {
    }

    public boolean allowRight() {
    }

    public boolean beShuttleMode() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAvoidBehindAlertLevel() {
    }

    public int getAvoidBehindDistanceLevel() {
    }

    public int getAvoidFrontAlertLevel() {
    }

    public int getAvoidFrontDistanceLevel() {
    }

    public int getAvoidLeftAlertLevel() {
    }

    public int getAvoidLeftDistanceLevel() {
    }

    public int getAvoidRightAlertLevel() {
    }

    public int getAvoidRightDistanceLevel() {
    }

    public int getIndex() {
        return (int)(((Integer)this.get(6, 1, Integer.class)));
    }

    public static DataEyeGetPushAvoidanceParam getInstance() {
    }

    public boolean isAvoidBehindWork() {
    }

    public boolean isAvoidFrontWork() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 16) != 0;
    }

    public boolean isAvoidLeftWork() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 0x80) != 0;
    }

    public boolean isAvoidOpen() {
    }

    public boolean isAvoidRightWork() {
    }

    public boolean isBraking() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) != 0;
    }

    public boolean isOpenBackRadar() {
        DataEyeGetPushFunctionList dataEyeGetPushFunctionList0 = DataEyeGetPushFunctionList.getInstance();
        return !dataEyeGetPushFunctionList0.isGetted() || !dataEyeGetPushFunctionList0.sensorStatusSource() || (((int)(((Integer)this.get(5, 1, Integer.class)))) & 0x40) != 0;
    }

    public boolean isOpenFrontRadar() {
        DataEyeGetPushFunctionList dataEyeGetPushFunctionList0 = DataEyeGetPushFunctionList.getInstance();
        return !dataEyeGetPushFunctionList0.isGetted() || !dataEyeGetPushFunctionList0.sensorStatusSource() || (((int)(((Integer)this.get(5, 1, Integer.class)))) & 16) != 0;
    }

    public boolean isOpenLeftRadar() {
    }

    public boolean isOpenRightRadar() {
    }

    public boolean isVisualSensorWorking() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
        this.setRecData(arr_b);
        if(this.isWantPush()) {
            this.post();
        }
    }
}

