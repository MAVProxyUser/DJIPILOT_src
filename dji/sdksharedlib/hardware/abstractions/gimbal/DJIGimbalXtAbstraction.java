package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIGimbalXtAbstraction extends DJIGimbalInspire2Abstraction {
    private int lHe;

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalGetPushParams dataGimbalGetPushParams0) {
        int v = this.getExpectedSenderIdByIndex();
        this.isCalibrating = dataGimbalGetPushParams0.isAutoCalibration(v);
        this.isCalibrationSuccessful = this.isCalibrating ^ 1;
        if(this.isCalibrating) {
            ++this.lHe;
            this.calibrationProgress = (int)(((double)this.lHe) * 2.5);
            this.calibrationProgress = this.calibrationProgress < 100 ? this.calibrationProgress : 99;
        }
        else {
            this.lHe = 0;
        }
        if(dataGimbalGetPushParams0.getSenderId() == v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataGimbalGetPushParams0.getYawAngle(v)) / 10.0f), this.AY("YawAngleWithAircraftInDegree"));
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataGimbalGetPushParams0.isStuck(v)), this.AY("IsStuck"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataGimbalGetPushParams0.getSubMode(v)), this.AY("FpvSubMode"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrating), this.AY("IsCalibrating"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrationSuccessful), this.AY("IsCalibrationSuccessful"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.calibrationProgress), this.AY("CalibrationProgress"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction
    public void bQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }
}

