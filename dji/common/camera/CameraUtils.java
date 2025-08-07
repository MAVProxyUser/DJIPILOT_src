package dji.common.camera;

import dji.common.flightcontroller.flightassistant.NavigationMode;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;

public class CameraUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RecordVideoTimeoutLock extends Enum {
        private static final RecordVideoTimeoutLock[] $VALUES;
        public static final enum RecordVideoTimeoutLock TIMEOUT_LOCK_0;
        public static final enum RecordVideoTimeoutLock TIMEOUT_LOCK_1;
        public static final enum RecordVideoTimeoutLock TIMEOUT_LOCK_2;
        private CountDownLatch countDownLatch;
        private int index;
        private boolean result;
        private boolean threadInitiatedState;

        static {
        }

        private RecordVideoTimeoutLock(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static RecordVideoTimeoutLock getInstance(int v) {
        }

        public boolean getResult() {
        }

        public boolean getThreadInitiatedState() {
            return this.threadInitiatedState;
        }

        public void reset() {
            this.countDownLatch = new CountDownLatch(1);
            this.result = false;
            this.threadInitiatedState = true;
        }

        public void setResult(boolean z) {
            this.countDownLatch.countDown();
            this.result = z;
            this.threadInitiatedState = false;
        }

        public static RecordVideoTimeoutLock valueOf(String s) {
        }

        public static RecordVideoTimeoutLock[] values() {
        }

        public void waitResult() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ShootPhotoTimeoutLock extends Enum {
        private static final ShootPhotoTimeoutLock[] $VALUES;
        public static final enum ShootPhotoTimeoutLock TIMEOUT_LOCK_0;
        public static final enum ShootPhotoTimeoutLock TIMEOUT_LOCK_1;
        public static final enum ShootPhotoTimeoutLock TIMEOUT_LOCK_2;
        private CountDownLatch countDownLatch;
        private int index;
        private boolean result;
        private boolean threadInitiatedState;

        static {
        }

        private ShootPhotoTimeoutLock(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static ShootPhotoTimeoutLock getInstance(int v) {
        }

        public boolean getResult() {
        }

        public boolean getThreadInitiatedState() {
            return this.threadInitiatedState;
        }

        public void reset() {
            this.countDownLatch = new CountDownLatch(1);
            this.result = false;
            this.threadInitiatedState = true;
        }

        public void setResult(boolean z) {
            this.countDownLatch.countDown();
            this.result = z;
            this.threadInitiatedState = false;
        }

        public static ShootPhotoTimeoutLock valueOf(String s) {
            return (ShootPhotoTimeoutLock)Enum.valueOf(ShootPhotoTimeoutLock.class, s);
        }

        public static ShootPhotoTimeoutLock[] values() {
        }

        public void waitResult() {
        }
    }

    public static int convertISOToInt(ISO settingsDefinitions$ISO0) {
    }

    public static ISO convertIntToISO(int v) {
    }

    public static CameraType getCameraType(int v) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(v, "CameraType"));
        return dJISDKCacheParamValue0 == null ? null : ((CameraType)dJISDKCacheParamValue0.getData());
    }

    public static ExposureSensitivityMode getExposureSensitivityMode(int v) {
    }

    public static LensType getLensType(int v, int v1) {
    }

