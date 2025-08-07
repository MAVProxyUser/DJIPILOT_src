package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushAvoidParam extends DataBase {
    private static DataFlycGetPushAvoidParam instance;

    static {
    }

    public boolean avoidGroundForceLanding() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean getAvoidObstacleWorkFlag() {
    }

    public boolean getEmergencyBrakeWorkFlag() {
    }

    public static DataFlycGetPushAvoidParam getInstance() {
    }

    public boolean gohomeAvoidEnable() {
    }

    public boolean hitGroundLimitWorkFlag() {
    }

    public boolean horizNearBoundary() {
    }

    public boolean isAirportLimitWorking() {
        return (((int)(((Integer)this.get(0, 2, Integer.class)))) & 0x80) != 0;
    }

    public boolean isAvoidObstacleEnable() {
    }

    public boolean isAvoidObstacleWorking() {
    }

    public boolean isAvoidOvershotAct() {
    }

    public boolean isRadiusLimitWorking() {
    }

    public boolean isUserAvoidEnable() {
    }

    public boolean roofLimitWorkFlag() {
    }

    public boolean vertAirportLimitWorkFlag() {
    }

    public boolean vertLowLimitWorkFlag() {
    }
}

