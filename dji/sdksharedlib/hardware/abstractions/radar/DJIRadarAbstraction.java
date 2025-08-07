package dji.sdksharedlib.hardware.abstractions.radar;

import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.model.P3.DataRadarObstacleAvoidanceInfo;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIRadarAbstraction extends DJISDKCacheHWAbstraction {
    private static final String TAG;
    private String mch;

    static {
    }

    private boolean Bg(String s) {
    }

    @Setter("RadarHorizontalObstacleAvoidanceEnabled")
    public void IIllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.3 dJIRadarAbstraction$30 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0, z) {
            final boolean cPN;
            final DJIRadarAbstraction mci;
            final InnerCallback val$callback;

            {
                DJIRadarAbstraction.this = dJIRadarAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.cPN = z;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        if(this.mch == null) {
            this.Kkkkkkkkkkkkkkkkkkkkk(new -..Lambda.DJIRadarAbstraction.AKsj2hKN_amvtk8FsIHEPUhmNxk(this, z, dJIRadarAbstraction$30, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RadarHorizontalObstacleAvoidanceEnabled", z, false, dJIRadarAbstraction$30);
    }

    @Setter("RadarUpwardsObstacleAvoidanceEnabled")
    public void IIlllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.1 dJIRadarAbstraction$10 = new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0, z) {
            final boolean cPN;
            final DJIRadarAbstraction mci;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        };
        if(this.mch == null) {
            this.Kkkkkkkkkkkkkkkkkkkkk(new -..Lambda.DJIRadarAbstraction.xcENpdxPzmyfJTQgZ0dup6AMAdU(this, z, dJIRadarAbstraction$10, dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RadarUpwardsObstacleAvoidanceEnabled", z, true, dJIRadarAbstraction$10);
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getFlightControllerKey("FirmwareVersion"), new DJIGetCallback(commonCallbacks$CompletionCallback0) {
            final DJIRadarAbstraction mci;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                this.val$callback.onResult(dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
        if(dJIError0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RadarUpwardsObstacleAvoidanceEnabled", z, true, dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback1.onFails(dJIError0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRadarAbstraction dJIRadarAbstraction0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
        if(DataRadarObstacleAvoidanceInfo.getInstance().isGetted()) {
            this.onRadarInfoEvent(DataRadarObstacleAvoidanceInfo.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void dh(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.2 implements InnerCallback {
            final DJIRadarAbstraction mci;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.2(DJIRadarAbstraction dJIRadarAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void di(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.4 implements InnerCallback {
            final DJIRadarAbstraction mci;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.radar.DJIRadarAbstraction.4(DJIRadarAbstraction dJIRadarAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public static void lambda$AKsj2hKN_amvtk8FsIHEPUhmNxk(DJIRadarAbstraction dJIRadarAbstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public static void lambda$xcENpdxPzmyfJTQgZ0dup6AMAdU(DJIRadarAbstraction dJIRadarAbstraction0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback1, DJIError dJIError0) {
    }

    public void onRadarInfoEvent(DataRadarObstacleAvoidanceInfo dataRadarObstacleAvoidanceInfo0) {
    }
}

