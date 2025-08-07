package dji.sdk.gimbal;

import dji.common.error.DJIError;
import dji.common.error.DJIGimbalError;
import dji.common.gimbal.Axis;
import dji.common.gimbal.MovementSettings.Callback;
import dji.common.gimbal.MovementSettings;
import dji.common.gimbal.MovementSettingsProfile;
import dji.common.handheldcontroller.ControllerMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataGimbalGetPushAutoCalibrationStatus;
import dji.midware.data.model.P3.DataGimbalGetPushUserParams;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;

public class HandheldGimbal extends Inspire1Gimbal {
    public static final int COMPONENT_INDEX;
    public static final String TAG;
    private DJIError calibrationError;
    private int lGB;
    private CountDownLatch lGC;
    private DJIParamAccessListener lGD;

    @Override  // dji.sdk.gimbal.AircraftGimbal
    protected void dOl() {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void destroy() {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getControllerMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.HandheldGimbal.9 implements DJIGetCallback {
            final HandheldGimbal lGE;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.HandheldGimbal.9(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                HandheldGimbal.this = handheldGimbal0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void getInvertedControlEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 == null) {
            return;
        }
        if(axis0 == Axis.YAW) {
            DJISDKCache.getInstance().getValue(new Builder().Bt("Gimbal").TQ(this.index).Bv("YawInvertedControlEnabled").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
                final HandheldGimbal lGE;
                final CompletionCallbackWith val$callback;

                @Override  // dji.sdksharedlib.listener.DJIGetCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJIGetCallback
                public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
                }
            });
            return;
        }
        DJISDKCache.getInstance().getValue(new Builder().Bt("Gimbal").TQ(this.index).Bv("PitchInvertedControlEnabled").dXB(), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final HandheldGimbal lGE;
            final CompletionCallbackWith val$callback;

            {
                HandheldGimbal.this = handheldGimbal0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void getMovementSettingsProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.HandheldGimbal.6 implements DJIGetCallback {
            final HandheldGimbal lGE;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.HandheldGimbal.6(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                HandheldGimbal.this = handheldGimbal0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((MovementSettingsProfile)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.gimbal.HandheldGimbal.15 implements DJIGetCallback {
            final HandheldGimbal lGE;
            final CompletionCallbackWith val$callback;

            dji.sdk.gimbal.HandheldGimbal.15(HandheldGimbal handheldGimbal0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                if(dJISDKCacheParamValue0 != null) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((String)dJISDKCacheParamValue0.getData()));
                    return;
                }
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJIGimbalError.RESULT_FAILED);
            }
        }

    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void getSmoothTrackEnabled(Axis axis0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 == null) {
            return;
        }
        DJISDKCacheKey dJISDKCacheKey0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(axis0, null, null, "PitchSmoothTrackEnabled", "YawSmoothTrackEnabled");
        if(dJISDKCacheKey0 == null) {
            commonCallbacks$CompletionCallbackWith0.onFailure(DJIGimbalError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCache.getInstance().getValue(dJISDKCacheKey0, new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final HandheldGimbal lGE;
            final CompletionCallbackWith val$callback;

            {
                HandheldGimbal.this = handheldGimbal0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
            }
        });
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public boolean isConnected() {
    }

    public void onEvent3BackgroundThread(DataGimbalGetPushAutoCalibrationStatus dataGimbalGetPushAutoCalibrationStatus0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void onEvent3MainThread(DataGimbalGetPushUserParams dataGimbalGetPushUserParams0) {

        class dji.sdk.gimbal.HandheldGimbal.3 implements Runnable {
            final HandheldGimbal lGE;
            final MovementSettings lGF;

            dji.sdk.gimbal.HandheldGimbal.3(MovementSettings movementSettings0) {
                HandheldGimbal.this = handheldGimbal0;
                this.lGF = movementSettings0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    protected void registerListener() {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    protected void removeListener() {
        DJISDKCache.getInstance().stopListening(this.lGD);
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setControllerMode(ControllerMode controllerMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.HandheldGimbal.8 implements DJISetCallback {
            final HandheldGimbal lGE;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.HandheldGimbal.8(HandheldGimbal handheldGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void setInvertedControlEnabled(Axis axis0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(axis0 == Axis.YAW) {
            DJISDKCache.getInstance().setValue(new Builder().Bt("Gimbal").TQ(this.index).Bv("YawInvertedControlEnabled").dXB(), Boolean.valueOf(z), new DJISetCallback(commonCallbacks$CompletionCallback0) {
                final HandheldGimbal lGE;
                final CompletionCallback val$callback;

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJISetCallback
                public void onSuccess() {
                }
            });
            return;
        }
        DJISDKCache.getInstance().setValue(new Builder().Bt("Gimbal").TQ(this.index).Bv("PitchInvertedControlEnabled").dXB(), Boolean.valueOf(z), new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final HandheldGimbal lGE;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void setMovementSettingsCallback(Callback movementSettings$Callback0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void setMovementSettingsProfile(MovementSettingsProfile movementSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.HandheldGimbal.5 implements DJISetCallback {
            final HandheldGimbal lGE;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.HandheldGimbal.5(HandheldGimbal handheldGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void setSmoothTrackEnabled(Axis axis0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.gimbal.Gimbal
    public void toggleSelfie(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.gimbal.HandheldGimbal.7 implements DJIActionCallback {
            final HandheldGimbal lGE;
            final CompletionCallback val$callback;

            dji.sdk.gimbal.HandheldGimbal.7(HandheldGimbal handheldGimbal0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.sdk.gimbal.HandheldGimbal.14 implements DJIParamAccessListener {
        final HandheldGimbal lGE;

        dji.sdk.gimbal.HandheldGimbal.14(HandheldGimbal handheldGimbal0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

