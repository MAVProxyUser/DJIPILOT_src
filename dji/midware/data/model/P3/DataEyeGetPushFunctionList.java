package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushFunctionList extends DataBase {
    private static DataEyeGetPushFunctionList instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushFunctionList getInstance() {
        DataEyeGetPushFunctionList dataEyeGetPushFunctionList0;
        Class class0 = DataEyeGetPushFunctionList.class;
        synchronized(class0) {
            if(DataEyeGetPushFunctionList.instance == null) {
                DataEyeGetPushFunctionList.instance = new DataEyeGetPushFunctionList();
            }
            dataEyeGetPushFunctionList0 = DataEyeGetPushFunctionList.instance;
        }
        return dataEyeGetPushFunctionList0;
    }

    public int getTinkCount() {
    }

    public boolean isBackAttiTooLarge() {
    }

    public boolean isBackDisable() {
        return (((int)(((Integer)this.get(6, 1, Integer.class)))) & 0xFB) != 0;
    }

    public boolean isBackDisableBySwitchSensor() {
    }

    public boolean isBackDisableByTripod() {
    }

    public boolean isBackDisableWhenAutoLanding() {
    }

    public boolean isFrontAttiTooLarge() {
    }

    public boolean isFrontDisable() {
    }

    public boolean isFrontDisableBySwitchSensor() {
    }

    public boolean isFrontDisableByTripod() {
    }

    public boolean isFrontDisableWhenAutoLanding() {
    }

    public boolean isLeftAttiTooLarge() {
    }

    public boolean isLeftDisable() {
    }

    public boolean isLeftDisableByTripod() {
        return (((int)(((Integer)this.get(8, 1, Integer.class)))) & 2) != 0;
    }

    public boolean isLeftDisableWhenAutoLanding() {
    }

    public boolean isRightAttiTooLarge() {
    }

    public boolean isRightDisable() {
        return ((int)(((Integer)this.get(7, 1, Integer.class)))) != 0;
    }

    public boolean isRightDisableByTripod() {
        return (((int)(((Integer)this.get(7, 1, Integer.class)))) & 2) != 0;
    }

    public boolean isRightDisableWhenAutoLanding() {
    }

    public boolean sensorStatusSource() {
    }

    public boolean supportSelfCal() {
    }
}

