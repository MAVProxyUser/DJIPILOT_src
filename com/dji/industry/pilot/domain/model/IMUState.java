package com.dji.industry.pilot.domain.model;

public class IMUState {
    private int calibrationProgress;
    private boolean[] currentDownside;
    private int currentSideStatus;
    private CalibrationState dmR;
    private MultipleOrientationCalibrationHint dmS;
    private IMUSensorState dmT;
    private boolean[] finishCalibrationSide;
    private int index;
    private boolean isMultiSideCalibrationType;
    private boolean[] needCalibrationSide;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUSensorState iMUSensorState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultipleOrientationCalibrationHint multipleOrientationCalibrationHint0) {
    }

    public IMUSensorState apT() {
    }

    public CalibrationState apU() {
    }

    public MultipleOrientationCalibrationHint apV() {
    }

    public int getCalibrationProgress() {
    }

    public boolean[] getCurrentDownside() {
        return this.currentDownside;
    }

    public int getCurrentSideStatus() {
    }

    public boolean[] getFinishCalibrationSide() {
    }

    public int getIndex() {
    }

    public boolean[] getNeedCalibrationSide() {
    }

    public boolean isMultiSideCalibrationType() {
    }

    public void setCalibrationProgress(int v) {
        this.calibrationProgress = v;
    }

    public void setCurrentDownside(boolean[] arr_z) {
    }

    public void setCurrentSideStatus(int v) {
    }

    public void setFinishCalibrationSide(boolean[] arr_z) {
    }

    public void setIndex(int v) {
    }

    public void setMultiSideCalibrationType(boolean z) {
        this.isMultiSideCalibrationType = z;
    }

    public void setNeedCalibrationSide(boolean[] arr_z) {
    }
}

