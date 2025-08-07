package com.dji.industry.pilot.domain.event;

import com.dji.industry.pilot.domain.model.Location3D;

public class AircraftLocationEvent {
    public static final String TAG;
    private boolean areMotorsOn;
    private float cOs;
    private Location3D djl;
    private boolean isFlying;

    public AircraftLocationEvent(float f, Location3D location3D0) {
    }

    public AircraftLocationEvent(boolean z, boolean z1) {
    }

    public AircraftLocationEvent(boolean z, boolean z1, float f, Location3D location3D0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwww(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
        this.djl = location3D0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2) {
    }

    public Location3D anI() {
    }

    public boolean areMotorsOn() {
        return this.areMotorsOn;
    }

    public float getHeading() {
    }

    public boolean isFlying() {
    }

    public void setFlying(boolean z) {
    }

    public void setHeading(float f) {
    }

    public void setMotorsOn(boolean z) {
    }

    @Override
    public String toString() {
        return "AircraftLocationEvent{isFlying=" + this.isFlying + ", areMotorsOn=" + this.areMotorsOn + ", mHeading=" + this.cOs + ", mDroneLocation=" + this.djl + '}';
    }
}