    public static NavigationMode getNavigationMode(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public static ExposureCompensation getRealCameraExposureCompensation(int v) {
    }

    public static ExposureCompensation getRealCameraExposureCompensation(int v, int v1) {
    }

    public static ShutterSpeed getRealShutterSpeed(boolean z, int v, int v1) {
    }

    public static CameraSSDVideoLicense getSSDVideoLicense(int v) {
    }

    public static boolean getSSDVideoRecordingEnabled(int v) {
    }

    public static int[] getShutterSpeedCmdData(ShutterSpeed settingsDefinitions$ShutterSpeed0) {
        if(settingsDefinitions$ShutterSpeed0 != null && settingsDefinitions$ShutterSpeed0 != ShutterSpeed.UNKNOWN) {
            int[] arr_v = {-1, -1, -1};
            String[] arr_s = settingsDefinitions$ShutterSpeed0.name().replace("SHUTTER_SPEED_", "").split("_");
            if((settingsDefinitions$ShutterSpeed0.value() < 1.0f)) {
                arr_v[0] = 1;
                if(arr_s.length == 2) {
                    arr_v[1] = Integer.parseInt(arr_s[1]);
                    arr_v[2] = 0;
                    return arr_v;
                }
                if(arr_s.length != 4 || !arr_s[2].equals("DOT")) {
                    return arr_v;
                }
                arr_v[1] = Integer.parseInt(arr_s[1]);
                arr_v[2] = Integer.parseInt(arr_s[3]);
                return arr_v;
            }
            arr_v[0] = 0;
            if(arr_s.length == 1) {
                arr_v[1] = Integer.parseInt(arr_s[0]);
                arr_v[2] = 0;
                return arr_v;
            }
            if(arr_s.length == 3 && (arr_s[1].equals("DOT"))) {
                arr_v[1] = Integer.parseInt(arr_s[0]);
                arr_v[2] = Integer.parseInt(arr_s[2]);
            }
            return arr_v;
        }
        return null;
    }

    public static boolean isDualLightCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isGD610Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isGDCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isInActionMode(int v) {
    }

    public static boolean isInspire2Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isInternalStorageReady(int v) {
    }

    public static boolean isLogExporting(int v) {
    }

    public static boolean isMavicAirCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isNavigationMode(FlatCameraMode settingsDefinitions$FlatCameraMode0) {
        return settingsDefinitions$FlatCameraMode0 == FlatCameraMode.PHOTO_PANORAMA || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.PHOTO_HYPER_LAPSE || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_BOOMERANG || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_CIRCLE || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_DOLLY_ZOOM || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_DRONIE || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_HELIX || settingsDefinitions$FlatCameraMode0 == FlatCameraMode.VIDEO_ROCKET;
    }

    public static boolean isP4ProCamera(CameraType settingsDefinitions$CameraType0) {
        return CameraType.DJICameraTypeFC6310 == settingsDefinitions$CameraType0 || CameraType.DJICameraTypeFC6310S == settingsDefinitions$CameraType0;
    }

    public static boolean isPayloadCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isPhotoActionExecutable(int v) {
        return (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootPhotoEnabled"))) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsStoringPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingBurstPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingIntervalPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingPanoramaPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingShallowFocusPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingRawBurstPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingSinglePhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingRawBurstPhoto")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingSinglePhotoInRAWFormat")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingSuperResolutionPhoto"));
    }

    public static boolean isProductSupportPanoSphere() {
    }

    public static boolean isRecordActionExecutable(int v) {
    }

    public static boolean isSDCardReady(int v) {
        CameraMode settingsDefinitions$CameraMode0 = (CameraMode)CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "Mode");
        long v1 = CacheHelper.toLong(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardAvailableCaptureCount"));
        int v2 = CacheHelper.toInt(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardAvailableRecordingTimeInSeconds"));
        return (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsInserted"))) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsInitializing")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsReadOnly")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardHasError")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsFull")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsBusy")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsFormatting")) && !CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsInvalidFormat")) && (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "SDCardIsVerified"))) && (settingsDefinitions$CameraMode0 == CameraMode.SHOOT_PHOTO && v1 > 0L || settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO && v2 > 0);
    }

    public static boolean isShootingPhoto(int v) {
        return (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingBurstPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingIntervalPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingPanoramaPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingShallowFocusPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingRawBurstPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingSinglePhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingRawBurstPhoto"))) || (CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "IsShootingSinglePhotoInRAWFormat")));
    }

    public static boolean isSparkCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isStorageAvailable(int v) {
    }

    public static boolean isSupportDefog(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isSupportHistogram(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isSupportMFDemarcate(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isSupportMechanicalShutter(CameraType settingsDefinitions$CameraType0, boolean z) {
    }

    public static boolean isSupportMultiStorage(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isSupportWatermark(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isWM240Camera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isWM245DualCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean isWM245ZoomCamera(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC245_IMX477;
    }

    public static boolean isXT2Camera(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705;
    }

    public static boolean isXTCamera(CameraType settingsDefinitions$CameraType0) {
    }

    public static boolean supportCameraManualFocus(CameraType settingsDefinitions$CameraType0) {
        return !DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(null) && (settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC550 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC550Raw || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeCV600 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220S || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336 || (CameraUtils.isInspire2Camera(settingsDefinitions$CameraType0)) || (CameraUtils.isGDCamera(settingsDefinitions$CameraType0)));
    }

    class dji.common.camera.CameraUtils.1 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;

        static {
        }
    }

}

