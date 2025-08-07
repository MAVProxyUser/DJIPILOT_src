package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class RidWorkingStatus extends DataBase {
    static class SingletonHolder {
        private static final RidWorkingStatus instance;

        static {
            SingletonHolder.instance = new RidWorkingStatus();
        }

        static RidWorkingStatus access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getFailReason() {
    }

    public static RidWorkingStatus getInstance() {
    }

    public int getWorkingCountry() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
        return true;
    }

    public boolean isEidSupported() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) >> 1 & 1) == 1;
    }

    public boolean isEidWorking() {
    }

    public boolean isRidSupported() {
    }

    public boolean isRidWorking() {
    }
}

