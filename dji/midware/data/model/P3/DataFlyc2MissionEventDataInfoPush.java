package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlyc2MissionEventDataInfoPush extends DataBase {
    static class SingletonHolder {
        private static final DataFlyc2MissionEventDataInfoPush ksP;

        static {
            SingletonHolder.ksP = new DataFlyc2MissionEventDataInfoPush();
        }

        static DataFlyc2MissionEventDataInfoPush dtI() {
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlyc2MissionEventDataInfoPush getInstance() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

