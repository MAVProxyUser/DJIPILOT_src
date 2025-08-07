package com.dji.industry.pilot.flightbase.liveshare.stream;

import android.media.MediaCodec.BufferInfo;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.domain.event.LiveVideoEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LiveVideoInfo;
import com.hwangjr.rxbus.RxBus;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.KeyManager;
import dji.keysdk.RemoteControllerKey;
import dji.keysdk.callback.GetCallback;
import dji.log.DJILog;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.natives.FPVController;
import dji.sdk.sdkmanager.DJISDKManager;
import djimrtc.natives.model.MRTCChannelConfig;
import djimrtc.natives.model.MRTCRealTimeTargetPointInfos;
import djimrtc.natives.receiver.MRTCPinPointEvent;
import djimrtc.natives.receiver.MRTCPlayEvent;
import djimrtc.natives.receiver.MRTCRegisterEvent;
import djimrtc.natives.receiver.MRTCVideoAttributeEvent;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

public class LiveShareStreamManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LiveShareType extends Enum {
        public static final enum LiveShareType DJI_CUSTOM_LIVE_SHARE;
        public static final enum LiveShareType DJI_PLATFORM_LIVE_SHARE;
        public static final enum LiveShareType GB_LIVE_SHARE;
        private static final LiveShareType[] dCs;
        private final int value;

        static {
        }

