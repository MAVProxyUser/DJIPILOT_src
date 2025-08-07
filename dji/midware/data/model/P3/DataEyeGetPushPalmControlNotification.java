package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushPalmControlNotification extends DataBase {
    private static DataEyeGetPushPalmControlNotification instance;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCameraAction() {
    }

    public int getDetectingStateOfFanProtection() {
    }

    public int getDetectionLogic() {
    }

    public static DataEyeGetPushPalmControlNotification getInstance() {
    }

    public int getLandingCounting() {
    }

    public int getNumberOfPeopleInPic() {
        return (int)(((Integer)this.get(6, 1, Integer.class)));
    }

    public int getPalmControlActionState() {
    }

    public int getPalmControlControlMode() {
    }

    public int getShootPhotoCounting() {
        return (int)(((Integer)this.get(5, 1, Integer.class)));
    }
}

