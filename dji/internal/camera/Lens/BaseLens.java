package dji.internal.camera.Lens;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.ExposureSettings.Callback;
import dji.common.camera.ExposureSettings;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.GainModeTemperatureRange;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.LensType;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.TapZoomState;
import dji.common.camera.SettingsDefinitions.TemperatureUnit;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.SettingsDefinitions.ZoomDirection;
import dji.common.camera.SettingsDefinitions.ZoomSpeed;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.camera.Lens.CameraInfraredSensorStateCallback;
import dji.sdk.camera.Lens.TapZoomStateCallback;
import dji.sdk.camera.Lens.ThermalGlobalTemperatureCallback;
import dji.sdk.camera.Lens;
import dji.sdk.camera.LensCapabilities;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class BaseLens extends Lens {
    protected static final String COMPONENT;
    private static final String TAG;
    private Callback jqQ;
    private TapZoomStateCallback jqR;
    private ThermalGlobalTemperatureCallback jqS;
    private CameraInfraredSensorStateCallback jqT;
    private ExposureSettings jqU;
    private TapZoomState jqV;
    private float jqW;
    private float jqX;
    private boolean jqY;
    private boolean jqZ;
    private DJIParamAccessListener listener;

    static {
    }

    static float Wwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static CameraInfraredSensorStateCallback Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static ThermalGlobalTemperatureCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
        return baseLens0.jqS;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static TapZoomState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static TapZoomStateCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, float f) {
    }

    static ExposureSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, boolean z) {
        baseLens0.jqZ = z;
        return z;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, float f) {
        baseLens0.jqW = f;
        return f;
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0) {
        return baseLens0.jqQ;
    }

    static ExposureSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, ExposureSettings exposureSettings0) {
    }

    static TapZoomState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, TapZoomState settingsDefinitions$TapZoomState0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, s, object0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseLens jra;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, Object[] arr_object) {

        class dji.internal.camera.Lens.BaseLens.10 implements DJIActionCallback {
            final BaseLens jra;
            final CompletionCallback val$callback;

            dji.internal.camera.Lens.BaseLens.10(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseLens.this = baseLens0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.Lens.BaseLens.9 implements DJIGetCallback {
            final BaseLens jra;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.Lens.BaseLens.9(BaseLens baseLens0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJISDKCacheParamValue0.getData());
            }
        }

    }

    protected void cXU() {

        class dji.internal.camera.Lens.BaseLens.1 implements DJIParamAccessListener {
            final BaseLens jra;

            dji.internal.camera.Lens.BaseLens.1() {
                BaseLens.this = baseLens0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    protected void cXV() {
    }

    private void cXW() {
        CallbackThreadMgr.post(new Runnable() {
            final BaseLens jra;

            @Override
            public void run() {
            }
        });
    }

    private void cXX() {
        CallbackThreadMgr.post(new Runnable() {
            final BaseLens jra;

            @Override
            public void run() {
            }
        });
    }

    private void cXY() {
        CallbackThreadMgr.post(new Runnable() {
            final BaseLens jra;

            @Override
            public void run() {
            }
        });
    }

    private void cXZ() {
        CallbackThreadMgr.post(new Runnable() {
            final BaseLens jra;

            @Override
            public void run() {
            }
        });
    }

    @Override  // dji.sdk.camera.Lens
    public void destroy() {
    }

    @Override  // dji.sdk.camera.Lens
    public void getAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getAntiFlickerFrequency(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getAperture(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Aperture", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getAutoAEUnlockEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public int getCameraIndex() {
    }

    @Override  // dji.sdk.camera.Lens
    public void getColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DisplayModeForXT2", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public String getDisplayName() {
        return (String)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "LensDisplayName");
    }

    @Override  // dji.sdk.camera.Lens
    public void getDualFeedHorizontalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getDualFeedVerticalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ExposureCompensation", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getFocusAssistantSettings(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {

        class dji.internal.camera.Lens.BaseLens.3 implements DJIGetCallback {
            final CompletionCallbackWithTwoParam jpQ;
            final BaseLens jra;

            dji.internal.camera.Lens.BaseLens.3(BaseLens baseLens0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Lens
    public void getFocusMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getFocusRingValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getFocusRingValueUpperBound(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getFocusTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getHybridZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getHybridZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getIRFilterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getISO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public int getIndex() {
    }

    @Override  // dji.sdk.camera.Lens
    public void getMSXLevel(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getMechanicalShutterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getPhotoAspectRatio(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getPhotoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getSaturation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getSharpness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getSpotMeteringTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getTapZoomEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getTapZoomMultiplier(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalACE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalBrightness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalCustomExternalSceneSettingsProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalDDE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalFFCMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalGainMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalGainModeRange(ThermalGainMode settingsDefinitions$ThermalGainMode0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.Lens.BaseLens.7 implements CompletionCallbackWith {
            final BaseLens jra;
            final ThermalGainMode jrb;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.Lens.BaseLens.7(BaseLens baseLens0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, ThermalGainMode settingsDefinitions$ThermalGainMode0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GainModeTemperatureRange settingsDefinitions$GainModeTemperatureRange0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalIsothermEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalIsothermLowerValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalIsothermLowerValue", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalIsothermMiddleValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalIsothermUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalIsothermUnit", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalIsothermUpperValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalMeasurementMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalMeteringArea(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalPalette(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalPalette", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalROI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalROI", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalSSO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalScene(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalSpotMeteringTargetPoint(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getThermalTemperatureUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public LensType getType() {
    }

    @Override  // dji.sdk.camera.Lens
    public void getVideoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("VideoFileFormat", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Lens
    public void getVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getVideoStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getWhiteBalance(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void getZoomBoxRelativeFov(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isAdjustableApertureSupported() {
        return CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "IsAdjustableApertureSupported"));
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isDigitalZoomSupported() {
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isHybridZoomSupported() {
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isMechanicalShutterSupported() {
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isTapZoomSupported() {
        return CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "isTapZoomSupported"));
    }

    @Override  // dji.sdk.camera.Lens
    public boolean isThermalLens() {
        return CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "isThermalLens"));
    }

    protected void removeAllListeners() {
    }

    @Override  // dji.sdk.camera.Lens
    public void setAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setAntiFlickerFrequency(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setAperture(Aperture settingsDefinitions$Aperture0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setAutoAEUnlockEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "AutoAEUnlockEnabled", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setCameraIndex(int v) {
        this.cameraIndex = v;
    }

    @Override  // dji.sdk.camera.Lens
    public void setCameraInfraredSensorStateCallback(CameraInfraredSensorStateCallback lens$CameraInfraredSensorStateCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setColor(CameraColor settingsDefinitions$CameraColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setDigitalZoomFactor(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setDisplayMode(DisplayMode settingsDefinitions$DisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setDualFeedHorizontalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setDualFeedVerticalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureCompensation0, "ExposureCompensation", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setExposureSettingsCallback(Callback exposureSettings$Callback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setFocusAssistantSettings(FocusAssistantSettings focusAssistantSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(focusAssistantSettings0, "FocusAssistantSettings", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setFocusMode(FocusMode settingsDefinitions$FocusMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setFocusRingValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setFocusTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setHybridZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setIRFilterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setISO(ISO settingsDefinitions$ISO0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setIndex(int v) {
        this.lensIndex = v;
        this.cXU();
        this.cXV();
        this.lensCapabilities = new LensCapabilities(this.cameraIndex, this.lensIndex);
    }

    @Override  // dji.sdk.camera.Lens
    public void setInfraredThermalCameraSensorBurningProtectionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setInfraredThermalCameraShutterEnabled(CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("InfraredThermalCameraShutterEnabled", commonCallbacks$CompletionCallback0, new Object[0]);
    }

    @Override  // dji.sdk.camera.Lens
    public void setMSXLevel(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setMechanicalShutterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setPIPPosition(PIPPosition settingsDefinitions$PIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setPhotoAspectRatio(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setPhotoFileFormat(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, "PhotoFileFormat", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setSaturation(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "Saturation", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setSharpness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "Sharpness", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShutterSpeed0, "ShutterSpeed", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setSpotMeteringTarget(Point point0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0, "SpotMeteringTarget", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setTapZoomEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setTapZoomMultiplier(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setTapZoomStateCallback(TapZoomStateCallback lens$TapZoomStateCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalACE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "ThermalACE", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalAtmosphericTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalAtmosphericTemperature", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalAtmosphericTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalBackgroundTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalBrightness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "ThermalBrightness", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalCustomExternalSceneSettingsProfile(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalDDE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalDigitalZoomFactor(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalFFCMode(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalGainMode(ThermalGainMode settingsDefinitions$ThermalGainMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalGlobalTemperatureCallback(ThermalGlobalTemperatureCallback lens$ThermalGlobalTemperatureCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalIsothermEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "ThermalIsothermEnabled", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalIsothermLowerValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalIsothermMiddleValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalIsothermUnit(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalIsothermUpperValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "ThermalIsothermUpperValue", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalMeasurementMode(ThermalMeasurementMode thermalMeasurementMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalMeteringArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, "ThermalMeteringArea", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalPalette(ThermalPalette settingsDefinitions$ThermalPalette0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalROI(ThermalROI settingsDefinitions$ThermalROI0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalSSO(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalScene(ThermalScene settingsDefinitions$ThermalScene0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalSceneEmissivity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalSpotMeteringTargetPoint(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pointF0, "ThermalSpotMeteringTargetPoint", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalTemperatureUnit(TemperatureUnit settingsDefinitions$TemperatureUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$TemperatureUnit0, "temperatureUnitInSpot", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalWindowReflectedTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalWindowReflection(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalWindowTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalWindowTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setVideoFileFormat(VideoFileFormat settingsDefinitions$VideoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, "ResolutionFrameRate", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Lens
    public void setVideoStandard(VideoStandard settingsDefinitions$VideoStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setWhiteBalance(WhiteBalance whiteBalance0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void startContinuousOpticalZoom(ZoomDirection settingsDefinitions$ZoomDirection0, ZoomSpeed settingsDefinitions$ZoomSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void stopContinuousOpticalZoom(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void tapZoomAtTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void triggerThermalFFC(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

