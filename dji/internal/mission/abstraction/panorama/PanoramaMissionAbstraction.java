package dji.internal.mission.abstraction.panorama;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJIError;
import dji.common.mission.MissionEvent;
import dji.common.mission.MissionState;
import dji.common.mission.panorama.PanoramaMode;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.mission.abstraction.AbstractionDataHolder.Builder;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.BaseMissionAbstraction;
import dji.internal.mission.fsm.FiniteStateMachine;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushCurPanoFileName;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class PanoramaMissionAbstraction extends BaseMissionAbstraction {
    private static final String TAG;
    private CameraMode jDC;
    private ShootPhotoMode jDD;
    private static final int jDE;
    private AtomicBoolean jDF;
    private AtomicBoolean jDG;
    private PanoramaBuilder jDH;
    private CountDownLatch jDI;
    private DJIError jDJ;
    private int jrU;
    private long lastUpdateTime;
    private DJIParamAccessListener listener;

    private void Kkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.7 implements DJIDataCallBack {
            final PanoramaMissionAbstraction jDK;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.7(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jDK, dJIError0);
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jDK, PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jDK));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractionDataHolder abstractionDataHolder0) {
    }

    static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMode panoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.3 implements DJIDataCallBack {
            final PanoramaMissionAbstraction jDK;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.3(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.4 implements DJIDataCallBack {
            final PanoramaMissionAbstraction jDK;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.4(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.5 implements DJIDataCallBack {
            final PanoramaMissionAbstraction jDK;
            final PanoramaMode jDL;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.5(PanoramaMode panoramaMode0) {
                PanoramaMissionAbstraction.this = panoramaMissionAbstraction0;
                this.jDL = panoramaMode0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this, dJIError0);
                DJILog.d("Pano", "set pano mode failed: " + PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this).getDescription(), new Object[0]);
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this, PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this));
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this, PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction.this));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    static CameraMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, CameraMode settingsDefinitions$CameraMode0) {
    }

    static ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, DJIError dJIError0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, PanoramaMode panoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, CountDownLatch countDownLatch0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMissionAbstraction panoramaMissionAbstraction0, MissionState missionState0, Builder abstractionDataHolder$Builder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaMode panoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.2 implements Runnable {
            final PanoramaMissionAbstraction jDK;
            final PanoramaMode jDL;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.2(PanoramaMissionAbstraction panoramaMissionAbstraction0, CompletionCallback commonCallbacks$CompletionCallback0, PanoramaMode panoramaMode0) {
            }

            @Override
            public void run() {
                if(!PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jDK).compareAndSet(false, true)) {
                    CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_SYSTEM_BUSY);
                    return;
                }
                PanoramaMissionAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jDK, this.jDL, this.val$callback);
            }
        }

    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionState missionState0, MissionEvent missionEvent0) {
    }

    private void cdlAwait(CountDownLatch countDownLatch0, int v, int v1) {
    }

    private void cdlCountDown(CountDownLatch countDownLatch0) {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public FiniteStateMachine dbN() {
    }

    private void dcF() {
        if(DataCameraGetPushCurPanoFileName.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataCameraGetPushCurPanoFileName.getInstance());
        }
    }

    public int ddb() {
    }

    private static int ddc() {
    }

    @Override  // dji.internal.mission.abstraction.BaseMissionAbstraction
    public void destroy() {
    }

    public static int lambda$h1u3LMU25dm-L-Tg0Ns1GgzkGik() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushCurPanoFileName dataCameraGetPushCurPanoFileName0) {
    }

    public void reset() {
    }

    private void startListen() {
        DJIEventBusUtil.register(this);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, new String[]{"Mode", "ShootPhotoMode"});
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, "ModelName");
    }

    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.6 implements Runnable {
            final PanoramaMissionAbstraction jDK;
            final CompletionCallback val$callback;

            dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.6(CompletionCallback commonCallbacks$CompletionCallback0) {
                PanoramaMissionAbstraction.this = panoramaMissionAbstraction0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    class dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.1 implements DJIParamAccessListener {
        final PanoramaMissionAbstraction jDK;

        dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction.1(PanoramaMissionAbstraction panoramaMissionAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

