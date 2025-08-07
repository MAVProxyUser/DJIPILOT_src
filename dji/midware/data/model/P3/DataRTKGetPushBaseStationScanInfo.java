package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRTKGetPushBaseStationScanInfo extends DataBase {
    static class Holder {
        private static DataRTKGetPushBaseStationScanInfo INSTANCE;

        static {
        }

        static DataRTKGetPushBaseStationScanInfo access$000() {
            return Holder.INSTANCE;
        }
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public long getBaseStationID() {
        return (long)(((Long)this.get(0, 4, Long.class)));
    }

    public String getBaseStationName() {
    }

    public static DataRTKGetPushBaseStationScanInfo getInstance() {
    }

    public int getSignalLevel() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }
}

