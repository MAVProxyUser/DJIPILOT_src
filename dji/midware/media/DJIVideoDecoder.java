package dji.midware.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIVideoDataEvent;
import dji.midware.data.manager.P3.DJIVideoEvent;
import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.interfaces.RecvDataCallback;
import dji.midware.interfaces.YuvDataCallback;
import dji.midware.liveview.CodecFormat;
import dji.midware.media.opengl.surface.GLYUVSurface.BitmapCallback;
import dji.midware.media.opengl.surface.SurfaceInterface;
import dji.midware.media.transcode.online.DecoderTranscodeListener;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.DoubleCameraSupportUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class DJIVideoDecoder implements IDJIVideoDecoder {
    class InvokeOutputCallbackTask implements Runnable {
        private int frameNum;
        final DJIVideoDecoder kOS;
        private DecoderOutputCallback kOT;
        private boolean kOs;

        private InvokeOutputCallbackTask(DJIVideoDecoder dJIVideoDecoder0) {
        }

        InvokeOutputCallbackTask(dji.midware.media.DJIVideoDecoder.1 dJIVideoDecoder$10) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, DecoderOutputCallback decoderOutputCallback0) {
            if(decoderOutputCallback0 == null) {
                return;
            }
            this.kOT = decoderOutputCallback0;
            this.frameNum = dJIDecodeServer$InputFrame0.frameNum;
            this.kOs = dJIDecodeServer$InputFrame0.kOs;
            DJIVideoDecoder.access$1000(this.kOS).post(this);
        }

        @Override
        public void run() {
        }
    }

    class StatusMonitor {
        private Handler handler;
        final DJIVideoDecoder kOS;
        protected DJIVideoDataEvent kOU;
        protected VideoDecodeStatus kOV;
        protected DJIVideoEvent kOW;
        private static final int kOX;
        private static final int kOY;
        int kfl;

        StatusMonitor(DJIVideoDecoder dJIVideoDecoder0) {
        }

        void QS(int v) {
        }

        private void QT(int v) {
        }

        private void QU(int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
            dJIVideoDecoder$StatusMonitor0.resumeStatusCheck();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
            dJIVideoDecoder$StatusMonitor0.pauseStatusCheck();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0, int v) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDataEvent dJIVideoDataEvent0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoEvent dJIVideoEvent0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0, DJIVideoDataEvent dJIVideoDataEvent0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0, DJIVideoEvent dJIVideoEvent0) {
            dJIVideoDecoder$StatusMonitor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVideoEvent0);
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
        }

        private void dAl() {
        }

        private void freshDecodeStatus(int v) {
        }

        private boolean isDecoderOK() {
            return this.kOW == DJIVideoEvent.ConnectOK;
        }

        private boolean isHasVideoData() {
        }

        private void pauseStatusCheck() {
        }

        private void release() {
        }

        private void resumeStatusCheck() {
        }

        private void setConnectLosedelay(int v) {
        }

        class dji.midware.media.DJIVideoDecoder.StatusMonitor.1 implements Handler.Callback {
            final StatusMonitor kOZ;

            dji.midware.media.DJIVideoDecoder.StatusMonitor.1(StatusMonitor dJIVideoDecoder$StatusMonitor0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoDecodeStatus extends Enum {
        public static final enum VideoDecodeStatus Healthy;
        public static final enum VideoDecodeStatus Unhealthy;
        private static final VideoDecodeStatus[] kPa;

        static {
            VideoDecodeStatus.Unhealthy = new VideoDecodeStatus("Unhealthy", 0);
            VideoDecodeStatus.Healthy = new VideoDecodeStatus("Healthy", 1);
            VideoDecodeStatus.kPa = new VideoDecodeStatus[]{VideoDecodeStatus.Unhealthy, VideoDecodeStatus.Healthy};
        }

        private VideoDecodeStatus(String s, int v) {
        }

        public static VideoDecodeStatus valueOf(String s) {
        }

        public static VideoDecodeStatus[] values() {
        }
    }

    public interface VideoDecoderEventListener {
        void onFrameDropped();
    }

    protected boolean DEBUG_CLIENT;
    protected boolean DEBUG_SERVER;
    protected boolean DEBUG_SERVER_VERBOSE;
    private static final boolean DEBUG_SYNC;
    public static final float FOCUS_PEAKING_HIGH;
    public static final float FOCUS_PEAKING_LOW;
    public static final float FOCUS_PEAKING_NORMAL;
    public static final String KEY_PEAKING_FOCUS_THRESHOLD;
    public static final String KEY_PEAKING_FOCUS_THRESHOLD_FPV;
    private static final long LOG_FREQ_LIMIT;
    private static final int SAVE_LOG_INTERVAL;
    private static int SEND_ERR_STATUS_INTERVAL;
    private static final String TAG;
    private static final String TAG_Input;
    private static final String TAG_Server;
    static boolean TEST_RESTART_MECHANISM;
    private CountDownLatch cl;
    private DJIDecodeClient client;
    private CodecFormat codecFormat;
    public static final int connectLosedelay;
    private Context context;
    private VideoDecoderEventListener eventListener;
    static SimpleDateFormat formatter;
    public int height;
    private InvokeOutputCallbackTask invokeOutputCallbackTask;
    private boolean isLiveStream;
    boolean isPause;
    private boolean isPlaybackMode;
    private boolean isStop;
    Handler jpegRenderHandler;
    private static long lastErrStatusChangeTime;
    private static long lastLogTime;
    private static long lastSendErrorStatusTime;
    public int latestFrameTimestamp;
    public long latestPTS;
    public Object listenerSync;
    private static SaveLogHelper logHelper;
    private RecvDataCallback mCallback;
    private YuvDataCallback mYuvDataCallback;
    private Handler mainHandler;
    public DecoderOutputCallback outputCallback;
    public int outputColorFormat;
    public int outputHeight;
    public int outputWidth;
    private CameraType playbackCamera;
    private int playbackFrameRate;
    public byte[] pps_header;
    private SurfaceInterface renderManager;
    private ReentrantReadWriteLock renderManagerLock;
    private ReentrantReadWriteLock.ReadLock renderManagerRLock;
    private ReentrantReadWriteLock.WriteLock renderManagerWLock;
    private Bitmap screenBitmap;
    private VideoStreamSource source;
    public byte[] sps_header;
    private static volatile DataCameraGetPushStateInfo stateInfo;
    StatusMonitor statusMonitor;
    private Surface surfaceDrawTo;
    private static volatile DJIUSBWifiSwitchManager switchManager;
    public static boolean testDisconnect;
    public DecoderTranscodeListener transcodeListener;
    public int width;

    static {
    }

    public DJIVideoDecoder(Context context0, SurfaceInterface surfaceInterface0) {
    }

    public DJIVideoDecoder(Context context0, boolean z, SurfaceInterface surfaceInterface0) {
        this(context0, z, surfaceInterface0, VideoStreamSource.Camera);
    }

    public DJIVideoDecoder(Context context0, boolean z, SurfaceInterface surfaceInterface0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void ConnectStatus(int v) {
    }

    static Handler access$1000(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static Surface access$1300(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static Bitmap access$1802(DJIVideoDecoder dJIVideoDecoder0, Bitmap bitmap0) {
        dJIVideoDecoder0.screenBitmap = bitmap0;
        return bitmap0;
    }

    static CountDownLatch access$1900(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static boolean access$400(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static VideoStreamSource access$600(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static boolean access$800(DJIVideoDecoder dJIVideoDecoder0) {
    }

    static void access$900(DJIVideoDecoder dJIVideoDecoder0) {
    }

    private boolean checkLteChannel(int v) {
        return v >= 0x30 && v <= 62;
    }

    private boolean checkMaChannel(int v) {
    }

    public void debugLOG(String s) {
    }

    public void displayJpegFrame(byte[] arr_b, int v, int v1) {
        this.renderManagerRLock.lock();
        if(this.surfaceDrawTo == null) {
            try {
                if(this.renderManager != null) {
                    this.surfaceDrawTo = this.renderManager.getInputSurface();
                    goto label_4;
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
                this.renderManagerRLock.unlock();
                throw throwable0;
            }
        label_4:
            this.renderManagerRLock.unlock();
            if(this.jpegRenderHandler == null) {
                Context context0 = this.context;
                if(context0 == null) {
                    MediaLogger.e("DJIVideoDecoder", "displayJpegFrame context==null");
                    return;
                }
                this.jpegRenderHandler = new Handler(context0.getMainLooper());
                Bitmap bitmap0 = BitmapFactory.decodeByteArray(arr_b, v, v1, new BitmapFactory.Options());
                if(bitmap0 == null) {
                    MediaLogger.e("DJIVideoDecoder", "displayJpegFrame bitmap decoding failed");
                    return;
                }
                this.jpegRenderHandler.post(new Runnable(bitmap0) {
                    final Bitmap azy;
                    final DJIVideoDecoder kOS;

                    {
                        DJIVideoDecoder.this = dJIVideoDecoder0;
                        this.azy = bitmap0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                });
                return;
            }
            MediaLogger.e("DJIVideoDecoder", "displayJpegFrame context==null");
            return;
        }
        try {
        label_17:
            MediaLogger.e("DJIVideoDecoder", "displayJpegFrame renderManager==null");
        }
        catch(Throwable throwable0) {
            this.renderManagerRLock.unlock();
            throw throwable0;
        }
        this.renderManagerRLock.unlock();
    }

    private void doSendOnDemandICmd(boolean z, int v) {
    }

    public boolean enableDlogRender(boolean z) {
    }

    private static int findM200SeriesIframe(CameraComponentType dJIComponentManager$CameraComponentType0, int v, int v1) {
    }

    private void fpsLog(String s) {
    }

    public void freshDecodeStatus(int v) {
    }

    public Bitmap getBitmap(int v, int v1) {
        this.cl = new CountDownLatch(1);
        Bitmap bitmap0 = this.screenBitmap;
        if(bitmap0 != null) {
            bitmap0.recycle();
            this.screenBitmap = null;
        }
        this.renderManagerRLock.lock();
        if(this.renderManager == null) {
            this.renderManagerRLock.unlock();
            return null;
        }
        try {
            this.renderManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, new BitmapCallback() {
                final DJIVideoDecoder kOS;

                @Override  // dji.midware.media.opengl.surface.GLYUVSurface$BitmapCallback
                public void onResult(Bitmap bitmap0) {
                }
            });
        }
        catch(Throwable throwable0) {
            this.renderManagerRLock.unlock();
            throw throwable0;
        }
        this.renderManagerRLock.unlock();
        try {
            this.cl.await(3L, TimeUnit.SECONDS);
        }
        catch(Exception unused_ex) {
        }
        return this.screenBitmap;
    }

    public Bitmap getBitmap(boolean z) {
    }

    public CodecFormat getCodecFormat() {
        return this.codecFormat;
    }

    public Context getContext() {
    }

    public boolean getErrorStatus() {
    }

    private int getErrorStatusIndex() {
    }

    public double getFrameQueueinIntervalAvgValue() {
    }

    public static int getIframeRawId(ProductType productType0, int v, int v1) {
        return DJIVideoDecoder.getIframeRawId(productType0, v, v1, VideoStreamSource.Camera);
    }

    public static int getIframeRawId(ProductType productType0, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public long getLastExtraDrawTime(String s) {
    }

    @Override  // dji.midware.media.IDJIVideoDecoder
    public long getLastFrameOutTime() {
    }

    public long getLastInitCodecOutputTime() {
    }

    public boolean getPeakFocusEnable() {
    }

    public float getPeakFocusThreshold() {
        float f;
        this.renderManagerRLock.lock();
        try {
            if(this.isSurfaceAvailable()) {
                f = this.renderManager.getPeakFocusThreshold();
            }
            else {
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            this.renderManagerRLock.unlock();
            throw throwable0;
        }
    label_7:
        f = -1.0f;
    label_9:
        this.renderManagerRLock.unlock();
        return f;
    }

    public CameraType getPlaybackCamera() {
    }

    public int getPlaybackFrameRate() {
    }

    SurfaceInterface getRenderManager() {
    }

    Lock getRenderManagerReadLock() {
    }

    public byte[] getRgbaData(int v, int v1) {
    }

    public int getSecondaryOutputInterval(String s) {
    }

    public VideoStreamSource getStreamSource() {
    }

    public static String getStringDate() {
        new Date();
        return "2024-03-19 17:12:53";
    }

    @Override  // dji.midware.media.IDJIVideoDecoder
    public int getVideoHeight() {
    }

    @Override  // dji.midware.media.IDJIVideoDecoder
    public int getVideoWidth() {
    }

    public byte[] getYuvData(int v, int v1) {
    }

    public YuvDataCallback getYuvDataCallBack() {
        return this.mYuvDataCallback;
    }

    private CodecFormat initCodecFormat() {
    }

    public void initDecoder() {
    }

    private void initPeakingFocusState() {
    }

    private void initPeakingFocusState(int v) {
    }

    void invokeCallbackOneFrameComeIn() {
    }

    void invokeCallbackResetVideoSurface() {
    }

    void invokeOutputCallback(InputFrame dJIDecodeServer$InputFrame0) {
    }

    public boolean isDecoderOK() {
    }

    private boolean isGD610Camera(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public boolean isHasVideoData() {
    }

    public boolean isNeedFetchIFrame() {
    }

    private boolean isNeedResetCodecWhenResolutionChanged() {
    }

    public boolean isPlayBackMode() {
    }

    public boolean isRealTimeStream() {
        int v = 2;
        if(!DoubleCameraSupportUtil.lqa) {
            v = 0;
        }
        else if(this.source != VideoStreamSource.Camera) {
            if(!DoubleCameraSupportUtil.dIw()) {
                return false;
            }
        }
        else if(DoubleCameraSupportUtil.dIv()) {
            v = 0;
        }
        MODE dataCameraGetMode$MODE0 = DataCameraGetPushStateInfo.getInstance().getMode(v);
        return dataCameraGetMode$MODE0 == MODE.TAKEPHOTO || dataCameraGetMode$MODE0 == MODE.RECORD;
    }

    public boolean isSupportPartialRender() {
    }

    public boolean isSurfaceAvailable() {
    }

    public static void log2File(String s) {
    }

    public static void log2FileWithFreqLimit(String s) {
    }

    public static boolean needFetchIframe() {
    }

    public boolean needLowFrequencyForSmoothing() {
        int v = 2;
        if(!DoubleCameraSupportUtil.lqa) {
            v = 0;
        }
        else if(this.getStreamSource() != VideoStreamSource.Camera) {
            if(!DoubleCameraSupportUtil.dIw()) {
                return false;
            }
        }
        else if(DoubleCameraSupportUtil.dIv()) {
            v = 0;
        }
        CameraType dataCameraGetPushStateInfo$CameraType0 = DataCameraGetPushStateInfo.getInstance().getCameraType(v);
        MODE dataCameraGetMode$MODE0 = DataCameraGetPushStateInfo.getInstance().getMode(v);
        return dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeGD600 && dataCameraGetMode$MODE0 == MODE.PLAYBACK;
    }

    void onFrameDropped() {
    }

    public void pauseStatusCheck() {
        StatusMonitor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.statusMonitor);
    }

    public void queueInputBuffer(byte[] arr_b, int v, long v1, int v2, boolean z, long v3, int v4, int v5, int v6, int v7, int v8, int v9) {
    }

    public void recvTimeout() {
    }

    public void release() {
    }

    public void resetCodec() {
        if(this.client.kNi != null) {
            this.client.kNi.sendEmptyMessage(11);
        }
    }

    public void resetKeyFrame() {
    }

    public void resetToManager() {
    }

    public void resumeStatusCheck() {
    }

    public void setAsyncRenderInterval(String s, int v) {
    }

    public boolean setAsyncRenderSurface(String s, Object object0, int v, int v1, int v2) {
    }

    public void setConnectLosedelay(int v) {
        this.statusMonitor.setConnectLosedelay(v);
    }

    public void setDecoderTranscodeListener(DecoderTranscodeListener decoderTranscodeListener0) {
    }

    public void setErrorStatus(boolean z) {
    }

    public void setEventListener(VideoDecoderEventListener dJIVideoDecoder$VideoDecoderEventListener0) {
    }

    public void setOutputCallback(DecoderOutputCallback decoderOutputCallback0) {
    }

    public void setOverExposureWarningEnable(boolean z) {
    }

    public void setPause(boolean z) {
    }

    public void setPeakFocusEnable(boolean z) {
        this.setPeakFocusEnable(z, false);
    }

    public void setPeakFocusEnable(boolean z, boolean z1) {
    }

    public void setPeakFocusThreshold(float f) {
    }

    public void setPlaybackCamera(CameraType dataCameraGetPushStateInfo$CameraType0) {
        this.playbackCamera = dataCameraGetPushStateInfo$CameraType0;
    }

    public void setPlaybackFrameRate(int v) {
    }

    public void setPlaybackMode(boolean z) {
        this.isPlaybackMode = z;
    }

    public void setRecvDataCallBack(RecvDataCallback recvDataCallback0) {
    }

    public void setSecondaryOutputInterval(String s, int v) {
    }

    public void setSecondaryOutputSurface(String s, Object object0, int v, int v1, int v2, int v3) {
        this.renderManagerRLock.lock();
        try {
            if(this.renderManager != null) {
                this.renderManager.setSecondaryOutputSurface(s, object0, v, v1, v2, v3);
            }
        }
        catch(Throwable throwable0) {
            this.renderManagerRLock.unlock();
            throw throwable0;
        }
        this.renderManagerRLock.unlock();
    }

    public void setSurface(SurfaceInterface surfaceInterface0) {
    }

    public void setYuvDataCallBack(YuvDataCallback yuvDataCallback0) {
        this.mYuvDataCallback = yuvDataCallback0;
    }

    public void switchSource(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void updateCodecFormat(CodecFormat codecFormat0) {
    }

    public static Bitmap zoomImg(Bitmap bitmap0, int v, int v1) {
        int v2 = bitmap0.getWidth();
        int v3 = bitmap0.getHeight();
        Matrix matrix0 = new Matrix();
        matrix0.postScale(((float)v) / ((float)v2), ((float)v1) / ((float)v3));
        return Bitmap.createBitmap(bitmap0, 0, 0, v2, v3, matrix0, true);
    }

    class dji.midware.media.DJIVideoDecoder.3 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
        }
    }

}

