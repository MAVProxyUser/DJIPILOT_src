package dji.sdk.mission.panorama;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.mission.StateHelper;
import dji.common.mission.panorama.PanoramaMissionEvent;
import dji.common.mission.panorama.PanoramaMissionExecutionState;
import dji.common.mission.panorama.PanoramaMissionState;
import dji.common.mission.panorama.PanoramaMode;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.mission.abstraction.AbstractionDataHolder;
import dji.internal.mission.abstraction.panorama.PanoramaAbstractionDataHolder;
import dji.internal.mission.abstraction.panorama.PanoramaMissionAbstraction;
import dji.log.DJILog;
import dji.sdk.camera.Camera;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.rx.Subscription;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class PanoramaMissionOperator {
    private static final String TAG;
    private PanoramaMissionAbstraction abstraction;
    private CountDownLatch getMediaCDL;
    private DJIError getMediaError;
    private AtomicBoolean isFetchingMediaFile;
    private final Map listenerToSubscriptionMap;

    public PanoramaMissionOperator() {
        this.isFetchingMediaFile = new AtomicBoolean(false);
        this.listenerToSubscriptionMap = new ConcurrentHashMap();
        this.abstraction = new PanoramaMissionAbstraction();
    }

    static AtomicBoolean access$000(PanoramaMissionOperator panoramaMissionOperator0) {
    }

    static void access$100(PanoramaMissionOperator panoramaMissionOperator0, Camera camera0, MediaManager mediaManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static DJIError access$202(PanoramaMissionOperator panoramaMissionOperator0, DJIError dJIError0) {
        panoramaMissionOperator0.getMediaError = dJIError0;
        return dJIError0;
    }

    static CountDownLatch access$300(PanoramaMissionOperator panoramaMissionOperator0) {
        return panoramaMissionOperator0.getMediaCDL;
    }

    static void access$400(PanoramaMissionOperator panoramaMissionOperator0, CountDownLatch countDownLatch0) {
    }

    public void addListener(PanoramaMissionOperatorListener panoramaMissionOperatorListener0) {
    }

    private void cdlAwait(CountDownLatch countDownLatch0, int v, int v1) {
    }

    private void cdlCountDown(CountDownLatch countDownLatch0) {
        countDownLatch0.countDown();
    }

    public void destroy() {
        this.abstraction.destroy();
        this.removeAllListeners();
    }

    public PanoramaMissionState getCurrentState() {
    }

    public void getRecentPanoramaMediaFile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.mission.panorama.PanoramaMissionOperator.1 implements Runnable {
            final CompletionCallbackWith val$callback;
            final Camera val$camera;
            final MediaManager val$mediaManager;

            dji.sdk.mission.panorama.PanoramaMissionOperator.1(PanoramaMissionOperator panoramaMissionOperator0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, Camera camera0, MediaManager mediaManager0) {
            }

            @Override
            public void run() {
                if(!PanoramaMissionOperator.access$000(PanoramaMissionOperator.this).compareAndSet(false, true)) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, DJICameraError.COMMON_SYSTEM_BUSY);
                    return;
                }
                PanoramaMissionOperator.access$100(PanoramaMissionOperator.this, this.val$camera, this.val$mediaManager, this.val$callback);
            }
        }

    }

    public void lambda$addListener$0$PanoramaMissionOperator(PanoramaMissionOperatorListener panoramaMissionOperatorListener0, PanoramaAbstractionDataHolder panoramaAbstractionDataHolder0) {
    }

    static void lambda$notifyListener$1(PanoramaMissionOperatorListener panoramaMissionOperatorListener0, PanoramaMissionEvent panoramaMissionEvent0) {
    }

    public void lambda$tryFetchMediaFile$2$PanoramaMissionOperator(MediaManager mediaManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJIError dJIError0) {
        if(dJIError0 == null) {
            List list0 = mediaManager0.dOL();
            if(list0 != null && list0.size() > 0) {
                for(int v = list0.size() - 1; v >= 0; --v) {
                    DJILog.d("PanoramaMissionOperator", "Pano get media file fetch success: id : " + ((MediaFile)list0.get(v)).getIndex(), true, true);
                    if(((MediaFile)list0.get(v)).getIndex() == this.abstraction.ddb()) {
                        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, list0.get(v));
                        break;
                    }
                }
                this.cdlCountDown(this.getMediaCDL);
                return;
            }
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.GET_REMOTE_MEDIA_FAILED);
            return;
        }
        this.getMediaError = dJIError0;
    }

    private void notifyListener(PanoramaMissionOperatorListener panoramaMissionOperatorListener0, AbstractionDataHolder abstractionDataHolder0) {
        CallbackThreadMgr.post(new -..Lambda.PanoramaMissionOperator.RMEOPyimx5_Z6JLVFhJwOM5DfUA(panoramaMissionOperatorListener0, new PanoramaMissionEvent(StateHelper.convertToPanoramaPublicState(abstractionDataHolder0.dbI()), StateHelper.convertToPanoramaPublicState(abstractionDataHolder0.dbJ()), ((PanoramaMissionExecutionState)abstractionDataHolder0.dbL()), abstractionDataHolder0.getError())));
    }

    public void removeAllListeners() {
        if(this.listenerToSubscriptionMap.size() > 0) {
            Iterator iterator0 = this.listenerToSubscriptionMap.entrySet().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Subscription subscription0 = (Subscription)((Map.Entry)object0).getValue();
                if(subscription0 != null && !subscription0.isUnsubscribed()) {
                    subscription0.unsubscribe();
                }
                iterator0.remove();
            }
        }
    }

    public void removeListener(PanoramaMissionOperatorListener panoramaMissionOperatorListener0) {
    }

    public void setup(PanoramaMode panoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startMission(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.abstraction.startMission(commonCallbacks$CompletionCallback0);
        MissionAnalytics.cXi();
    }

    public void stopMission(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void tryFetchMediaFile(Camera camera0, MediaManager mediaManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.getMediaCDL = new CountDownLatch(1);
        if(((CameraMode)CacheHelper.AC("Mode")) != CameraMode.MEDIA_DOWNLOAD) {
            dji.sdk.mission.panorama.PanoramaMissionOperator.2 panoramaMissionOperator$20 = new CompletionCallback() {
                @Override  // dji.common.util.CommonCallbacks$CompletionCallback
                public void onResult(DJIError dJIError0) {
                }
            };
            camera0.setMode(CameraMode.MEDIA_DOWNLOAD, panoramaMissionOperator$20);
            this.cdlAwait(this.getMediaCDL, 1000, 1000);
        }
        if(this.getMediaError != null) {
            DJILog.d("PanoramaMissionOperator", "Set camera mode error: " + this.getMediaError.getDescription(), true, true);
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, this.getMediaError);
            return;
        }
        this.getMediaCDL = new CountDownLatch(1);
        -..Lambda.PanoramaMissionOperator.HrO0k4ham8DGHe78CHWLj1acTEY -$$Lambda$PanoramaMissionOperator$HrO0k4ham8DGHe78CHWLj1acTEY0 = new -..Lambda.PanoramaMissionOperator.HrO0k4ham8DGHe78CHWLj1acTEY(this, mediaManager0, commonCallbacks$CompletionCallbackWith0);
        mediaManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation.SDCARD, -$$Lambda$PanoramaMissionOperator$HrO0k4ham8DGHe78CHWLj1acTEY0);
        this.cdlAwait(this.getMediaCDL, 0, 1000);
        this.isFetchingMediaFile.set(false);
        DJILog.d("PanoramaMissionOperator", "Pano get media file:  error: " + this.getMediaError, true, true);
        if(this.getMediaError != null) {
            DJILog.d("PanoramaMissionOperator", "Get media error: " + this.getMediaError.getDescription(), true, true);
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, this.getMediaError);
        }
    }
}

