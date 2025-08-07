package dji.sdk.camera.view;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import dji.common.camera.SettingsDefinitions.Orientation;
import dji.internal.view.DJIVideoDecoderController;
import dji.internal.view.VideoSurfaceView.DJIGLSurfaceViewListener;
import dji.internal.view.VideoSurfaceView;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetImageSize.RatioType;
import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.interfaces.RecvDataCallback;
import dji.midware.media.opengl.surface.SurfaceInterface;
import dji.midware.util.AutoVideoSizeCalculator.AutoVideoSizeListener;
import dji.midware.util.AutoVideoSizeCalculator.Options.VideoType;
import dji.midware.util.AutoVideoSizeCalculator;
import dji.sdk.media.MediaManager.VideoPlaybackState;
import dji.sdk.media.MediaManager.VideoPlaybackStateListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class CameraLiveView extends RelativeLayout implements DJIGLSurfaceViewListener, RecvDataCallback, DJIParamAccessListener {
    protected AutoVideoSizeCalculator calculator;
    private Handler handler;
    private Orientation lastOrientation;
    protected VideoSurfaceView mglVideoSurface;
    protected SurfaceInterface renderManager;
    protected RatioType tmpRatioType;
    private VideoPlaybackStateListener updatedVideoPlaybackStateListener;
    protected DJIVideoDecoderController videoDecoder;

    public CameraLiveView(Context context0) {
    }

    public CameraLiveView(Context context0, AttributeSet attributeSet0) {
    }

    static void access$000(CameraLiveView cameraLiveView0, int v) {
    }

    static int access$100(CameraLiveView cameraLiveView0) {
    }

    static Orientation access$200(CameraLiveView cameraLiveView0) {
        return cameraLiveView0.lastOrientation;
    }

    static Orientation access$202(CameraLiveView cameraLiveView0, Orientation settingsDefinitions$Orientation0) {
    }

    static int access$300(CameraLiveView cameraLiveView0, Orientation settingsDefinitions$Orientation0) {
    }

    static void access$400(CameraLiveView cameraLiveView0, int v) {
        cameraLiveView0.delayCalculator(v);
    }

    private void delayCalculator() {
        this.handler.postDelayed(new Runnable() {
            @Override
            public void run() {
            }
        }, 300L);
    }

    private void delayCalculator(int v) {

        class dji.sdk.camera.view.CameraLiveView.2 implements Runnable {
            final int val$degree;

            dji.sdk.camera.view.CameraLiveView.2(CameraLiveView cameraLiveView0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    private int getDegree() {
    }

    private int getShowHeight() {
    }

    private int getShowWidth() {
    }

    private VideoType getVideoType() {
        if(this.videoDecoder != null && this.videoDecoder.decoder != null) {
            int v = this.videoDecoder.decoder.width;
            int v1 = this.videoDecoder.decoder.height;
            ProductType productType0 = DJIProductManager.getInstance().dpo();
            if(productType0 != ProductType.KumquatS && productType0 != ProductType.Pomato) {
                if(this.tmpRatioType == RatioType.R_4_3 && DataCameraGetPushStateInfo.getInstance().getMode() == MODE.TAKEPHOTO) {
                    return VideoType.Ratio4X3_IN16X9;
                }
                return this.tmpRatioType != RatioType.R_3_2 || DataCameraGetPushStateInfo.getInstance().getMode() != MODE.TAKEPHOTO ? VideoType.Ratio16X9 : VideoType.Ratio3X2_IN16X9;
            }
            float f = ((float)v) * 1.0f / ((float)v1);
            if((Math.abs(f - 1.777778f) < Math.abs(f - 1.5f))) {
                return VideoType.Ratio16X9;
            }
            return Math.abs(f - 1.5f) < Math.abs(f - 1.333333f) ? VideoType.Ratio3X2 : VideoType.Ratio4X3;
        }
        return VideoType.Ratio16X9;
    }

    private void init() {

        class dji.sdk.camera.view.CameraLiveView.1 implements AutoVideoSizeListener {
            dji.sdk.camera.view.CameraLiveView.1() {
                CameraLiveView.this = cameraLiveView0;
                super();
            }

            @Override  // dji.midware.util.AutoVideoSizeCalculator$AutoVideoSizeListener
            public void onVideoSizeChanged(int v, int v1, int v2, int v3) {
                System.out.println("AutoVideoSizeCalculator onVideoSizeChanged width : " + v + ", height: " + v1);
                RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(v, v1);
                relativeLayout$LayoutParams0.addRule(13, -1);
                CameraLiveView.this.mglVideoSurface.setLayoutParams(relativeLayout$LayoutParams0);
            }
        }

    }

    protected void initDecoder(SurfaceInterface surfaceInterface0) {
    }

    private void initPlaybackCallback() {

        class dji.sdk.camera.view.CameraLiveView.4 implements VideoPlaybackStateListener {
            dji.sdk.camera.view.CameraLiveView.4(CameraLiveView cameraLiveView0) {
            }

            @Override  // dji.sdk.media.MediaManager$VideoPlaybackStateListener
            public void onUpdate(VideoPlaybackState mediaManager$VideoPlaybackState0) {
            }
        }

    }

    private void notifyCalculator(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.init();
    }

    @Override  // dji.internal.view.VideoSurfaceView$DJIGLSurfaceViewListener
    public DJIVideoDecoderController onRenderCreated(SurfaceInterface surfaceInterface0) {
    }

    @Override  // dji.internal.view.VideoSurfaceView$DJIGLSurfaceViewListener
    public void onRenderCreatedPrepared() {
    }

    @Override  // dji.internal.view.VideoSurfaceView$DJIGLSurfaceViewListener
    public void onRenderDestroy() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void oneFrameComeIn() {
    }

    private void releaseDecoder() {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void resetVideoSurface(int v, int v1) {
    }

    private int transformOrientationToAngle(Orientation settingsDefinitions$Orientation0) {
    }
}

