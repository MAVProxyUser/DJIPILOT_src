package dji.sdk.codec;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.view.SurfaceHolder;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.midware.data.manager.P3.DJIVideoDataEvent;
import dji.midware.interfaces.RecvDataCallback;
import dji.midware.liveview.CodecFormat;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.opengl.surface.GLYUVSurface.BitmapCallback;
import dji.midware.media.opengl.surface.SurfaceInterface;
import dji.midware.natives.FPVController;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdk.camera.VideoFeeder;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

public class DJICodecManager implements RecvDataCallback {
    public interface OnGetBitmapListener {
        void onGetBitmap(Bitmap arg1);
    }

    public interface OnNoVideoDataListener {
        void onNoVideoData();
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(int arg1, int arg2);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoSource extends Enum {
        private static final VideoSource[] $VALUES;
        public static final enum VideoSource CAMERA;
        public static final enum VideoSource FPV;
        public static final enum VideoSource SECONDARY_CAMERA;
        public static final enum VideoSource UNKNOWN;
        private VideoStreamSource source;

        static {
        }

        private VideoSource(String s, int v, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
            super(s, v);
            this.source = usbAccessoryService$VideoStreamSource0;
        }

        static VideoStreamSource access$000(VideoSource dJICodecManager$VideoSource0) {
        }

        private VideoStreamSource getVideoStreamSource() {
        }

        public static VideoSource valueOf(String s) {
        }

        public static VideoSource[] values() {
        }
    }

    public interface YuvDataCallback {
        void onYuvDataReceived(MediaFormat arg1, ByteBuffer arg2, int arg3, int arg4, int arg5);
    }

    private static final String TAG;
    private boolean antiDistortionEnabled;
    private WeakReference currentContext;
    private int currentHeight;
    private VideoStreamSource currentSource;
    private int currentWidth;
    private WeakReference currentWindow;
    private OnNoVideoDataListener onNoVideoDataListener;
    private OnVideoSizeChangedListener onVideoSizeChangedListener;
    private SurfaceInterface renderManager;
    private DJIVideoDecoder videoDecoder;
    private YuvDataCallback yuvDataCallback;

