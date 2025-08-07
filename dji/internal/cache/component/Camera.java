package dji.internal.cache.component;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.cache.SdkCacheComponent;
import dji.internal.cache.SdkCacheProduct;
import dji.internal.cache.base.SdkBaseCache.ReadResultCallback;
import dji.internal.cache.base.SdkBaseCache.WriteResultCallback;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class Camera extends SdkCacheComponent {
    static class DefaultGetCallback implements CompletionCallback {
        private ReadResultCallback jpk;

        public DefaultGetCallback(ReadResultCallback sdkBaseCache$ReadResultCallback0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallback
        public void onResult(DJIError dJIError0) {
        }
    }

    class DefaultSetCallback implements CompletionCallback {
        private WriteResultCallback jpl;
        private Key jpm;
        final Camera jpn;
        private Object value;

        public DefaultSetCallback(Camera camera0, WriteResultCallback sdkBaseCache$WriteResultCallback0, Key camera$Key0, Object object0) {
        }

        @Override  // dji.common.util.CommonCallbacks$CompletionCallback
        public void onResult(DJIError dJIError0) {
            WriteResultCallback sdkBaseCache$WriteResultCallback0 = this.jpl;
            if(sdkBaseCache$WriteResultCallback0 != null) {
                if(dJIError0 == null) {
                    sdkBaseCache$WriteResultCallback0.onSuccess();
                    Camera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jpn, this.jpm, this.value);
                    return;
                }
                sdkBaseCache$WriteResultCallback0.onFails(dJIError0);
            }
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Key extends Enum {
        public static final enum Key AEBParam;
        public static final enum Key AELock;
        public static final enum Key AntiFlicker;
        public static final enum Key Aperture;
        public static final enum Key AudioRecordEnabled;
        public static final enum Key CameraDeletePhotoOperation;
        public static final enum Key CameraFileIndexMode;
        public static final enum Key CameraMediaFileDeleteStatus;
        public static final enum Key CameraMediaFileType;
        public static final enum Key CameraPlaybackMode;
        public static final enum Key CameraVideoPlaybackOperation;
        public static final enum Key Contrast;
        public static final enum Key DigitalFilter;
        public static final enum Key ExposureCompensation;
        public static final enum Key ExposureMode;
        public static final enum Key Hue;
        public static final enum Key ISO;
        public static final enum Key LensFocusAssistantEnabled;
        public static final enum Key LensFocusMode;
        public static final enum Key LensFocusRingValue;
        public static final enum Key LensFocusRingValueUpperBound;
        public static final enum Key LensFocusTarget;
        public static final enum Key LensInformation;
        public static final enum Key MeteringMode;
        public static final enum Key Mode;
        public static final enum Key PhotoBurstCount;
        public static final enum Key PhotoFileFormat;
        public static final enum Key PhotoIntervalParam;
        public static final enum Key PhotoQuality;
        public static final enum Key PhotoRatio;
        public static final enum Key PhotoTimeLapseIntervalDurationAndFileFormat;
        public static final enum Key QuickViewEnabled;
        public static final enum Key QuickViewParam;
        public static final enum Key Saturation;
        public static final enum Key Sharpness;
        public static final enum Key ShootPhotoMode;
        public static final enum Key ShutterSpeed;
        public static final enum Key SpotMeteringArea;
        public static final enum Key VideoFileFormat;
        public static final enum Key VideoResolutionAndFrameRate;
        public static final enum Key VideoSlowMotionEnabled;
        public static final enum Key VideoStandard;
        public static final enum Key WhiteBalance;
        private static final Key[] jpo;
        private boolean supportGetter;
        private boolean supportPush;
        private boolean supportSetter;
        private Class valueClass;

        static {
        }

        private Key(String s, int v) {
        }

        private Key(String s, int v, Class class0) {
        }

        private Key(String s, int v, Class class0, boolean z, boolean z1, boolean z2) {
        }

        static Class Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key camera$Key0) {
        }

        public boolean isSupportPush() {
        }

        public static Key valueOf(String s) {
        }

        public static Key[] values() {
        }
    }

    private dji.sdk.camera.Camera camera;

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key camera$Key0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key camera$Key0, Object object0, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
        dji.sdk.camera.Camera camera0 = this.camera;
        if(camera0 != null && object0 != null) {
            try {
                camera0.getClass().getMethod("set" + camera$Key0, object0.getClass(), DefaultGetCallback.class).invoke(this.camera, object0, new DefaultSetCallback(this, sdkBaseCache$WriteResultCallback0, camera$Key0, object0));
                return true;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                return false;
            }
        }
        return false;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera camera0, Object object0, Object object1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key camera$Key0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Key camera$Key0, Object object0, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    @Override  // dji.internal.cache.base.SdkDefaultCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ReadResultCallback sdkBaseCache$ReadResultCallback0) {
    }

    @Override  // dji.internal.cache.base.SdkDefaultCache
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, WriteResultCallback sdkBaseCache$WriteResultCallback0) {
    }

    public static Camera cXH() {
        return (Camera)SdkCacheProduct.cXF().getValue(dji.internal.cache.SdkCacheProduct.Key.Camera);
    }

    private void cXI() {
    }

    public void onEvent3BackgroundThread(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

