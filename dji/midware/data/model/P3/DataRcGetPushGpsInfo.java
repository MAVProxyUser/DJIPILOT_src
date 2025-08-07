package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataRcGetPushGpsInfo extends DataBase {
    private static DataRcGetPushGpsInfo instance;

    static {
    }

    public DataRcGetPushGpsInfo() {
    }

    public DataRcGetPushGpsInfo(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public Float getAccuracy() {
    }

    public short getDay() {
        return (short)(((Short)this.get(6, 1, Short.class)));
    }

    public int getGpsNum() {
    }

    public boolean getGpsStatus() {
    }

    public short getHour() {
        return (short)(((Short)this.get(0, 1, Short.class)));
    }

    public static DataRcGetPushGpsInfo getInstance() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public short getMinute() {
        return (short)(((Short)this.get(1, 1, Short.class)));
    }

    public short getMonth() {
    }

    public short getSecond() {
        return (short)(((Short)this.get(2, 1, Short.class)));
    }

    public int getXSpeed() {
    }

    public int getYSpeed() {
    }

    public int getYear() {
    }
}

