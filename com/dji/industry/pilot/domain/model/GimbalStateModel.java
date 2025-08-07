package com.dji.industry.pilot.domain.model;

public class GimbalStateModel {
    private int calibrationProgress;
    private boolean dmI;
    private boolean isAttitudeReset;
    private boolean isBalanceTesting;
    private boolean isCalibrating;
    private boolean isCalibrationSuccessful;
    private boolean isMobileDeviceMounted;
    private boolean isMotorOverloaded;
    private boolean isPitchAtStop;
    private boolean isRollAtStop;
    private boolean isYawAtStop;
    private float rollFineTuneInDegrees;
    private float yawRelativeToAircraftHeading;

    public GimbalStateModel() {
        this.rollFineTuneInDegrees = -1.0f;
        this.isAttitudeReset = false;
        this.isCalibrating = false;
        this.isPitchAtStop = false;
        this.isRollAtStop = false;
        this.isCalibrationSuccessful = false;
        this.calibrationProgress = 0;
        this.isYawAtStop = false;
        this.dmI = false;
        this.isBalanceTesting = false;
    }

    public void Llllllllll(float f) {
    }

    public void Lllllllllll(float f) {
    }

    public boolean apO() {
    }

    public void cP(boolean z) {
        this.isCalibrating = z;
    }

    public void cQ(boolean z) {
    }

    public void cR(boolean z) {
        this.isAttitudeReset = z;
    }

    public void cS(boolean z) {
    }

    public void cT(boolean z) {
    }

    public void cU(boolean z) {
    }

    public void cV(boolean z) {
    }

    public void cW(boolean z) {
    }

    public void cX(boolean z) {
    }

    public void cY(boolean z) {
        this.isMotorOverloaded = z;
    }

    public int getCalibrationProgress() {
    }

    public float getRollFineTuneInDegrees() {
    }

    public float getYawRelativeToAircraftHeading() {
    }

    public boolean isAttitudeReset() {
    }

    public boolean isBalanceTesting() {
    }

    public boolean isCalibrating() {
    }

    public boolean isCalibrationSuccessful() {
    }

    public boolean isMobileDeviceMounted() {
    }

    public boolean isMotorOverloaded() {
    }

    public boolean isPitchAtStop() {
        return this.isPitchAtStop;
    }

    public boolean isRollAtStop() {
    }

    public boolean isYawAtStop() {
    }

    public void setCalibrationProgress(int v) {
        this.calibrationProgress = v;
    }
}

