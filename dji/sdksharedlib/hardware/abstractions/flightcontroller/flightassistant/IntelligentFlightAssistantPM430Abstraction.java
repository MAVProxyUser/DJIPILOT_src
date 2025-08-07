package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.airlink.CameraVideoStream;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeGetPerceptionGesture;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingInformation;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingState;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus;
import dji.midware.data.model.P3.DataPerceptionOmniSetRadarDistance.DirectionType;
import dji.midware.data.model.P3.DataPerceptionOmniSetRadarDistance.ParamType;
import dji.midware.data.model.P3.DataPerceptionOmniSetRadarDistance;
import dji.midware.data.model.P3.DataPerceptionPushOmniAvoidanceStatus;
import dji.midware.data.model.P3.DataPerceptionPushRadarBirdViewDistance;
import dji.midware.data.model.P3.DataSingleVisualParam.ParamCmdId;
import dji.midware.data.model.P3.DataSingleVisualParam;
import dji.midware.data.model.P3.DataTOFObstacleAvoidanceInfo;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.liveview.DataStreamSource;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class IntelligentFlightAssistantPM430Abstraction extends IntelligentFlightAssistantInspire2Abstraction {
    private static final String TAG;
    private ArrayList lXT;
    private ArrayList lXU;
    private ArrayList lXV;
    public static final float lXW;
    public static final float lXX;
    public static final float lXY;
    public static final float lXZ;
    public static final float lYa;
    public static final float lYb;
    public static final float lYc;
    public static final float lYd;

    public void Illllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.14 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.14(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("OmniVerticalAvoidanceEnable")
    public void Illllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.10 intelligentFlightAssistantPM430Abstraction$100 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0, z) {
            final boolean cPN;
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        ArrayList arrayList0 = this.lXT;
        if(arrayList0 == null) {
            this.Kkkkkkkkkkkkkkkkkkkkkk(new -..Lambda.IntelligentFlightAssistantPM430Abstraction.NZ8bSv7IEC8EPUvmefb4HV8zq2M(this, z, intelligentFlightAssistantPM430Abstraction$100, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, z, true, intelligentFlightAssistantPM430Abstraction$100);
    }

    public void Illlllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.8 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("OmniHorizontalAvoidanceEnable")
    public void Illllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.6 intelligentFlightAssistantPM430Abstraction$60 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0, z) {
            final boolean cPN;
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        ArrayList arrayList0 = this.lXV;
        if(arrayList0 == null) {
            this.Kkkkkkkkkkkkkkkkkkkkkk(new -..Lambda.IntelligentFlightAssistantPM430Abstraction.K4tRcK2y6OqefxW1Yhyemkpwqns(this, z, intelligentFlightAssistantPM430Abstraction$60, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, z, false, intelligentFlightAssistantPM430Abstraction$60);
    }

    public void Kkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.23 implements DJIDataCallBack {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.23(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getFlightControllerKey("FirmwareVersion"), new DJIGetCallback(commonCallbacks$CompletionCallback0) {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final CompletionCallback val$callback;

            {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = commonCallbacks$CompletionCallback0;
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

    public void Wwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.20 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.20(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void Wwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.13 intelligentFlightAssistantPM430Abstraction$130 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        ArrayList arrayList0 = this.lXU;
        if(arrayList0 == null) {
            this.Kkkkkkkkkkkkkkkkkkkkkk(new -..Lambda.IntelligentFlightAssistantPM430Abstraction.KhwtFn90TnkX-zsAWrmOC5jUnFM(this, intelligentFlightAssistantPM430Abstraction$130, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, intelligentFlightAssistantPM430Abstraction$130);
    }

    @Setter("OmniUpAvoidanceDistance")
    public void Wwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!DJISDKCacheProductConfigManager.getInstance().Bz("UpAvoidanceDistance")) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        if(f >= 1.0f && f <= 10.0f) {
            DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("UpAvoidanceDistance", Float.valueOf(f), new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
                final IntelligentFlightAssistantPM430Abstraction lYe;
                final InnerCallback val$callback;

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_INVALID);
    }

    public void Wwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.16 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.16(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("OmniUpRadarDistance")
    public void Wwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(f >= 1.1f && f <= 30.0f) {
            new DataPerceptionOmniSetRadarDistance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType.Set).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectionType.Up).OU(((int)(f * 100.0f))).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_INVALID);
    }

    public void Wwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.12 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;
            final boolean val$enabled;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.12(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.val$enabled = z;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
        return fillLightMode0 == FillLightMode.AUTO || fillLightMode0 == FillLightMode.ON || fillLightMode0 == FillLightMode.OFF;
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lXV, z, false, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback1.onFails(dJIError0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.1 implements DJIDataCallBack {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getMultiRcAuthLockError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lXT, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback1.onFails(dJIError0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, boolean z, boolean z1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            if(!DJISDKCacheProductConfigManager.getInstance().Kkkkkkkkkkkkkkkkkk(arrayList0)) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
                return;
            }
            if(z) {
                arrayList0 = (ArrayList)arrayList0.clone();
                if(z1) {
                    arrayList0.add("RoofAvoidance");
                }
                else {
                    arrayList0.add("HorizontalAvoidanceEnabled");
                }
            }
            ArrayList arrayList1 = new ArrayList(arrayList0.size());
            for(int v = 0; v < arrayList0.size(); ++v) {
                arrayList1.add(Integer.valueOf(((int)z)));
            }
            DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, arrayList1, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lXU, z, true, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback1.onFails(dJIError0);
    }

    @Action("SetMultiTrackingEnabledWithVideoSource")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CameraVideoStream cameraVideoStream0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.MULTI_TRACKING).setMultiTrackEnabled(true).setCameraVideoStream(new DataStreamSource(cameraVideoStream0.cWo().value(), cameraVideoStream0.cWq(), cameraVideoStream0.cWp().value())).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void bg(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.2 implements DJIDataCallBack {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistantPM430Abstraction.this = intelligentFlightAssistantPM430Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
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

    public void bh(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.3 implements DJIDataCallBack {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final DataPerceptionOmniSetRadarDistance lYf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.3(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, DataPerceptionOmniSetRadarDistance dataPerceptionOmniSetRadarDistance0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bi(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.4 implements DJIDataCallBack {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final DataPerceptionOmniSetRadarDistance lYf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.4(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, DataPerceptionOmniSetRadarDistance dataPerceptionOmniSetRadarDistance0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("OmniDownRadarDistance")
    public void bj(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataPerceptionOmniSetRadarDistance dataPerceptionOmniSetRadarDistance0 = new DataPerceptionOmniSetRadarDistance();
        dataPerceptionOmniSetRadarDistance0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType.Get).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectionType.Down).start(new DJIDataCallBack(dataPerceptionOmniSetRadarDistance0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final DataPerceptionOmniSetRadarDistance lYf;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("OmniHorizontalAvoidanceEnable")
    public void bk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.7 intelligentFlightAssistantPM430Abstraction$70 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        ArrayList arrayList0 = this.lXV;
        if(arrayList0 == null) {
            this.Kkkkkkkkkkkkkkkkkkkkkk(new -..Lambda.IntelligentFlightAssistantPM430Abstraction.x2WRtS3qoPISyM8xCybEsMRzK04(this, intelligentFlightAssistantPM430Abstraction$70, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0, intelligentFlightAssistantPM430Abstraction$70);
    }

    public void bl(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.9 implements DJISDKCacheCommonMergeCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.9(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.11 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.11(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bn(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.17 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.17(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                if(((object0 instanceof ArrayList)) && ((ArrayList)object0).size() > 0 && ((((ArrayList)object0).get(0) instanceof ParamInfo))) {
                    Float float0 = ((ParamInfo)((ArrayList)object0).get(0)).value.floatValue();
                    CallbackUtils.onSuccess(this.val$callback, float0);
                }
            }
        }

    }

    public void bo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.19 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.19(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bp(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.21 implements InnerCallback {
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.21(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bq(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.22 implements DJIDataCallBack {
            final DataEyeGetPerceptionGesture lXL;
            final IntelligentFlightAssistantPM430Abstraction lYe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPM430Abstraction.22(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, DataEyeGetPerceptionGesture dataEyeGetPerceptionGesture0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void destroy() {
    }

    public static void lambda$K4tRcK2y6OqefxW1Yhyemkpwqns(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public static void lambda$KhwtFn90TnkX-zsAWrmOC5jUnFM(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public static void lambda$NZ8bSv7IEC8EPUvmefb4HV8zq2M(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        intelligentFlightAssistantPM430Abstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, dJISDKCacheHWAbstraction$InnerCallback0, dJISDKCacheHWAbstraction$InnerCallback1, dJIError0);
    }

    public static void lambda$TJ763gTpzagpCLTIAG0iBDn6IGU(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public static void lambda$rCJeP-KviBF5MAt9sGYNWfBBO7E(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public static void lambda$x2WRtS3qoPISyM8xCybEsMRzK04(IntelligentFlightAssistantPM430Abstraction intelligentFlightAssistantPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        intelligentFlightAssistantPM430Abstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, dJISDKCacheHWAbstraction$InnerCallback1, dJIError0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
        super.onEvent3BackgroundThread(dataEyeGetPushException0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isMultiQuickShotEnabled()), KeyHelper.getIntelligentFlightAssistantKey("IsMultiQuickShotEnabled"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isMultiTrackingEnabled()), KeyHelper.getIntelligentFlightAssistantKey("IsMultiTrackingEnabled"));
    }

    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingInformation dataEyeGetPushMultiTrackingInformation0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingState dataEyeGetPushMultiTrackingState0) {
    }

    public void onEvent3BackgroundThread(DataGetPushMultiRcAuthOwnerStatus dataGetPushMultiRcAuthOwnerStatus0) {
    }

    public void onEvent3BackgroundThread(DataPerceptionPushOmniAvoidanceStatus dataPerceptionPushOmniAvoidanceStatus0) {
    }

    public void onEvent3BackgroundThread(DataPerceptionPushRadarBirdViewDistance dataPerceptionPushRadarBirdViewDistance0) {
    }

    public void onEvent3BackgroundThread(DataTOFObstacleAvoidanceInfo dataTOFObstacleAvoidanceInfo0) {
    }
}

