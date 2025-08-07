package dji.sdk.gimbal;

import dji.common.error.DJIError;
import dji.common.gimbal.Axis;
import dji.common.gimbal.EndpointDirection;
import dji.common.gimbal.MotorControlPreset;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.LatchHelper;
import dji.internal.util.Util;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataGimbalPushBatteryInfo;
import dji.midware.data.model.P3.DataGimbalSetUserParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class RoninMXGimbal extends HandheldGimbal {
    public static final String TAG;
    private static BatteryChargeRemainingCallback lGO;
    private static int lGP;
    private LatchHelper lGQ;
    private boolean lGR;
    private final String lGS;

    static LatchHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoninMXGimbal roninMXGimbal0) {
        return roninMXGimbal0.lGQ;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoninMXGimbal roninMXGimbal0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoninMXGimbal roninMXGimbal0, boolean z) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void applyMotorControlPreset(MotorControlPreset motorControlPreset0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "ApplyMotorControlPreset", motorControlPreset0, Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    // String Decryptor: 1 succeeded, 0 failed
    static int cNa() {
    }

    private void dOm() {

        class dji.sdk.gimbal.RoninMXGimbal.3 implements Runnable {
            final RoninMXGimbal lGT;

            dji.sdk.gimbal.RoninMXGimbal.3(RoninMXGimbal roninMXGimbal0) {
            }

            @Override
            public void run() {

                class dji.sdk.gimbal.RoninMXGimbal.3.1 implements DJIDataCallBack {
                    final dji.sdk.gimbal.RoninMXGimbal.3 lGU;

                    dji.sdk.gimbal.RoninMXGimbal.3.1(dji.sdk.gimbal.RoninMXGimbal.3 roninMXGimbal$30) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    private void dOn() {
    }

    private void dOo() {

        class dji.sdk.gimbal.RoninMXGimbal.4 implements Runnable {
            final RoninMXGimbal lGT;

            dji.sdk.gimbal.RoninMXGimbal.4(RoninMXGimbal roninMXGimbal0) {
            }

            @Override
            public void run() {

                class dji.sdk.gimbal.RoninMXGimbal.4.1 implements DJIDataCallBack {
                    final dji.sdk.gimbal.RoninMXGimbal.4 lGV;

                    dji.sdk.gimbal.RoninMXGimbal.4.1() {
                        dji.sdk.gimbal.RoninMXGimbal.4.this = roninMXGimbal$40;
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
        }

    }

    private void dOp() {
    }

    static BatteryChargeRemainingCallback dOq() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getControllerDeadband(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void getControllerSmoothingFactor(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void getControllerSpeedCoefficient(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getEndpoint(EndpointDirection endpointDirection0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMotorControlGyroFilteringFactor(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMotorControlPreControl(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMotorControlStiffness(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMotorControlStrength(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        switch(dji.sdk.gimbal.RoninMXGimbal.5.lGW[axis0.ordinal()]) {
            case 1: {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "PitchMotorControlStrength", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
                return;
            }
            case 2: {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "YawMotorControlStrength", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
                return;
            }
            case 3: {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "RollMotorControlStrength", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getMotorEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalPushBatteryInfo dataGimbalPushBatteryInfo0) {
        if(RoninMXGimbal.lGO != null) {
            RoninMXGimbal.lGP = dataGimbalPushBatteryInfo0.duH();
            CallbackThreadMgr.post(new Runnable() {
                final RoninMXGimbal lGT;

                @Override
                public void run() {
                    RoninMXGimbal.dOq().onUpdate(0);
                }
            });
        }
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setBatteryChargeRemainingCallback(BatteryChargeRemainingCallback gimbal$BatteryChargeRemainingCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setControllerDeadband(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void setControllerSmoothingFactor(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void setControllerSpeedCoefficient(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        switch(dji.sdk.gimbal.RoninMXGimbal.5.lGW[axis0.ordinal()]) {
            case 1: {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "PitchControllerSpeedCoefficient", Integer.valueOf(v), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
                return;
            }
            case 2: {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "YawControllerSpeedCoefficient", Integer.valueOf(v), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
                return;
            }
            case 3: {
                CallbackUtils.onFailure(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setEndpoint(EndpointDirection endpointDirection0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMotorControlGyroFilteringFactor(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMotorControlPreControl(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMotorControlStiffness(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMotorControlStrength(Axis axis0, int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setMotorEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "MotorEnabled", Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void startBalanceTest(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.HandheldGimbal
    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
        new DataGimbalSetUserParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("system_calc", Integer.valueOf(1)).start(new DJIDataCallBack(commonCallbacks$CompletionCallback0) {
            final RoninMXGimbal lGT;
            final CompletionCallback val$callback;

            {
                RoninMXGimbal.this = roninMXGimbal0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
                RoninMXGimbal.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RoninMXGimbal.this);
            }
        });
    }

    class dji.sdk.gimbal.RoninMXGimbal.5 {
        static final int[] lGW;
        static final int[] lGX;
        static final int[] lGY;

        static {
        }
    }

}

