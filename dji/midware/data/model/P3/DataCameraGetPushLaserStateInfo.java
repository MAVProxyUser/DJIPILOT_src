package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.camera.ExpansionParamRecvPack;

public class DataCameraGetPushLaserStateInfo extends DataBase {
    private static DataCameraGetPushLaserStateInfo instance;
    private ExpansionParamRecvPack paramRecPack;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getAltitude() {
    }

    public int getDistance() {
    }

    public int getError() {
    }

    public static DataCameraGetPushLaserStateInfo getInstance() {
    }

    public int getLaserEnabled() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return (double)(((Double)this.get(0, 8, Double.class)));
    }

    public ExpansionParamRecvPack getParamRecPack() {
    }

    public int getTargetX() {
    }

    public int getTargetY() {
    }

    protected void setExpansionParamRecPack(ExpansionParamRecvPack expansionParamRecvPack0) {
    }
}