        private LiveShareType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType liveShareStreamManager$LiveShareType0) {
            return liveShareStreamManager$LiveShareType0.value;
        }

        public int getValue() {
            return this.value;
        }

        public static LiveShareType valueOf(String s) {
        }

        public static LiveShareType[] values() {
        }
    }

    static class SingletonHolder {
        private static LiveShareStreamManager dCt;

        static {
        }

        static LiveShareStreamManager avl() {
            return SingletonHolder.dCt;
        }
    }

    private static final String TAG;
    private MRTCChannelConfig channelConfig;
    private LiveShareType dCf;
    public static final int dCg;
    public static final int dCh;
    private int dCi;
    private volatile boolean dCj;
    private FullFrameTranscoderListener dCk;
    private boolean dCl;
    private int dCm;
    private String dCn;
    private RCMode dCo;
    private String dCp;
    private volatile boolean dCq;
    private CompositeDisposable mCompositeDisposable;

    private LiveShareStreamManager() {
    }

    LiveShareStreamManager(com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.1 liveShareStreamManager$10) {
    }

    private static void Illllllllllll(Boolean boolean0) throws Exception {
        LogUtil.d("LiveShareStreamManager", "openAudioLive result:" + boolean0);
    }

    private static void Illlllllllllll(Boolean boolean0) throws Exception {
    }

    public Observable Kkkkkkkkkkkkkkkkk(String s, int v) {
        if(this.avg()) {
            return Observable.error(new Exception("Live stream has already started."));
        }
        if(v == LiveShareType.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType.DJI_CUSTOM_LIVE_SHARE)) {
            this.dCf = LiveShareType.DJI_CUSTOM_LIVE_SHARE;
        }
        else if(v == LiveShareType.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType.DJI_PLATFORM_LIVE_SHARE)) {
            this.dCf = LiveShareType.DJI_PLATFORM_LIVE_SHARE;
        }
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_live_share_event", LiveVideoEvent.CommandShow);
        return Observable.create(new -..Lambda.LiveShareStreamManager.XUE__BK7921Ci1BRtstRBHlrE8o(this, s)).subscribeOn(Schedulers.ekL());
    }

    public Observable Kkkkkkkkkkkkkkkkkk(String s, int v) {
        if(this.avg()) {
            return Observable.error(new Exception("Live stream has already started."));
        }
        DJILiveStreaming.getInstance().setLaunch(true);
        if(v == LiveShareType.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType.DJI_CUSTOM_LIVE_SHARE)) {
            this.dCf = LiveShareType.DJI_CUSTOM_LIVE_SHARE;
        }
        else if(v == LiveShareType.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareType.DJI_PLATFORM_LIVE_SHARE)) {
            this.dCf = LiveShareType.DJI_PLATFORM_LIVE_SHARE;
        }
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_live_share_event", LiveVideoEvent.CommandShow);
        return Observable.create(new -..Lambda.LiveShareStreamManager.YEjunYzb9QYubQJn9e-2AKXrgs4(s)).timeout(60L, TimeUnit.SECONDS).subscribeOn(Schedulers.ekL());
    }

    private int Kkkkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkk(Throwable throwable0) throws Exception {
    }

    private void O000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void O0000(ObservableEmitter observableEmitter0) throws Exception {
        short[] arr_v = FPVController.native_getStreamParams();
        LiveVideoInfo liveVideoInfo0 = new LiveVideoInfo();
        liveVideoInfo0.setFps(((int)arr_v[0]));
        liveVideoInfo0.mi(((int)arr_v[1]));
        liveVideoInfo0.mj(((int)arr_v[2]));
        liveVideoInfo0.mk(FPVController.native_getQueueSize());
        liveVideoInfo0.cZ(FPVController.native_getIsLiveStreamAudioMute());
        liveVideoInfo0.ml(FPVController.native_getLiveStreamVideoBufSize());
        observableEmitter0.onNext(liveVideoInfo0);
    }

    public void Wwwwwwww(int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.7 implements GetCallback {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.7(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
                DJILog.d(("currentFlightName = " + object0), new Object[0]);
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setFlightCustomName(((String)object0));
                this.cQv.onComplete();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
        RemoteControllerKey remoteControllerKey0 = RemoteControllerKey.create("DisplayName");
        KeyManager.getInstance().getValue(remoteControllerKey0, new GetCallback(completableEmitter0) {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.5 implements GetCallback {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.5(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
                DJILog.d(("currentRcMode = " + object0), new Object[0]);
                LiveShareStreamManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCr, ((RCMode)object0));
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setRemoteControllerCustomName(LiveShareStreamManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCr), LiveShareStreamManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dCr));
                this.cQv.onComplete();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.4 implements GetCallback {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.4(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d(("CAMERA_1 onFailure currentPayloadName = " + dJIError0), new Object[0]);
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setPayloadCustomName(null, CameraIndex.CAMERA_1.value());
                this.cQv.onComplete();
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.3 implements GetCallback {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.3(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d(("CAMERA_2 onFailure currentPayloadName = " + dJIError0), new Object[0]);
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setPayloadCustomName(null, CameraIndex.CAMERA_2.value());
                this.cQv.onComplete();
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
                DJILog.d(("CAMERA_2 currentPayloadName = " + object0), new Object[0]);
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setPayloadCustomName(((String)object0), CameraIndex.CAMERA_2.value());
                this.cQv.onComplete();
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.2 implements GetCallback {
            final CompletableEmitter cQv;
            final LiveShareStreamManager dCr;

            com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.2(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d(("CAMERA_3 onFailure currentPayloadName = " + dJIError0), new Object[0]);
                DJISDKManager.getInstance().getMRTCLiveStreamManager().setPayloadCustomName(null, CameraIndex.CAMERA_3.value());
                this.cQv.onComplete();
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    static RCMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareStreamManager liveShareStreamManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareStreamManager liveShareStreamManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCPlayEvent mRTCPlayEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCRegisterEvent mRTCRegisterEvent0) {
    }

    static RCMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareStreamManager liveShareStreamManager0, RCMode rCMode0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareStreamManager liveShareStreamManager0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig gBLiveConfig0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackPositionInfo smartTrackPositionInfo0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCPinPointEvent mRTCPinPointEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCPlayEvent mRTCPlayEvent0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCRegisterEvent mRTCRegisterEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCVideoAttributeEvent mRTCVideoAttributeEvent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareStreamManager liveShareStreamManager0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MRTCRealTimeTargetPointInfos mRTCRealTimeTargetPointInfos0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig gBLiveConfig0, int v) {
    }

    public int auX() {
    }

    public LiveShareType auY() {
    }

    public Observable auZ() {
    }

    public void ava() {
    }

    private SmartTrackSubMode avb() {
    }

    public void avc() {
    }

    public void avd() {
    }

    public void ave() {
    }

    public boolean avf() {
    }

    public boolean avg() {
    }

    public void avh() {
    }

    private void avi() {
    }

    private void avj() throws Exception {
    }

    private static void avk() throws Exception {
    }

    @Override
    protected void finalize() throws Throwable {
    }

    public static LiveShareStreamManager getInstance() {
    }

    public boolean isRunning() {
    }

    public static void lambda$0Snb5MDmjyHhV_OkcNMxTFwpbNk(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$2pQL2e0j0kpkLmliK5BWOh1ycIA(LiveShareStreamManager liveShareStreamManager0, SmartTrackPositionInfo smartTrackPositionInfo0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$3HsXuW6og3sxZLGOz2FR9YN-f8g(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$5o-jEXuk5orDBrW6Gg-zPYC9ui8(Boolean boolean0) {
    }

    public static void lambda$5s9tBQHXriID78dRkYA0PeHyrkM(MRTCRegisterEvent mRTCRegisterEvent0) {
    }

    public static void lambda$6Hd_jrRY06KazgjgXv5uySJKqck(LiveShareStreamManager liveShareStreamManager0) {
    }

    public static void lambda$6zOqma8NPDdZ-psY88douJQBuFI(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
        liveShareStreamManager0.Wwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$9gGOsoy0mAqg6iQ6o0PmONLChjE() {
    }

    public static void lambda$CiWeQiLjiiZzH50oFeM_U5wBnYM(MRTCPinPointEvent mRTCPinPointEvent0) {
        LiveShareStreamManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mRTCPinPointEvent0);
    }

    public static void lambda$IC_I8Xnf228oiqMdUxDOTW927jU(Throwable throwable0) {
        LiveShareStreamManager.Kkkkkkkkkkkkkkkkkkkkkk(throwable0);
    }

    public static void lambda$Iv0sa69A9QL5L_eguAffW-7pw_c(Boolean boolean0) {
        LiveShareStreamManager.Illlllllllllll(boolean0);
    }

    public static void lambda$XUE__BK7921Ci1BRtstRBHlrE8o(LiveShareStreamManager liveShareStreamManager0, String s, ObservableEmitter observableEmitter0) {
        liveShareStreamManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(s, observableEmitter0);
    }

    public static void lambda$YEjunYzb9QYubQJn9e-2AKXrgs4(String s, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$ZswFJyYCA06wpbw4c16ki9WXvAw(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$eQz_8XeHm71MltPS-ViCmtfgI84(LiveShareStreamManager liveShareStreamManager0, GBLiveConfig gBLiveConfig0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$eTP1EQdP_1cXMXM16STCd5dkp00(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$l75Fqj25S-EcQKUDggGoL-sq4R4(LiveShareStreamManager liveShareStreamManager0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$lhrNenjlqmYaw66BOUXYYj6RQyU(LiveShareStreamManager liveShareStreamManager0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$mdHfyllP7AXfhZhh6qnILy_VZ_Y(LiveShareStreamManager liveShareStreamManager0, MRTCVideoAttributeEvent mRTCVideoAttributeEvent0) {
    }

    public static void lambda$tAxkvPsI3BSvgL_DVliBn3MQvCI(LiveShareStreamManager liveShareStreamManager0, MRTCPlayEvent mRTCPlayEvent0) {
    }

    public static void lambda$vLSkcW9uFDuA9KmlNj-6FaJSd4I(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$x5xMxzFLPLAGKFqRjZuLJaT5V48(MRTCRegisterEvent mRTCRegisterEvent0) {
        LiveShareStreamManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mRTCRegisterEvent0);
    }

    public static void lambda$yE3Wn6teBes15GANG0YcQpKRdyI(LiveShareStreamManager liveShareStreamManager0, MRTCPlayEvent mRTCPlayEvent0) {
    }

    public void nj(int v) {
    }

    public void nk(int v) {
    }

    class com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.1 implements FullFrameTranscoderListener {
        final LiveShareStreamManager dCr;

        com.dji.industry.pilot.flightbase.liveshare.stream.LiveShareStreamManager.1(LiveShareStreamManager liveShareStreamManager0) {
        }

        @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
        public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }

        @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
        public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }
    }

}

