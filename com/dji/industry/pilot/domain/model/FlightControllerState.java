package com.dji.industry.pilot.domain.model;

public class FlightControllerState {
    private int aircraftHeadDirection;
    private boolean areMotorsOn;
    private Location2D djJ;
    private int djL;
    private boolean dmk;
    private boolean dml;
    private boolean dmm;
    private boolean dmn;
    private boolean dmo;
    private boolean dmp;
    private boolean dmq;
    private float dmr;
    private Location3D dms;
    private int goHomeHeight;
    private boolean isFlying;
    private boolean isGoingHome;
    private boolean isIMUPreheating;
    private boolean isUltrasonicBeingUsed;
    private float velocityX;
    private float velocityY;
    private float velocityZ;

    public void Llllllllllll(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
        this.dms = location3D0;
    }

    public Location2D anW() {
    }

    public int anX() {
    }

    public boolean apA() {
    }

    public Location3D apB() {
    }

    public float apC() {
        return this.dmr;
    }

    public boolean apu() {
    }

    public boolean apv() {
    }

    public boolean apw() {
    }

    public boolean apx() {
    }

    public boolean apy() {
    }

    public boolean apz() {
    }

    public void cE(boolean z) {
        this.dmk = z;
    }

    public void cF(boolean z) {
    }

    public void cG(boolean z) {
        this.dmm = z;
    }

    public void cH(boolean z) {
    }

    public void cI(boolean z) {
    }

    public void cJ(boolean z) {
    }

    public void cK(boolean z) {
    }

    public void cL(boolean z) {
    }

    public int getAircraftHeadDirection() {
    }

    public int getGoHomeHeight() {
    }

    public float getVelocityX() {
    }

    public float getVelocityY() {
    }

    public float getVelocityZ() {
    }

    public boolean isFlying() {
    }

    public boolean isGoingHome() {
    }

    public boolean isIMUPreheating() {
    }

    public boolean isLandingConfirmationNeeded() {
        return this.dmq;
    }

    public boolean isUltrasonicBeingUsed() {
    }

    public void lU(int v) {
    }

    public void setAircraftHeadDirection(int v) {
    }

    public void setFlying(boolean z) {
        this.isFlying = z;
    }

    public void setGoHomeHeight(int v) {
    }

    public void setGoingHome(boolean z) {
    }

    public void setIMUPreheating(boolean z) {
    }

    public void setUltrasonicBeingUsed(boolean z) {
    }

    public void setVelocityX(float f) {
    }

    public void setVelocityY(float f) {
    }

    public void setVelocityZ(float f) {
        this.velocityZ = f;
    }
}

