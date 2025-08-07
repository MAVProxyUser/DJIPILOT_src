package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.error.DJIGimbalError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGimbalCommonProtocol;
import dji.midware.data.model.P3.DataGimbalGetPushAutoCalibrationStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIGimbalAircraftAbstraction extends DJIGimbalAbstraction {
    private static final String lZG;

    public void Illllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction.1 implements DJIDataCallBack {
            final DJIGimbalAircraftAbstraction lZH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction.1(DJIGimbalAircraftAbstraction dJIGimbalAircraftAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Illlllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("PitchControllerMaxSpeed")
    public void Illllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.CONTROLLER_PITCH_MAX_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("YawControllerSpeedCoefficient")
    public void Illlllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.CONTROLLER_YAW_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Illllllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Kk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("PitchControllerSmoothingFactor")
    public void Kkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.CONTROLLER_PITCH_SMOOTH, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Kkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Kkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Kkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("PitchSmoothTrackDeadband")
    public void Kkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.SMOOTH_TRACK_PITCH_DEADBAND, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Setter("YawSmoothTrackSpeed")
    public void Kkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.SMOOTH_TRACK_YAW_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Kkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bW(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Getter("YawSmoothTrackSpeed")
    public void bX(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingParamCmd.SMOOTH_TRACK_YAW_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bZ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void ca(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cb(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Getter("PitchControllerSpeedCoefficient")
    public void ce(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingParamCmd.CONTROLLER_PITCH_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    @Getter("YawControllerSpeedCoefficient")
    public void cf(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVf() && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.CANNOT_SET_PARAMETERS_IN_THIS_STATE);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingParamCmd.CONTROLLER_YAW_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void cg(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void ch(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("isLimitationEnabled")
    public void cn(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataGimbalCommonProtocol dataGimbalCommonProtocol0 = new DataGimbalCommonProtocol();
        dataGimbalCommonProtocol0.sB(true).MW(0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataGimbalCommonProtocol0) {
            final DJIGimbalAircraftAbstraction lZH;
            final DataGimbalCommonProtocol lZI;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void co(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private boolean dVg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void dej() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalGetPushAutoCalibrationStatus dataGimbalGetPushAutoCalibrationStatus0) {
        if((dataGimbalGetPushAutoCalibrationStatus0.isGetted()) && dataGimbalGetPushAutoCalibrationStatus0.getSenderId() == this.getExpectedSenderIdByIndex()) {
            this.calibrationProgress = dataGimbalGetPushAutoCalibrationStatus0.getProgress();
            boolean z = false;
            this.isCalibrating = dataGimbalGetPushAutoCalibrationStatus0.getStatus() == 1;
            if(dataGimbalGetPushAutoCalibrationStatus0.getStatus() == 0) {
                z = true;
            }
            this.isCalibrationSuccessful = z;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.calibrationProgress), this.AY("CalibrationProgress"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrating), this.AY("IsCalibrating"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.isCalibrationSuccessful), this.AY("IsCalibrationSuccessful"));
        }
    }
}

