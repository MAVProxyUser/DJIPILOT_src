package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.error.DJIError;
import dji.common.error.DJIGimbalError;
import dji.common.gimbal.Attitude;
import dji.common.gimbal.Axis;
import dji.common.gimbal.BalanceTestResult;
import dji.common.gimbal.CapabilityKey;
import dji.common.gimbal.GimbalMode;
import dji.common.gimbal.MotorControlPreset;
import dji.common.gimbal.MovementSettingsProfile;
import dji.common.gimbal.ResetDirection;
import dji.common.gimbal.Rotation;
import dji.common.gimbal.RotationMode;
import dji.common.handheldcontroller.ControllerMode;
import dji.common.util.CallbackUtils;
import dji.common.util.DJIParamCapability;
import dji.common.util.DJIParamMinMaxCapability;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DJIGimbalParamInfoManager;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataEyeGetPushStabilizationState;
import dji.midware.data.model.P3.DataGimbalAbsAngleControl;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataGimbalGetPushUserParams;
import dji.midware.data.model.P3.DataGimbalNewResetAndSetMode.ReturnCenterCmd;
import dji.midware.data.model.P3.DataGimbalResetUserParams;
import dji.midware.data.model.P3.DataGimbalRollFinetune.FineTuneAxis;
import dji.midware.data.model.P3.DataGimbalRollFinetune;
import dji.midware.data.model.P3.DataGimbalSpeedControl;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.data.model.P3.DataSpecialControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.DefaultGetInnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class DJIGimbalAbstraction extends DJISDKCacheHWAbstraction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SettingParamCmd extends Enum {
        public static final enum SettingParamCmd CONTROLLER_PITCH_MAX_SPEED;
        public static final enum SettingParamCmd CONTROLLER_PITCH_SMOOTH;
        public static final enum SettingParamCmd CONTROLLER_PITCH_SPEED;
        public static final enum SettingParamCmd CONTROLLER_YAW_MAX_SPEED;
        public static final enum SettingParamCmd CONTROLLER_YAW_SMOOTH;
        public static final enum SettingParamCmd CONTROLLER_YAW_SPEED;
        public static final enum SettingParamCmd PITCH_EXP;
        public static final enum SettingParamCmd PITCH_JOINT_ANGLE_LOWER_LIMIT_ANGLE;
        public static final enum SettingParamCmd PITCH_JOINT_ANGLE_UPPER_LIMIT_ANGLE;
        public static final enum SettingParamCmd PITCH_SMOOTH_TRACK_ENABLED;
        public static final enum SettingParamCmd ROLL_JOINT_ANGLE_LOWER_LIMIT_ANGLE;
        public static final enum SettingParamCmd ROLL_JOINT_ANGLE_UPPER_LIMIT_ANGLE;
        public static final enum SettingParamCmd ROLL_SMOOTH_TRACK_ENABLED;
        public static final enum SettingParamCmd SMOOTH_TRACK_PITCH_ACCEL;
        public static final enum SettingParamCmd SMOOTH_TRACK_PITCH_DEADBAND;
        public static final enum SettingParamCmd SMOOTH_TRACK_PITCH_SPEED;
        public static final enum SettingParamCmd SMOOTH_TRACK_ROLL_ACCEL;
        public static final enum SettingParamCmd SMOOTH_TRACK_ROLL_DEADBAND;
        public static final enum SettingParamCmd SMOOTH_TRACK_ROLL_SPEED;
        public static final enum SettingParamCmd SMOOTH_TRACK_YAW_ACCEL;
        public static final enum SettingParamCmd SMOOTH_TRACK_YAW_DEADBAND;
        public static final enum SettingParamCmd SMOOTH_TRACK_YAW_SPEED;
        public static final enum SettingParamCmd TABLE_CHOICE;
        public static final enum SettingParamCmd YAW_JOINT_ANGLE_LOWER_LIMIT_ANGLE;
        public static final enum SettingParamCmd YAW_JOINT_ANGLE_UPPER_LIMIT_ANGLE;
        public static final enum SettingParamCmd YAW_SMOOTH_TRACK_ENABLED;
        public static final enum SettingParamCmd YAW_SYNCHRONOUS_FOLLOW_ENABLED;
        private String cmd;
        private static final SettingParamCmd[] lZF;

        static {
        }

        private SettingParamCmd(String s, int v, String s1) {
        }

        public String getCmdString() {
        }

        public static SettingParamCmd valueOf(String s) {
        }

        public static SettingParamCmd[] values() {
        }
    }

    private static final String TAG;
    protected Attitude attitude;
    protected int calibrationProgress;
    protected String firmwareVersion;
    protected int index;
    protected boolean isCalibrating;
    protected boolean isCalibrationSuccessful;
    protected boolean lGv;
    protected BalanceTestResult lGw;
    protected BalanceTestResult lGx;
    protected DataGimbalGetPushUserParams lGz;
    protected boolean lZk;
    protected List lZl;
    private int lZm;
    private CountDownLatch lZn;
    public static final String lZo;
    public static final String lZp;
    public static final String lZq;
    public static final String lZr;
    public static final String lZs;
    public static final String lZt;
    public static final String lZu;
    public static final String lZv;
    public static final String lZw;
    public static final String lZx;
    public Map lZy;

    public void Illllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("PitchSmoothTrackEnabled")
    public void Illllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void Illlllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.10 implements Runnable {
            final boolean cPN;
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.10(DJIGimbalAbstraction dJIGimbalAbstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
                for(int v = 0; v < 15; ++v) {
                    try {
                        Thread.sleep(200L);
                        boolean z = DJIGimbalParamInfoManager.read("pitch_exp").value.intValue() == 1;
                        if(this.cPN == z) {
                            this.val$callback.onSuccess(Boolean.valueOf(this.cPN));
                            return;
                        }
                        if(v == 14) {
                            this.val$callback.onFails(DJIError.COMMON_TIMEOUT);
                            return;
                        }
                    }
                    catch(InterruptedException interruptedException0) {
                        DJILog.e("DJIGimbalAbstraction", DJILog.exceptionToString(interruptedException0), new Object[0]);
                    }
                }
            }
        }


        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.9 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.9(DJIGimbalAbstraction dJIGimbalAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("FirmwareVersion")
    public void Illlllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.GIMBAL);
        dataCommonGetVersion0.setDeviceModel(this.dTr());
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalAbstraction lZA;
            final DataCommonGetVersion lZE;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Illlllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("PitchControllerMaxSpeed")
    public void Illllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void Illlllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllllllllllllll(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("YawControllerSmoothingFactor")
    public void Kk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    @Setter("PitchControllerSmoothingFactor")
    public void Kkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void Kkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("YawSmoothTrackDeadband")
    public void Kkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void Kkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("RestoreFactorySettings")
    public void Ssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataGimbalResetUserParams)DataGimbalResetUserParams.getInstance().setReceiverId(this.dTr(), DataGimbalResetUserParams.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                this.val$callback.onFails(dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    protected Number Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey capabilityKey0) {
    }

    @Action("FineTuneYawInDegrees")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
        if(f <= 2.0f && f >= -2.0f) {
            ((DataGimbalRollFinetune)DataGimbalRollFinetune.getInstance().setReceiverId(this.dTr(), DataGimbalRollFinetune.class)).setFineTuneValue(((byte)(((int)(f * 10.0f))))).setFineTuneAxis(FineTuneAxis.YAW).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    protected ReturnCenterCmd Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Axis axis0, ResetDirection resetDirection0) {
    }

    protected Number Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey capabilityKey0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BalanceTestResult balanceTestResult0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Number number2) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGimbalAbstraction dJIGimbalAbstraction0, int v) {
    }

    private Attitude Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalGetPushParams dataGimbalGetPushParams0, int v) {
    }

    protected DJIParamMinMaxCapability Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIParamCapability dJIParamCapability0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, SettingParamCmd dJIGimbalAbstraction$SettingParamCmd0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.2 implements Runnable {
            final DJIGimbalAbstraction lZA;
            final SettingParamCmd lZC;
            final int lZz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.2(DJIGimbalAbstraction dJIGimbalAbstraction0, SettingParamCmd dJIGimbalAbstraction$SettingParamCmd0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
                for(int v = 0; v < 5; ++v) {
                    try {
                        Thread.sleep(200L);
                        CountDownLatch countDownLatch0 = new CountDownLatch(1);
                        this.lZA.lZn = countDownLatch0;
                        dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.2.1 dJIGimbalAbstraction$2$10 = new DefaultGetInnerCallback(null, null) {
                            final dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.2 lZD;

                            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$DefaultGetInnerCallback
                            public void onFails(DJIError dJIError0) {
                            }

                            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$DefaultGetInnerCallback
                            public void onSuccess(Object object0) {
                            }
                        };
                        this.lZA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lZC, dJIGimbalAbstraction$2$10);
                        this.lZA.lZn.await(1L, TimeUnit.SECONDS);
                        if(this.lZA.lZm == this.lZz) {
                            this.val$callback.onSuccess(Integer.valueOf(this.lZA.lZm));
                            return;
                        }
                        if(v == 4) {
                            this.val$callback.onFails(DJIError.COMMON_TIMEOUT);
                            return;
                        }
                    }
                    catch(InterruptedException interruptedException0) {
                        DJILog.e("DJIGimbalAbstraction", DJILog.exceptionToString(interruptedException0), new Object[0]);
                    }
                }
            }
        }


        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.1 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final int lZz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.1(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(this.lZA.lZm != this.lZz) {
                    DJIError dJIError0 = DJIGimbalError.getDJIError(ccode0);
                    this.val$callback.onFails(dJIError0);
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Attitude attitude0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BalanceTestResult balanceTestResult0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey capabilityKey0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey capabilityKey0, Number number0, Number number1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey capabilityKey0, boolean z) {
        if(this.lZy == null) {
            this.dVa();
        }
        if(DJIParamMinMaxCapability.class.equals(capabilityKey0.capabilityClass())) {
            this.lZy.put(capabilityKey0, new DJIParamMinMaxCapability(z, ((int)0), ((int)0)));
            return;
        }
        this.lZy.put(capabilityKey0, new DJIParamCapability(z));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalMode gimbalMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.5 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.5(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MovementSettingsProfile movementSettingsProfile0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("ControllerMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControllerMode controllerMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Axis axis0, ResetDirection resetDirection0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.7 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.7(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, MotorControlPreset motorControlPreset0) {
    }

    @Action("Rotate")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Rotation rotation0) {
        if(rotation0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIGimbalError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(rotation0.getMode() == null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(rotation0.getPitch() != 3.402823E+38f && !((DJIParamCapability)this.lZy.get(CapabilityKey.ADJUST_PITCH)).isSupported() || rotation0.getRoll() != 3.402823E+38f && !((DJIParamCapability)this.lZy.get(CapabilityKey.ADJUST_ROLL)).isSupported() || rotation0.getYaw() != 3.402823E+38f && !((DJIParamCapability)this.lZy.get(CapabilityKey.ADJUST_YAW)).isSupported()) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(rotation0.getMode() != RotationMode.ABSOLUTE_ANGLE && rotation0.getMode() != RotationMode.RELATIVE_ANGLE) {
            if(rotation0.getMode() == RotationMode.SPEED) {
                this.dVe();
                int v = rotation0.getPitch() == 3.402823E+38f ? 0 : ((int)(rotation0.getPitch() * 10.0f));
                int v1 = rotation0.getRoll() == 3.402823E+38f ? 0 : ((int)(rotation0.getRoll() * 10.0f));
                int v2 = rotation0.getYaw() == 3.402823E+38f ? 0 : ((int)(rotation0.getYaw() * 10.0f));
                DataGimbalSpeedControl.getInstance().setPitch(v);
                DataGimbalSpeedControl.getInstance().setRoll(v1);
                DataGimbalSpeedControl.getInstance().setYaw(v2);
                DataGimbalSpeedControl.getInstance().setPermission(v != 0 || v1 != 0 || v2 != 0);
                DataGimbalSpeedControl.getInstance().setReceiverId(this.dTr());
                if((DataOnboardGetPushMixInfo.getInstance().isGetted()) && (DataOnboardGetPushMixInfo.getInstance().isSimultaneousControlGimbal()) || (DataOnboardGetPushDualGimbals.getInstance().isGetted()) && (DataOnboardGetPushDualGimbals.getInstance().isGimbalBehaviorBoth())) {
                    if((DataOnboardGetPushMixInfo.getInstance().isGetted()) && (DataOnboardGetPushMixInfo.getInstance().isSimultaneousControlGimbal())) {
                        DataGimbalSpeedControl.getInstance().setReceiverId(0);
                    }
                    DataGimbalSpeedControl.getInstance().setMultiControl(true);
                }
                else {
                    DataGimbalSpeedControl.getInstance().setMultiControl(false);
                }
                DataGimbalSpeedControl.getInstance().start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                    final DJIGimbalAbstraction lZA;
                    final InnerCallback val$callback;

                    {
                        DJIGimbalAbstraction.this = dJIGimbalAbstraction0;
                        this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
            }
            return;
        }
        this.dVe();
        double f = rotation0.getTime() > 25.5 ? 25.5 : rotation0.getTime();
        if((f < 0.1)) {
            f = 0.1;
        }
        DataGimbalAbsAngleControl dataGimbalAbsAngleControl0 = DataGimbalAbsAngleControl.getInstance().setControlMode(true);
        dataGimbalAbsAngleControl0.setPitch(0);
        dataGimbalAbsAngleControl0.setRoll(0);
        dataGimbalAbsAngleControl0.setYaw(0);
        if(rotation0.getPitch() == 3.402823E+38f) {
            dataGimbalAbsAngleControl0.setPitchInvalid(true);
        }
        else if(rotation0.getMode() == RotationMode.ABSOLUTE_ANGLE) {
            float f1 = rotation0.getPitch();
            if(f1 >= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_PITCH).intValue()) && f1 <= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_PITCH).intValue())) {
                dataGimbalAbsAngleControl0.setPitch(((short)(((int)(f1 * 10.0f)))));
                dataGimbalAbsAngleControl0.setPitchInvalid(false);
                dataGimbalAbsAngleControl0.setControlMode(true);
                goto label_53;
            }
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        else if(rotation0.getMode() == RotationMode.RELATIVE_ANGLE) {
            dataGimbalAbsAngleControl0.setPitch(((short)(((int)(rotation0.getPitch() * 10.0f)))));
            dataGimbalAbsAngleControl0.setPitchInvalid(false);
            dataGimbalAbsAngleControl0.setControlMode(false);
        }
    label_53:
        if(rotation0.getRoll() == 3.402823E+38f) {
            dataGimbalAbsAngleControl0.setRollInvalid(true);
        }
        else if(rotation0.getMode() == RotationMode.ABSOLUTE_ANGLE) {
            float f2 = rotation0.getRoll();
            if(f2 >= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_ROLL).intValue()) && f2 <= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_ROLL).intValue())) {
                dataGimbalAbsAngleControl0.setRoll(((short)(((int)(f2 * 10.0f)))));
                dataGimbalAbsAngleControl0.setRollInvalid(false);
                dataGimbalAbsAngleControl0.setControlMode(true);
                goto label_70;
            }
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        else if(rotation0.getMode() == RotationMode.RELATIVE_ANGLE) {
            dataGimbalAbsAngleControl0.setRoll(((short)(((int)(rotation0.getRoll() * 10.0f)))));
            dataGimbalAbsAngleControl0.setRollInvalid(false);
            dataGimbalAbsAngleControl0.setControlMode(false);
        }
    label_70:
        if(rotation0.getYaw() == 3.402823E+38f) {
            dataGimbalAbsAngleControl0.setYawInvalid(true);
        }
        else if(rotation0.getMode() == RotationMode.ABSOLUTE_ANGLE) {
            float f3 = rotation0.getYaw();
            if(f3 >= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_YAW).intValue()) && f3 <= ((float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_YAW).intValue())) {
                dataGimbalAbsAngleControl0.setYaw(((short)(((int)(f3 * 10.0f)))));
                dataGimbalAbsAngleControl0.setYawInvalid(false);
                dataGimbalAbsAngleControl0.setControlMode(true);
                goto label_87;
            }
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        else if(rotation0.getMode() == RotationMode.RELATIVE_ANGLE) {
            dataGimbalAbsAngleControl0.setYaw(((short)(((int)(rotation0.getYaw() * 10.0f)))));
            dataGimbalAbsAngleControl0.setYawInvalid(false);
            dataGimbalAbsAngleControl0.setControlMode(false);
        }
    label_87:
        dataGimbalAbsAngleControl0.setOvertime(((int)(f * 10.0)));
        dataGimbalAbsAngleControl0.setReceiverId(this.dTr());
        dataGimbalAbsAngleControl0.start();
        CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingParamCmd dJIGimbalAbstraction$SettingParamCmd0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.3 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final SettingParamCmd lZC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.3(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SettingParamCmd dJIGimbalAbstraction$SettingParamCmd0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Number number2, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bP(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("ResetGimbal")
    public void bQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.cm(dJISDKCacheHWAbstraction$InnerCallback0)) {
            ((DataSpecialControl)DataSpecialControl.getInstance().resetGimbal().setReceiverId(this.dTr(), DataSpecialControl.class)).start(20L);
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
        }
    }

    public void bR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.8 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.8(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bS(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.11 implements DJIDataCallBack {
            final DJIGimbalAbstraction lZA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.11(DJIGimbalAbstraction dJIGimbalAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("PitchSmoothTrackEnabled")
    public void bT(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void bU(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bV(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bW(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bX(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bZ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ca(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cb(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ce(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cf(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cg(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ch(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("MotorEnabled")
    public void ci(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIGimbalError.COMMON_UNSUPPORTED);
    }

    public void cj(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ck(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void cl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean cm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dSh() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("", this.AY("DisplayName"));
    }

    protected int dTr() {
    }

    protected void dVa() {
        this.lZy = new HashMap();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_PITCH);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_YAW);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_ROLL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_RANGE_EXTENSION);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_CONTROLLER_SPEED_COEFFICIENT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_CONTROLLER_SPEED_COEFFICIENT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_CONTROLLER_MAX_SPEED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_CONTROLLER_MAX_SPEED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_CONTROLLER_SMOOTHING_FACTOR);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_CONTROLLER_SMOOTHING_FACTOR);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_CONTROLLER_DEADBAND);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_CONTROLLER_DEADBAND);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_SMOOTH_TRACK_ENABLED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_SMOOTH_TRACK_ENABLED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_SMOOTH_TRACK_ACCELERATION);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_SMOOTH_TRACK_ACCELERATION);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_SMOOTH_TRACK_SPEED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_SMOOTH_TRACK_SPEED);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_SMOOTH_TRACK_DEADBAND);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_SMOOTH_TRACK_DEADBAND);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_UP_ENDPOINT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_DOWN_ENDPOINT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_LEFT_ENDPOINT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_RIGHT_ENDPOINT);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_MOTOR_CONTROL_STIFFNESS);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_MOTOR_CONTROL_STIFFNESS);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ROLL_MOTOR_CONTROL_STIFFNESS);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_MOTOR_CONTROL_STRENGTH);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_MOTOR_CONTROL_STRENGTH);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ROLL_MOTOR_CONTROL_STRENGTH);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_MOTOR_CONTROL_GYRO_FILTERING_FACTOR);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_MOTOR_CONTROL_GYRO_FILTERING_FACTOR);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ROLL_MOTOR_CONTROL_GYRO_FILTERING_FACTOR);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_MOTOR_CONTROL_PRE_CONTROL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.YAW_MOTOR_CONTROL_PRE_CONTROL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ROLL_MOTOR_CONTROL_PRE_CONTROL);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.MOVEMENT_SETTINGS);
    }

    public void dVb() {
    }

    protected void dVc() {
    }

    protected boolean dVd() {
    }

    protected void dVe() {
    }

    protected boolean dVf() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        this.Illlllllllllllllllllll(null);
        this.dVb();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public Attitude getAttitudeInDegrees() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected String getDisplayName() {
    }

    protected int getExpectedSenderIdByIndex() {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushStabilizationState dataEyeGetPushStabilizationState0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushParams dataGimbalGetPushParams0) {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushUserParams dataGimbalGetPushUserParams0) {
    }

    protected void vB(boolean z) {
    }

    class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction.13 {
        static final int[] kcu;
        static final int[] lZB;

        static {
        }
    }

}

