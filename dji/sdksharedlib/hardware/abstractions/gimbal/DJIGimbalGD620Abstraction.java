package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.error.DJIFlightControllerError;
import dji.common.error.DJIPayloadError;
import dji.common.gimbal.CapabilityKey;
import dji.common.gimbal.XPortState.AxialStiffnessState;
import dji.common.gimbal.XPortState.ControlParametersAutoTuningStatus;
import dji.common.gimbal.XPortState.DirectionAdjustmentResult;
import dji.common.gimbal.XPortState.DirectionState;
import dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState.Builder;
import dji.common.gimbal.XPortState.GimbalControlParametersAutoTuningState;
import dji.common.gimbal.XPortState.RotationalInertiaState;
import dji.common.gimbal.XPortState.SuggestedDirectionAdjustment;
import dji.common.payload.PayloadProductPhase;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.model.P3.DataGetPushGD620PayloadStatus;
import dji.midware.data.model.P3.DataGimbalActionControlParaCalibration.SubId;
import dji.midware.data.model.P3.DataGimbalActionControlParaCalibration;
import dji.midware.data.model.P3.DataGimbalActionGimbalAdjust;
import dji.midware.data.model.P3.DataGimbalAutoCalibration;
import dji.midware.data.model.P3.DataGimbalGetUserParams;
import dji.midware.data.model.P3.DataGimbalNewResetAndSetMode.ReturnCenterCmd;
import dji.midware.data.model.P3.DataGimbalNewResetAndSetMode;
import dji.midware.data.model.P3.DataGimbalPushControlParaCalibrationStatus;
import dji.midware.data.model.P3.DataGimbalPushGimbalAdjustStatus.Axis;
import dji.midware.data.model.P3.DataGimbalPushGimbalAdjustStatus.DirectionCheckIndex;
import dji.midware.data.model.P3.DataGimbalPushGimbalAdjustStatus;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils.Sender;
import dji.midware.data.model.common.DataPushPayLoadStatusUtils;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIGimbalGD620Abstraction extends DJIGimbalRoninMXAbstraction {
    private static final float lZJ;
    private static final float lZK;
    private static final float lZL;
    private Builder lZM;
    private dji.common.gimbal.XPortState.GimbalBalanceDetectionState.Builder lZN;
    private dji.common.gimbal.XPortState.GimbalCoaxialityDetectionState.Builder lZO;

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    @Setter("YawMotorControlStiffness")
    public void Illllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVi()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIPayloadError.COMMAND_CAN_NOT_BE_EXECUTED_IN_CURRENT_MODE);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("YawMotorControlStiffness", v, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void Illlllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void Illllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void Illlllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    @Setter("PitchControllerSpeedCoefficient")
    public void Illllllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.CONTROLLER_PITCH_SPEED, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    @Setter("YawControllerSmoothingFactor")
    public void Kk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, SettingParamCmd.CONTROLLER_YAW_SMOOTH, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void Kkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalPushGimbalAdjustStatus dataGimbalPushGimbalAdjustStatus0, int v) {
    }

    private DirectionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalPushGimbalAdjustStatus dataGimbalPushGimbalAdjustStatus0, int v, Axis dataGimbalPushGimbalAdjustStatus$Axis0) {
        dji.common.gimbal.XPortState.DirectionState.Builder directionState$Builder0 = dji.common.gimbal.XPortState.DirectionState.Builder.aDirectionState();
        DirectionAdjustmentResult directionAdjustmentResult0 = DirectionAdjustmentResult.find(dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.LRResult));
        if(directionAdjustmentResult0 == DirectionAdjustmentResult.GOOD) {
            directionState$Builder0.adjustmentSuggestionLR(SuggestedDirectionAdjustment.NONE);
        }
        else {
            directionState$Builder0.adjustmentSuggestionLR((dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.LRSuggestion) == 0 ? SuggestedDirectionAdjustment.LEFT : SuggestedDirectionAdjustment.RIGHT));
        }
        directionState$Builder0.adjustmentResultLR(directionAdjustmentResult0);
        DirectionAdjustmentResult directionAdjustmentResult1 = DirectionAdjustmentResult.find(dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.UDResult));
        if(directionAdjustmentResult1 == DirectionAdjustmentResult.GOOD) {
            directionState$Builder0.adjustmentSuggestionUD(SuggestedDirectionAdjustment.NONE);
        }
        else {
            directionState$Builder0.adjustmentSuggestionUD((dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.UDSuggestion) == 0 ? SuggestedDirectionAdjustment.UPWARDS : SuggestedDirectionAdjustment.DOWNWARDS));
        }
        directionState$Builder0.adjustmentResultUD(directionAdjustmentResult1);
        DirectionAdjustmentResult directionAdjustmentResult2 = DirectionAdjustmentResult.find(dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.FBResult));
        if(directionAdjustmentResult2 == DirectionAdjustmentResult.GOOD) {
            directionState$Builder0.adjustmentSuggestionFB(SuggestedDirectionAdjustment.NONE);
        }
        else {
            directionState$Builder0.adjustmentSuggestionFB((dataGimbalPushGimbalAdjustStatus0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dataGimbalPushGimbalAdjustStatus$Axis0, DirectionCheckIndex.FBSuggestion) == 0 ? SuggestedDirectionAdjustment.FORWARDS : SuggestedDirectionAdjustment.BACKWARDS));
        }
        directionState$Builder0.adjustmentResultFB(directionAdjustmentResult2);
        return directionState$Builder0.build();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalPushControlParaCalibrationStatus dataGimbalPushControlParaCalibrationStatus0, int v) {
        this.lZM.status(ControlParametersAutoTuningStatus.find(dataGimbalPushControlParaCalibrationStatus0.Nb(v)));
        this.lZM.process(dataGimbalPushControlParaCalibrationStatus0.Nc(v));
        this.lZM.isLoadInstalled(dataGimbalPushControlParaCalibrationStatus0.Nd(v));
        this.lZM.isBaseAttitudeNormal(dataGimbalPushControlParaCalibrationStatus0.Ne(v));
        this.lZM.isGyroDriftNormal(dataGimbalPushControlParaCalibrationStatus0.Nf(v));
        this.lZM.isJointAngleDeviationNormal(dataGimbalPushControlParaCalibrationStatus0.Ng(v));
        this.lZM.rotationalInertiaOnRoll(RotationalInertiaState.find(dataGimbalPushControlParaCalibrationStatus0.Nh(v)));
        this.lZM.rotationalInertiaOnPitch(RotationalInertiaState.find(dataGimbalPushControlParaCalibrationStatus0.Ni(v)));
        this.lZM.rotationalInertiaOnYaw(RotationalInertiaState.find(dataGimbalPushControlParaCalibrationStatus0.Nj(v)));
        this.lZM.stiffnessOnRoll(AxialStiffnessState.find(dataGimbalPushControlParaCalibrationStatus0.Nk(v)));
        this.lZM.stiffnessOnPitch(AxialStiffnessState.find(dataGimbalPushControlParaCalibrationStatus0.Nl(v)));
        this.lZM.stiffnessOnYaw(AxialStiffnessState.find(dataGimbalPushControlParaCalibrationStatus0.Nm(v)));
        this.lZM.isPitchLocked(dataGimbalPushControlParaCalibrationStatus0.Np(v));
        this.lZM.isRollLocked(dataGimbalPushControlParaCalibrationStatus0.No(v));
        this.lZM.isYawLocked(dataGimbalPushControlParaCalibrationStatus0.Nq(v));
        this.lZM.isAircraftMotorOn(dataGimbalPushControlParaCalibrationStatus0.Ns(v));
        this.lZM.isProtectingGimbalMotorLockedRotor(dataGimbalPushControlParaCalibrationStatus0.Nr(v));
        GimbalControlParametersAutoTuningState gimbalControlParametersAutoTuningState0 = this.lZM.build();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(gimbalControlParametersAutoTuningState0, "StiffnessSelfTuningResult");
        if(gimbalControlParametersAutoTuningState0.getStatus() == ControlParametersAutoTuningStatus.FINISHED) {
            this.dVl();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalPushGimbalAdjustStatus dataGimbalPushGimbalAdjustStatus0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalGD620Abstraction dJIGimbalGD620Abstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.10 implements DJIDataCallBack {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.10(DJIGimbalGD620Abstraction dJIGimbalGD620Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    @Action("StartCalibration")
    public void bR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVj()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.COMMAND_NOT_SUPPORTED_BY_CURRENT_ATTITUDE);
            return;
        }
        ((DataGimbalAutoCalibration)DataGimbalAutoCalibration.getInstance().setReceiverId(this.dTr(), DataGimbalAutoCalibration.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void cc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void cd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void ce(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void cf(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("ResetStiffnessParameter")
    public void cp(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVi()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIPayloadError.COMMAND_CAN_NOT_BE_EXECUTED_IN_CURRENT_MODE);
            return;
        }
        DataGimbalActionControlParaCalibration dataGimbalActionControlParaCalibration0 = new DataGimbalActionControlParaCalibration();
        dataGimbalActionControlParaCalibration0.setReceiverId(this.dTr());
        dataGimbalActionControlParaCalibration0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId.RESET);
        dataGimbalActionControlParaCalibration0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Action("StartStiffnessSelfTuning")
    public void cq(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVi()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIPayloadError.COMMAND_CAN_NOT_BE_EXECUTED_IN_CURRENT_MODE);
            return;
        }
        if(!this.dVj()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.COMMAND_NOT_SUPPORTED_BY_CURRENT_ATTITUDE);
            return;
        }
        DataGimbalActionControlParaCalibration dataGimbalActionControlParaCalibration0 = new DataGimbalActionControlParaCalibration();
        dataGimbalActionControlParaCalibration0.setReceiverId(this.dTr());
        dataGimbalActionControlParaCalibration0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubId.PARAMETER_SELF_TUNING);
        dataGimbalActionControlParaCalibration0.Wwwwwwwww(Integer.valueOf(201));
        dataGimbalActionControlParaCalibration0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        });
    }

    public void cr(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.3 implements DJIDataCallBack {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.3(DJIGimbalGD620Abstraction dJIGimbalGD620Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void cs(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.4 implements DJIDataCallBack {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.4(DJIGimbalGD620Abstraction dJIGimbalGD620Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    public void ct(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.5 implements DJIDataCallBack {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.5(DJIGimbalGD620Abstraction dJIGimbalGD620Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    @Action("StartConcentricityCheck")
    public void cu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.dVi()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIPayloadError.COMMAND_CAN_NOT_BE_EXECUTED_IN_CURRENT_MODE);
            return;
        }
        if(!this.dVj()) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.COMMAND_NOT_SUPPORTED_BY_CURRENT_ATTITUDE);
            return;
        }
        DataGimbalActionGimbalAdjust dataGimbalActionGimbalAdjust0 = new DataGimbalActionGimbalAdjust();
        dataGimbalActionGimbalAdjust0.setReceiverId(this.dTr());
        dataGimbalActionGimbalAdjust0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataGimbalActionGimbalAdjust.SubId.CONCENTRICITY_CHECK);
        dataGimbalActionGimbalAdjust0.Wwwwwwww(Integer.valueOf(1));
        dataGimbalActionGimbalAdjust0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void cv(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.7 implements DJIDataCallBack {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIGimbalGD620Abstraction.this = dJIGimbalGD620Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("ResetGimbalYaw")
    public void cw(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataGimbalNewResetAndSetMode)new DataGimbalNewResetAndSetMode().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReturnCenterCmd.YAW_CENTER).setReceiverId(this.dTr(), DataGimbalNewResetAndSetMode.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalGD620Abstraction lZP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalRoninMXAbstraction
    public void dVa() {
    }

    private void dVh() {
        String[] arr_s = {SettingParamCmd.ROLL_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString(), SettingParamCmd.ROLL_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString(), SettingParamCmd.PITCH_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString(), SettingParamCmd.PITCH_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString(), SettingParamCmd.YAW_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString(), SettingParamCmd.YAW_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString()};
        DataGimbalGetUserParams dataGimbalGetUserParams0 = new DataGimbalGetUserParams();
        dataGimbalGetUserParams0.setModelId(this.dTr());
        dataGimbalGetUserParams0.setInfos(arr_s);
        dataGimbalGetUserParams0.start(new DJIDataCallBack() {
            final DJIGimbalGD620Abstraction lZP;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                float f = DJIGimbalParamInfoManager.read(SettingParamCmd.ROLL_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                float f1 = DJIGimbalParamInfoManager.read(SettingParamCmd.ROLL_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                float f2 = DJIGimbalParamInfoManager.read(SettingParamCmd.PITCH_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                float f3 = DJIGimbalParamInfoManager.read(SettingParamCmd.PITCH_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                float f4 = DJIGimbalParamInfoManager.read(SettingParamCmd.YAW_JOINT_ANGLE_UPPER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                float f5 = DJIGimbalParamInfoManager.read(SettingParamCmd.YAW_JOINT_ANGLE_LOWER_LIMIT_ANGLE.getCmdString()).value.floatValue() / 10.0f;
                this.lZP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_ROLL, Float.valueOf(f1), Float.valueOf(f));
                this.lZP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_PITCH, Float.valueOf(f3), Float.valueOf(f2));
                this.lZP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_YAW, Float.valueOf(f5), Float.valueOf(f4));
            }
        });
    }

    private boolean dVi() {
        Sender dataPushPayLoadStatusUtils$Sender0 = DataPushPayLoadStatusUtils.getInstance().Qu(this.index);
        if(dataPushPayLoadStatusUtils$Sender0 == null) {
            return false;
        }
        return !DataGetPushGD620PayloadStatus.getInstance().isGetted() ? false : PayloadProductPhase.getModel(DataGetPushGD620PayloadStatus.getInstance().getPayloadModel(dataPushPayLoadStatusUtils$Sender0.kHG)) == PayloadProductPhase.DEVELOPMENT;
    }

    private boolean dVj() {
    }

    private boolean dVk() {
    }

    private void dVl() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public String getDisplayName() {
    }

    public void onEvent3BackgroundThread(DataGimbalPushControlParaCalibrationStatus dataGimbalPushControlParaCalibrationStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalPushGimbalAdjustStatus dataGimbalPushGimbalAdjustStatus0) {
        int v = this.dTr();
        if((dataGimbalPushGimbalAdjustStatus0.isGetted(v)) && v == dataGimbalPushGimbalAdjustStatus0.getSenderId()) {
            switch(dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.12.lZR[dataGimbalPushGimbalAdjustStatus0.Nt(v).ordinal()]) {
                case 1: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataGimbalPushGimbalAdjustStatus0, v);
                    return;
                }
                case 2: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataGimbalPushGimbalAdjustStatus0, v);
            return;
        }
    }

    class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalGD620Abstraction.12 {
        static final int[] lZQ;
        static final int[] lZR;

        static {
        }
    }

}

