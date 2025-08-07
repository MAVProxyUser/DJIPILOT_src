package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushRTKLocationData extends DataBase {
    private static DataFlycGetPushRTKLocationData instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getABSRTKHeight() {
    }

    public float getAbsoluteGPSHeight() {
        return (float)(((Float)this.get(62, 4, Float.class)));
    }

    public float getAircraftDistanceToHome() {
    }

    public int getDistanceToHomeDataSource() {
    }

    public int getGPSCount() {
    }

    public int getHeading() {
    }

    public float getHeight() {
    }

    public int getHomePointDataSource() {
    }

    public double getHomePointLatitude() {
    }

    public double getHomePointLongitude() {
    }

    public static DataFlycGetPushRTKLocationData getInstance() {
    }

    public double getLatitude() {
        return ((double)(((Double)this.get(8, 8, Double.class)))) * 180.0 / 3.141593;
    }

    public double getLongitude() {
    }

    public float getTakeOffAltitude() {
    }

    public int getUTCNanoSeconds() {
        return (int)(((Integer)this.get(28, 4, Integer.class)));
    }

    public int getUTCSeconds() {
    }

    public boolean hasSetRTKTakeOffHeight() {
    }

    public boolean isRTKConnected() {
    }

    public boolean isRTKHealthy() {
    }

    public boolean isSupportAbsoluteGPSHeight() {
    }
}