    public DJICodecManager(Context context0, SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    public DJICodecManager(Context context0, SurfaceHolder surfaceHolder0, int v, int v1) {
    }

    public DJICodecManager(Context context0, Object object0, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public DJICodecManager(Context context0, Object object0, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0, boolean z) {
    }

    public DJICodecManager(Context context0, Object object0, int v, int v1, VideoSource dJICodecManager$VideoSource0) {
    }

    static OnNoVideoDataListener access$100(DJICodecManager dJICodecManager0) {
    }

    static YuvDataCallback access$200(DJICodecManager dJICodecManager0) {
    }

    private void backupCodeManagerParamters(Context context0, Object object0, int v, int v1, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void changeOutputSurface(Object object0) {
    }

    public void cleanSurface() {
    }

    public void destroyCodec() {
    }

    public void enabledYuvData(Boolean boolean0) {
    }

    public void getBitmap(OnGetBitmapListener dJICodecManager$OnGetBitmapListener0) {

        class dji.sdk.codec.DJICodecManager.1 implements BitmapCallback {
            final OnGetBitmapListener val$onGetBitmapListener;

            dji.sdk.codec.DJICodecManager.1(DJICodecManager dJICodecManager0, OnGetBitmapListener dJICodecManager$OnGetBitmapListener0) {
            }

            @Override  // dji.midware.media.opengl.surface.GLYUVSurface$BitmapCallback
            public void onResult(Bitmap bitmap0) {
            }
        }

    }

    public OnNoVideoDataListener getOnNoVideoDataListener() {
    }

    public OnVideoSizeChangedListener getOnVideoSizeChangedListener() {
        return this.onVideoSizeChangedListener;
    }

    public byte[] getRgbaData(int v, int v1) {
    }

    public Integer getVideoHeight() {
    }

    public Integer getVideoWidth() {
    }

    public byte[] getYuvData(int v, int v1) {
        return this.videoDecoder.getYuvData(v, v1);
    }

    public YuvDataCallback getYuvDataCallback() {
    }

    public boolean hasVideoData() {
        return this.videoDecoder != null && (this.videoDecoder.isHasVideoData());
    }

    public boolean isDecoderOK() {
    }

    public void onEvent3BackgroundThread(DJIVideoDataEvent dJIVideoDataEvent0) {

        class dji.sdk.codec.DJICodecManager.2 implements Runnable {
            dji.sdk.codec.DJICodecManager.2(DJICodecManager dJICodecManager0) {
            }

            @Override
            public void run() {
                if(DJICodecManager.access$100(DJICodecManager.this) != null) {
                    DJICodecManager.access$100(DJICodecManager.this).onNoVideoData();
                }
            }
        }

    }

    public void onSurfaceSizeChanged(int v, int v1, int v2) {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void oneFrameComeIn() {
    }

    public void pauseVideoDecode(boolean z) {
    }

    public void resetDecoder() {
        DJIVideoDecoder dJIVideoDecoder0 = this.videoDecoder;
        if(dJIVideoDecoder0 != null) {
            dJIVideoDecoder0.resetCodec();
        }
    }

    public void resetKeyFrame() {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void resetVideoSurface(int v, int v1) {
    }

    public void sendDataToDecoder(byte[] arr_b, int v) {
        this.sendDataToDecoder(arr_b, v, VideoStreamSource.Camera.getIndex());
    }

    public void sendDataToDecoder(byte[] arr_b, int v, int v1) {
        if(!VideoFeeder.getInstance().isLensDistortionCalibrationNeeded() && !VideoFeeder.getInstance().isFetchKeyFrameNeeded() && arr_b != null && v > 0) {
            if(DJIVideoUtil.Wwwwwwww(arr_b, 0, v) == CodecFormat.H265) {
                FPVController.native_transferHevcVideoData(arr_b, DJIVideoUtil.Kkkkkkkkkkkkkkkkkkkkk(arr_b, v), v1);
                return;
            }
            FPVController.native_transferVideoData(arr_b, v, v1);
        }
    }

    public void sendDataToDecoder(byte[] arr_b, int v, VideoSource dJICodecManager$VideoSource0) {
    }

    public void setOnNoVideoDataListener(OnNoVideoDataListener dJICodecManager$OnNoVideoDataListener0) {
        this.onNoVideoDataListener = dJICodecManager$OnNoVideoDataListener0;
    }

    public void setOnVideoSizeChangedListener(OnVideoSizeChangedListener dJICodecManager$OnVideoSizeChangedListener0) {
    }

    public void setOverexposureWarningEnabled(boolean z) {
        this.videoDecoder.setOverExposureWarningEnable(z);
    }

    public void setPeakFocusThreshold(float f) {
    }

    public void setPeakFocusThresholdEnabled(boolean z) {
        this.videoDecoder.setPeakFocusEnable(z);
    }

    public void setPlaybackCamera(CameraType settingsDefinitions$CameraType0) {
        if(settingsDefinitions$CameraType0 != null && this.videoDecoder != null) {
            this.videoDecoder.setPlaybackCamera(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.find(settingsDefinitions$CameraType0.value()));
        }
    }

    public void setPlaybackMode(boolean z) {
    }

    public void setSurfaceToBlack() {
        if(this.renderManager != null && (this.videoDecoder != null && this.videoDecoder.getLastFrameOutTime() > 0L)) {
            this.renderManager.dDr();
        }
    }

    public void setSurfaceToGray() {
        if(this.renderManager != null && (this.videoDecoder != null && this.videoDecoder.getLastFrameOutTime() > 0L)) {
            this.renderManager.dDq();
        }
    }

    public void setYuvDataCallback(YuvDataCallback dJICodecManager$YuvDataCallback0) {
        this.yuvDataCallback = dJICodecManager$YuvDataCallback0;
        DJIVideoDecoder dJIVideoDecoder0 = this.videoDecoder;
        if(dJIVideoDecoder0 != null) {
            if(this.yuvDataCallback != null) {
                dJIVideoDecoder0.setYuvDataCallBack(new dji.midware.interfaces.YuvDataCallback() {
                    {
                        DJICodecManager.this = dJICodecManager0;
                        super();
                    }

                    @Override  // dji.midware.interfaces.YuvDataCallback
                    public void onYuvDataReceived(MediaFormat mediaFormat0, ByteBuffer byteBuffer0, int v, int v1, int v2) {
                    }
                });
                return;
            }
            dJIVideoDecoder0.setYuvDataCallBack(null);
        }
    }

    public void switchSource(VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public void switchSource(VideoSource dJICodecManager$VideoSource0) {
    }
}

