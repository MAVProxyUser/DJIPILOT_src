package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushPreciseLandingEnergy extends DataBase {
    private static DataEyeGetPushPreciseLandingEnergy instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getEnery() {
    }

    public static DataEyeGetPushPreciseLandingEnergy getInstance() {
        DataEyeGetPushPreciseLandingEnergy dataEyeGetPushPreciseLandingEnergy0;
        Class class0 = DataEyeGetPushPreciseLandingEnergy.class;
        synchronized(class0) {
            if(DataEyeGetPushPreciseLandingEnergy.instance == null) {
                DataEyeGetPushPreciseLandingEnergy.instance = new DataEyeGetPushPreciseLandingEnergy();
            }
            dataEyeGetPushPreciseLandingEnergy0 = DataEyeGetPushPreciseLandingEnergy.instance;
        }
        return dataEyeGetPushPreciseLandingEnergy0;
    }
}

