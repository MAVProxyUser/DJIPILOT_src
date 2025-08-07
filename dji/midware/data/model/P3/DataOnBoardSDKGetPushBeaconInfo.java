package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataOnBoardSDKGetPushBeaconInfo extends DataBase {
    static class SingletonHolder {
        private static final DataOnBoardSDKGetPushBeaconInfo instance;

        static {
        }

        static DataOnBoardSDKGetPushBeaconInfo access$000() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOnBoardSDKGetPushBeaconInfo getInstance() {
        return SingletonHolder.access$000();
    }

    public int getNavigationLEDFlickerFrequency() {
    }

    public int getNavigationLEDPower() {
    }

    public boolean isNavigationLEDEnabled() {
        return (((int)(((Integer)this.get(0, 1, Integer.class)))) & 1) == 1;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

