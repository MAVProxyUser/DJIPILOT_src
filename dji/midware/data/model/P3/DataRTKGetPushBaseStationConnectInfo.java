package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRTKGetPushBaseStationConnectInfo extends DataBase {
    static class Holder {
        private static DataRTKGetPushBaseStationConnectInfo INSTANCE;

        static {
            Holder.INSTANCE = new DataRTKGetPushBaseStationConnectInfo();
        }

        static DataRTKGetPushBaseStationConnectInfo access$000() {
            return Holder.INSTANCE;
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getBaseStationID() {
    }

    public String getBaseStationName() {
        return this.getUTF8(4, 4);
    }

    public int getBaseStationStatus() {
    }

    public static DataRTKGetPushBaseStationConnectInfo getInstance() {
    }

    public int getSignalLevel() {
    }
}

