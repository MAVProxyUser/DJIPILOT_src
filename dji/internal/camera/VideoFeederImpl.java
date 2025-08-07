package dji.internal.camera;

import android.media.MediaCodec.BufferInfo;
import dji.bus.VideoEventBus.VideoFeedPhysicalSourceChangeEvent;
import dji.bus.VideoEventBus;
import dji.common.airlink.PhysicalSource;
import dji.common.airlink.VideoFeedPriority;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.logics.CommonUtil;
import dji.keysdk.callback.KeyListener;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.media.DJIVideoDataRecver.DJIVideoDataListener;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.natives.FPVController;
import dji.midware.usb.P3.LB2VideoController.DualType;
import dji.midware.usb.P3.LB2VideoController.EncodeMode;
import dji.midware.usb.P3.LB2VideoController.SingleType;
import dji.midware.usb.P3.LB2VideoController;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.base.BaseProduct;
import dji.sdk.camera.Camera;
import dji.sdk.camera.VideoFeeder.PhysicalSourceListener;
import dji.sdk.camera.VideoFeeder.VideoActiveStatusListener;
import dji.sdk.camera.VideoFeeder.VideoDataListener;
import dji.sdk.camera.VideoFeeder.VideoFeed;
import dji.sdk.camera.VideoFeeder;
import dji.sdk.products.Aircraft;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action0;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class VideoFeederImpl extends VideoFeeder {
    static class BaseVideoFeed implements VideoFeed {
        private static final int jsT;
        private PhysicalSource jsU;
        private boolean jsV;
        private Action0 jsW;
        private boolean jsX;
        private Set jsY;
        private Set jsZ;

        private BaseVideoFeed() {
        }

        BaseVideoFeed(dji.internal.camera.VideoFeederImpl.1 videoFeederImpl$10) {
        }

        private BaseVideoFeed(boolean z) {
        }

        BaseVideoFeed(boolean z, dji.internal.camera.VideoFeederImpl.1 videoFeederImpl$10) {
        }

        private void Wwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
            if(physicalSource0 == null) {
                DJILog.e("VideoFeederImpl", "The incoming value videoSource is empty", new Object[0]);
                return;
            }
            VideoEventBus.getInstance().post(new VideoFeedPhysicalSourceChangeEvent(this, physicalSource0.value()));
            this.jsU = physicalSource0;
            if(physicalSource0 != PhysicalSource.UNKNOWN) {
                this.pN(true);
                return;
            }
            this.pN(false);
        }

        static PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseVideoFeed videoFeederImpl$BaseVideoFeed0, PhysicalSource physicalSource0) {
            videoFeederImpl$BaseVideoFeed0.jsU = physicalSource0;
            return physicalSource0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action0 action00) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public boolean addVideoActiveStatusListener(VideoActiveStatusListener videoFeeder$VideoActiveStatusListener0) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public boolean addVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public boolean addVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0, boolean z) {
        }

        public boolean cZf() {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public void destroy() {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public Set getListeners() {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public void getPriority(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public PhysicalSource getVideoSource() {
        }

        private void pN(boolean z) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public boolean removeVideoActiveStatusListener(VideoActiveStatusListener videoFeeder$VideoActiveStatusListener0) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public boolean removeVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0) {
        }

        @Override  // dji.sdk.camera.VideoFeeder$VideoFeed
        public void setPriority(VideoFeedPriority videoFeedPriority0, CompletionCallback commonCallbacks$CompletionCallback0) {
        }
    }

    private static final float RATE_MAX_VALUE;
    private static final float RATE_MIN_VALUE;
    private static final String TAG;
    private KeyListener jsD;
    private PhysicalSource jsE;
    private PhysicalSource jsF;
    private KeyListener jsG;
    private KeyListener jsH;
    private KeyListener jsI;
    private List jsJ;
    private boolean jsK;
    private boolean jsL;
    private final Map listenerToSubscriptionMap;
    private Model model;

    static VideoFeed Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
        return videoFeederImpl0.secondaryVideoFeed;
    }

    static VideoFeed Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
    }

    static VideoFeed Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
        return videoFeederImpl0.primaryVideoFeed;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
        Iterator iterator0 = this.jsJ.iterator();
        List list0 = this.jsJ;
        synchronized(list0) {
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                WeakReference weakReference0 = (WeakReference)object0;
                if(weakReference0.get() != null) {
                    ((BaseVideoFeed)weakReference0.get()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(physicalSource0);
                    continue;
                }
                iterator0.remove();
            }
            return;
        }
    }

    static VideoFeed Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSourceListener videoFeeder$PhysicalSourceListener0, VideoFeedPhysicalSourceChangeEvent videoEventBus$VideoFeedPhysicalSourceChangeEvent0) {
    }

    private PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
        PhysicalSource physicalSource0 = PhysicalSource.UNKNOWN;
        CameraType dataCameraGetPushStateInfo$CameraType1 = (CameraType)CacheHelper.AR("LeftCameraType");
        CameraType dataCameraGetPushStateInfo$CameraType2 = (CameraType)CacheHelper.AR("RightCameraType");
        CameraType dataCameraGetPushStateInfo$CameraType3 = (CameraType)CacheHelper.AR("TopCameraType");
        CameraType dataCameraGetPushStateInfo$CameraType4 = (CameraType)CacheHelper.AR("FPVCameraType");
        if(dataCameraGetPushStateInfo$CameraType0 != null && dataCameraGetPushStateInfo$CameraType0 != CameraType.OTHER) {
            if(this.model != null && this.model == Model.MATRICE_200_V2) {
                if(dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType1) {
                    return PhysicalSource.MAIN_CAM;
                }
                return dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType4 ? PhysicalSource.FPV_CAM : physicalSource0;
            }
            if(dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType1) {
                return PhysicalSource.LEFT_CAM;
            }
            if(dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType2) {
                return PhysicalSource.RIGHT_CAM;
            }
            if(dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType3) {
                return PhysicalSource.TOP_CAM;
            }
            return dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType4 ? PhysicalSource.FPV_CAM : PhysicalSource.UNKNOWN;
        }
        return PhysicalSource.UNKNOWN;
    }

    static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0, Model model0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeederImpl videoFeederImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSourceListener videoFeeder$PhysicalSourceListener0, VideoFeedPhysicalSourceChangeEvent videoEventBus$VideoFeedPhysicalSourceChangeEvent0) {
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public void addPhysicalSourceListener(PhysicalSourceListener videoFeeder$PhysicalSourceListener0) {
    }

    private void cYO() {

        class dji.internal.camera.VideoFeederImpl.1 implements KeyListener {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.1(VideoFeederImpl videoFeederImpl0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void cYP() {
    }

    private void cYQ() {

        class dji.internal.camera.VideoFeederImpl.2 implements KeyListener {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.2(VideoFeederImpl videoFeederImpl0) {
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void cYR() {
    }

    private void cYS() {

        class dji.internal.camera.VideoFeederImpl.3 implements KeyListener {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.3() {
                VideoFeederImpl.this = videoFeederImpl0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void cYT() {

        class dji.internal.camera.VideoFeederImpl.4 implements KeyListener {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.4() {
                VideoFeederImpl.this = videoFeederImpl0;
                super();
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private void cYU() {
    }

    private void cYV() {
    }

    private boolean cYW() {
    }

    private void cYX() {
    }

    private void cYY() {

        class dji.internal.camera.VideoFeederImpl.5 implements Action0 {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.5(VideoFeederImpl videoFeederImpl0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {

                class dji.internal.camera.VideoFeederImpl.5.1 implements DJIVideoDataListener {
                    final dji.internal.camera.VideoFeederImpl.5 jsN;

                    dji.internal.camera.VideoFeederImpl.5.1(dji.internal.camera.VideoFeederImpl.5 videoFeederImpl$50) {
                    }

                    @Override  // dji.midware.media.DJIVideoDataRecver$DJIVideoDataListener
                    public void onVideoRecv(byte[] arr_b, int v) {
                    }
                }

            }
        }


        class dji.internal.camera.VideoFeederImpl.6 implements Action0 {
            final VideoFeederImpl jsM;

            dji.internal.camera.VideoFeederImpl.6(VideoFeederImpl videoFeederImpl0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {

                class dji.internal.camera.VideoFeederImpl.6.1 implements DJIVideoDataListener {
                    final dji.internal.camera.VideoFeederImpl.6 jsO;

                    dji.internal.camera.VideoFeederImpl.6.1(dji.internal.camera.VideoFeederImpl.6 videoFeederImpl$60) {
                    }

                    @Override  // dji.midware.media.DJIVideoDataRecver$DJIVideoDataListener
                    public void onVideoRecv(byte[] arr_b, int v) {
                        try {
                            if(this.jsO.jsM.secondaryVideoFeed.getListeners().size() != 0 && arr_b != null && v > 0) {
                                ((BaseVideoFeed)this.jsO.jsM.secondaryVideoFeed).Wwwwwwwwwwwwwwwwww(arr_b, v);
                                return;
                            }
                        }
                        catch(Exception exception0) {
                            DJILog.e("VideoFeederImpl", "Exception is: " + exception0.getMessage(), new Object[0]);
                            return;
                        }
                    }
                }

            }
        }

    }

    private void cYZ() {
    }

    private void cZa() {
        EncodeMode lB2VideoController$EncodeMode0 = LB2VideoController.getInstance().dIh();
        DualType lB2VideoController$DualType0 = LB2VideoController.getInstance().dIg();
        SingleType lB2VideoController$SingleType0 = LB2VideoController.getInstance().dIf();
        if(lB2VideoController$EncodeMode0 != null) {
            switch(dji.internal.camera.VideoFeederImpl.8.jsS[lB2VideoController$EncodeMode0.ordinal()]) {
                case 1: {
                    this.jsE = PhysicalSource.MAIN_CAM;
                    if(CommonUtil.isPM420Platform()) {
                        this.cZc();
                    }
                    else if(CommonUtil.isPM430Platform()) {
                        this.cZd();
                    }
                    goto label_12;
                }
                case 2: {
                label_12:
                    if(SingleType.LB == lB2VideoController$SingleType0 || SingleType.MIX == lB2VideoController$SingleType0) {
                        FPVController.native_setNeedRemoveAud(0);
                        this.jsE = PhysicalSource.LB;
                    }
                    if(SingleType.EXT == lB2VideoController$SingleType0 || SingleType.MIX == lB2VideoController$SingleType0) {
                        this.jsF = PhysicalSource.EXT;
                        return;
                    }
                    return;
                }
                case 3: {
                    if(CommonUtil.isPlatformWithCameraAndFpv()) {
                        this.jsE = PhysicalSource.MAIN_CAM;
                        this.jsF = PhysicalSource.FPV_CAM;
                        return;
                    }
                    if(DualType.HDMI == lB2VideoController$DualType0 || DualType.MIX == lB2VideoController$DualType0) {
                        this.jsE = PhysicalSource.HDMI;
                    }
                    if(DualType.AV == lB2VideoController$DualType0 || DualType.MIX == lB2VideoController$DualType0) {
                        FPVController.native_setNeedRemoveAud(1);
                        this.jsF = PhysicalSource.AV;
                        return;
                    }
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    private void cZb() {
        Float float0 = (Float)CacheHelper.AE("BandwidthAllocationForLeftCamera");
        if(float0 != null) {
            switch(((float)float0)) {
                case 0: {
                    this.jsE = PhysicalSource.RIGHT_CAM;
                    this.jsF = PhysicalSource.FPV_CAM;
                    return;
                }
                case 0x3F800000: {
                    break;
                }
                default: {
                    if(((0.0f < ((float)float0))) && ((((float)float0) < 1.0f))) {
                        this.jsE = PhysicalSource.LEFT_CAM;
                        this.jsF = PhysicalSource.RIGHT_CAM;
                        return;
                    }
                    return;
                }
            }
            this.jsE = PhysicalSource.LEFT_CAM;
            this.jsF = PhysicalSource.FPV_CAM;
            return;
        }
    }

    private void cZc() {
    }

    private void cZd() {
    }

    public boolean cZe() {
        if(this.model != null && (this.model == Model.MATRICE_210 || this.model == Model.MATRICE_210_RTK)) {
            BaseProduct baseProduct0 = DJISDKManager.getInstance().getProduct();
            if(baseProduct0 != null && ((baseProduct0 instanceof Aircraft))) {
                List list0 = ((Aircraft)baseProduct0).getCameras();
                return list0 != null && list0.size() >= 2 && (((Camera)list0.get(0)).isConnected()) && (((Camera)list0.get(1)).isConnected());
            }
        }
        return false;
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public void destroy() {
        this.cYP();
        this.cYR();
        this.cYU();
        this.cYV();
        DJIEventBusUtil.fj(this);
        for(Object object0: this.listenerToSubscriptionMap.values()) {
            Subscription subscription0 = (Subscription)object0;
            if(subscription0 == null || (subscription0.isUnsubscribed())) {
                continue;
            }
            subscription0.unsubscribe();
        }
        this.listenerToSubscriptionMap.clear();
        ((BaseVideoFeed)this.primaryVideoFeed).destroy();
        ((BaseVideoFeed)this.secondaryVideoFeed).destroy();
        Iterator iterator1 = this.jsJ.iterator();
        List list0 = this.jsJ;
        synchronized(list0) {
            while(iterator1.hasNext()) {
                Object object1 = iterator1.next();
                WeakReference weakReference0 = (WeakReference)object1;
                if(weakReference0.get() != null) {
                    ((BaseVideoFeed)weakReference0.get()).destroy();
                    continue;
                }
                iterator1.remove();
            }
            return;
        }
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public float getTranscodingDataRate() {
    }

    public void init() {
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public boolean isFetchKeyFrameNeeded() {
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public boolean isLensDistortionCalibrationNeeded() {
    }

    public static void lambda$mS8qWHNZEK-IBwxFrxvc-eEZ07s(VideoFeederImpl videoFeederImpl0, PhysicalSourceListener videoFeeder$PhysicalSourceListener0, VideoFeedPhysicalSourceChangeEvent videoEventBus$VideoFeedPhysicalSourceChangeEvent0) {
        videoFeederImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoFeeder$PhysicalSourceListener0, videoEventBus$VideoFeedPhysicalSourceChangeEvent0);
    }

    public void onEvent3BackgroundThread(DualType lB2VideoController$DualType0) {
    }

    public void onEvent3BackgroundThread(EncodeMode lB2VideoController$EncodeMode0) {
    }

    public void onEvent3BackgroundThread(SingleType lB2VideoController$SingleType0) {
    }

    public void onEvent3BackgroundThread(BaseProduct baseProduct0) {
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public VideoFeed provideTranscodedVideoFeed() {

        class dji.internal.camera.VideoFeederImpl.7 extends BaseVideoFeed {
            final VideoFeederImpl jsM;
            private VideoDataListener jsP;
            private FullFrameTranscoderListener jsQ;

            dji.internal.camera.VideoFeederImpl.7() {
                VideoFeederImpl.this = videoFeederImpl0;
                super(null);
                this.jsQ = new FullFrameTranscoderListener() {
                    final dji.internal.camera.VideoFeederImpl.7 jsR;

                    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
                    public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
                    }

                    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
                    public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
                    }
                };
            }

            static VideoDataListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.camera.VideoFeederImpl.7 videoFeederImpl$70) {
            }

            @Override  // dji.internal.camera.VideoFeederImpl$BaseVideoFeed
            public boolean addVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0) {
                return this.addVideoDataListener(videoFeeder$VideoDataListener0, false);
            }

            @Override  // dji.internal.camera.VideoFeederImpl$BaseVideoFeed
            public boolean addVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0, boolean z) {
            }

            @Override  // dji.internal.camera.VideoFeederImpl$BaseVideoFeed
            public boolean removeVideoDataListener(VideoDataListener videoFeeder$VideoDataListener0) {
            }
        }

    }

    @Override  // dji.sdk.camera.VideoFeeder
    public void removePhysicalSourceListener(PhysicalSourceListener videoFeeder$PhysicalSourceListener0) {
    }

    @Override  // dji.sdk.camera.VideoFeeder
    public void setTranscodingDataRate(float f) {
    }

    class dji.internal.camera.VideoFeederImpl.8 {
        static final int[] jsS;

        static {
        }
    }

}

