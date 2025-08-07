package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushFlycInstallError extends DataBase {
    private static DataFlycGetPushFlycInstallError ourInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAccXInstallErrorLevel() {
    }

    public int getAccYInstallErrorLevel() {
        return ((int)(((Integer)this.get(0, 4, Integer.class)))) >> 14 & 3;
    }

    public int getAccZInstallErrorLevel() {
    }

    public int getGyroXInstallErrorLevel() {
    }

    public int getGyroYInstallErrorLevel() {
    }

    public int getGyroZInstallErrorLevel() {
    }

    public static DataFlycGetPushFlycInstallError getInstance() {
    }

    public int getPitchInstallErrorLevel() {
    }

    public int getRollInstallErrorLevel() {
        return ((int)(((Integer)this.get(0, 4, Integer.class)))) >> 2 & 3;
    }

    public int getThrustInstallErrorLevel() {
    }

    public int getYawInstallErrorLevel() {
    }
}

