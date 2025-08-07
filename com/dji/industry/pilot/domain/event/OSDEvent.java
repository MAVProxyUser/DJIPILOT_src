package com.dji.industry.pilot.domain.event;

public class OSDEvent {
    public static final String TAG;
    private float altitude;
    private float distance;
    private int djL;
    private float velocityX;
    private float velocityY;
    private float velocityZ;

    public OSDEvent(float f, float f1, float f2) {
    }

    public int anX() {
        return this.djL;
    }

    public float anY() {
        return (float)Math.sqrt(this.velocityX * this.velocityX + this.velocityY * this.velocityY);
    }

    public float getAltitude() {
    }

    public float getDistance() {
        return this.distance;
    }

    public float getVelocityX() {
    }

    public float getVelocityY() {
    }

    public float getVelocityZ() {
    }

    public void lU(int v) {
    }

    public void setAltitude(float f) {
    }

    public void setDistance(float f) {
    }

    public void setVelocityX(float f) {
    }

    public void setVelocityY(float f) {
    }

    public void setVelocityZ(float f) {
    }

    @Override
    public String toString() {
        return "OSDEvent{velocityX=" + this.velocityX + ", velocityY=" + this.velocityY + ", velocityZ=" + this.velocityZ + ", altitude=" + this.altitude + ", distance=" + this.distance + ", flightTime=" + this.djL + '}';
    }
}

