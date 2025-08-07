package dji.fr.parse.model;

import dji.common.flightcontroller.virtualstick.FlightCoordinateSystem;
import dji.common.flightcontroller.virtualstick.RollPitchControlMode;
import dji.common.flightcontroller.virtualstick.VerticalControlMode;
import dji.common.flightcontroller.virtualstick.YawControlMode;
import dji.midware.data.manager.P3.DataBase;

public class FlightRecordVirtualStickModel extends DataBase {
    public FlightRecordVirtualStickModel(boolean z) {
    }

    public FlightCoordinateSystem cUn() {
    }

    public float cUo() {
        return (float)(((Float)this.get(13, 4, Float.class)));
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public float getPitch() {
    }

    public float getRoll() {
    }

    public RollPitchControlMode getRollPitchControlMode() {
    }

    public VerticalControlMode getVerticalControlMode() {
    }

    public float getYaw() {
    }

    public YawControlMode getYawControlMode() {
    }

    public boolean isVirtualStickAdvancedModeEnabled() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

