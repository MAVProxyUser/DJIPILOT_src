package dji.sdk.camera;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.CameraSSDVideoLicense;
import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.CustomExpandNameSettings;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.LaserServiceMode;
import dji.common.camera.MultispectralExposureState.Callback;
import dji.common.camera.MultispectralStoragePhotoSettings;
import dji.common.camera.OriginalPhotoSettings;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CustomSettingsProfile;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.EIColor;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ExposureSensitivityMode;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.MultispectralDisplayMode;
import dji.common.camera.SettingsDefinitions.NDFilterMode;
import dji.common.camera.SettingsDefinitions.Orientation;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.SSDClipFileName;
import dji.common.camera.SettingsDefinitions.SSDColor;
import dji.common.camera.SettingsDefinitions.SSDLegacyColor;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.StorageLocation;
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
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.SettingsDefinitions.ZoomDirection;
import dji.common.camera.SettingsDefinitions.ZoomSpeed;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.camera.WatermarkSettings;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJICameraError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.base.BaseComponent;
import dji.sdk.media.MediaManager;
import java.util.List;

public abstract class Camera extends BaseComponent {
    public interface HistogramCallback {
        void onUpdate(short[] arg1);
    }

    public interface TapZoomStateCallback {
        void onUpdate(TapZoomState arg1);
    }

    public interface TemperatureDataCallback {
        void onUpdate(float arg1);
    }

    public interface TimeLapsePreviewCallback {
        void onGenerate(Bitmap arg1);
    }

    public interface VideoDataCallback {
        void onReceive(byte[] arg1, int arg2);
    }

    public static final String DisplayNameMavic2EnterpriseCamera;
    public static final String DisplayNameMavic2EnterpriseDual_IR;
    public static final String DisplayNameMavic2EnterpriseDual_VL;
    public static final String DisplayNameMavic2ProCamera;
    public static final String DisplayNameMavic2ZoomCamera;
    public static final String DisplayNameMavicAirCamera;
    public static final String DisplayNameMavicProCamera;
    public static final String DisplayNameP4MCamera;
    public static final String DisplayNamePhantom34KCamera;
    public static final String DisplayNamePhantom3AdvancedCamera;
    public static final String DisplayNamePhantom3ProfessionalCamera;
    public static final String DisplayNamePhantom3StandardCamera;
    public static final String DisplayNamePhantom4Camera;
    public static final String DisplayNameSparkCamera;
    public static final String DisplayNameX3;
    public static final String DisplayNameX4S;
    public static final String DisplayNameX5;
    public static final String DisplayNameX5R;
    public static final String DisplayNameX5S;
    public static final String DisplayNameX7;
    public static final String DisplayNameXT;
    public static final String DisplayNameXT2_IR;
    public static final String DisplayNameXT2_VL;
    public static final String DisplayNameXTS;
    public static final String DisplayNameZ3;
    public static final String DisplayNameZ30;
    public static final String DisplayNameZenmuseH20;
    public static final String DisplayNameZenmuseH20T;
    public static final String DisplaynamePhantom4AdvancedCamera;
    public static final String DisplaynamePhantom4PV2Camera;
    public static final String DisplaynamePhantom4ProCamera;
    public static final String DisplaynamePhantom4RTKCamera;
    private static final String TAG;
    public static final int XT2_IR_CAMERA_INDEX;
    protected Capabilities capabilities;
    protected boolean isXT2Camera;
    protected MediaManager mediaManager;
    protected Callback multispectralExposureStatesCallback;
    protected PlaybackManager playback;

    public void activateSSDVideoLicense(CameraSSDVideoLicense cameraSSDVideoLicense0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void clearLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
        super.destroy();
    }

    public void enterPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void exitPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void exitSensorCleaningMode(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void formatSDCard(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void formatSSD(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void formatStorage(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void getAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAntiFlickerFrequency(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getAperture(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAudioGain(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAudioRecordingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getAutoAEUnlockEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAutoLockGimbalEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getBeaconAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getCameraVideoStreamSource(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public Capabilities getCapabilities() {
    }

    public void getCaptureCameraStreamSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public int getComponentIndexForIRInXT2() {
        return 2;
    }

    public void getContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getCustomExpandDirectoryNameSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getCustomExpandFileNameSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDefogEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDewarpingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public String getDisplayName() {
        return null;
    }

    public void getDualFeedHorizontalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDualFeedVerticalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getEI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getEIColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getEIRange(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getExposureSensitivityMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFileIndexMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFlatMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusAssistantSettings(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    public void getFocusMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getFocusRingValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusRingValueUpperBound(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHDLiveViewEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHighQualityPreviewEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHistogramEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getHybridZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHybridZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getIRFilterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getISO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getLEDAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getLaserEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getLaserServiceMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public Lens getLens(int v) {
    }

    public void getLensInformation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public List getLenses() {
    }

    public void getMSXLevel(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getMechanicalShutterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMediaFileCustomInformation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public MediaManager getMediaManager() {
    }

    public void getMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMultispectralAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMultispectralDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMultispectralExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMultispectralExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getMultispectralMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getMultispectralShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getMultispectralStoragePhotoSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getNDFilterMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getOpticalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getOpticalZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getOpticalZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getOrientation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPanoOriginalPhotoSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoAEBCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoAspectRatio(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getPhotoBurstCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoPanoramaMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoQuickViewDuration(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoRAWBurstCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoTimeIntervalSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPhotoTimeLapseSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public PlaybackManager getPlaybackManager() {
    }

    public void getRecommendedEI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getRecordCameraStreamSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSSDClipFileName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSSDColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSSDLegacyColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSSDVideoLicense(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSSDVideoLicenses(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getSSDVideoRecordingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getSSDVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSaturation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSharpness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getShootPhotoMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getSpotMeteringTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getStorageLocation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getTapZoomEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getTapZoomMultiplier(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalACE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalBrightness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalCustomExternalSceneSettingsProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalDDE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalFFCMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalGainMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalIsothermLowerValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermMiddleValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalIsothermUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermUpperValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalMeasurementMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalMeteringArea(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalPalette(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalROI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalSSO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalScene(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalSpotMeteringTargetPoint(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalTemperatureUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getTurnOffFanWhenPossible(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoCaptionEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoFileCompressionStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVisionStabilizationEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getWatermarkSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getWhiteBalance(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void initSensorCleaningMode(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public boolean isAFCSupported() {
    }

    public boolean isAdjustableApertureSupported() {
    }

    public boolean isAdjustableFocalPointSupported() {
    }

    public boolean isAudioRecordingSupported() {
        return false;
    }

    public boolean isCaptureInVideoSupported() {
        return false;
    }

    public boolean isDigitalZoomSupported() {
        return false;
    }

    public boolean isEIModeSupported() {
    }

    public boolean isFlatCameraModeSupported() {
        return false;
    }

    public boolean isHybridZoomSupported() {
        return false;
    }

    public boolean isInterchangeableLensSupported() {
    }

    public boolean isInternalStorageSupported() {
        return false;
    }

    public boolean isMechanicalShutterSupported() {
    }

    public boolean isMediaDownloadModeSupported() {
    }

    public boolean isMeteringSupported() {
    }

    public boolean isMultiLensCameraSupported() {
    }

    public boolean isMultiVideoStreamSourceSupported() {
    }

    public boolean isNDFilterModeSupported() {
        return false;
    }

    public boolean isOpticalZoomSupported() {
    }

    public boolean isPhotoQuickViewSupported() {
        return true;
    }

    public boolean isPlaybackSupported() {
    }

    public boolean isSSDSupported() {
        return false;
    }

    public boolean isSupperResolutionSupported() {
    }

    public boolean isTapZoomSupported() {
        return false;
    }

    public boolean isThermalCamera() {
    }

    public boolean isTimeLapseSupported() {
    }

    public void loadSettingsFromProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void restoreFactorySettings(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void saveSettingsToProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAntiFlickerFrequency(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setAperture(Aperture settingsDefinitions$Aperture0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAudioGain(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAudioRecordingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAutoAEUnlockEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAutoLockGimbalEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setBeaconAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCameraVideoStreamSource(CameraVideoStreamSource cameraVideoStreamSource0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCameraVideoStreamSourceCallback(dji.common.camera.CameraVideoStreamSource.Callback cameraVideoStreamSource$Callback0) {
    }

    public void setCaptureCameraStreamSettings(CameraStreamSettings cameraStreamSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setColor(CameraColor settingsDefinitions$CameraColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setCustomExpandDirectoryNameSettings(CustomExpandNameSettings customExpandNameSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCustomExpandFileNameSettings(CustomExpandNameSettings customExpandNameSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDefogEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setDewarpingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDigitalZoomFactor(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setDisplayMode(DisplayMode settingsDefinitions$DisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDualFeedHorizontalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDualFeedVerticalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setEI(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setEIColor(EIColor settingsDefinitions$EIColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setExposureSensitivityMode(ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureSettingsCallback(dji.common.camera.ExposureSettings.Callback exposureSettings$Callback0) {
    }

    public void setFileIndexMode(FileIndexMode settingsDefinitions$FileIndexMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFlatMode(FlatCameraMode settingsDefinitions$FlatCameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setFocusAssistantSettings(FocusAssistantSettings focusAssistantSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFocusMode(FocusMode settingsDefinitions$FocusMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setFocusRingValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFocusStateCallback(dji.common.camera.FocusState.Callback focusState$Callback0) {
    }

    public void setFocusTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHDLiveViewEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHighQualityPreviewEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHistogramCallback(HistogramCallback camera$HistogramCallback0) {
    }

    public void setHistogramEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHybridZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setIRFilterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setISO(ISO settingsDefinitions$ISO0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setLEDAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setLaserEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setLaserServiceMode(LaserServiceMode laserServiceMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setLogExportStateCallback(dji.common.camera.LogExportState.Callback logExportState$Callback0) {
    }

    public void setMSXLevel(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMechanicalShutterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMediaFileCallback(dji.sdk.media.MediaFile.Callback mediaFile$Callback0) {
    }

    public void setMediaFileCustomInformation(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setMode(CameraMode settingsDefinitions$CameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralDisplayMode(MultispectralDisplayMode settingsDefinitions$MultispectralDisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralExposureStateCallback(Callback multispectralExposureState$Callback0) {
        this.multispectralExposureStatesCallback = multispectralExposureState$Callback0;
    }

    public void setMultispectralMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMultispectralStoragePhotoSettings(MultispectralStoragePhotoSettings multispectralStoragePhotoSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setNDFilterMode(NDFilterMode settingsDefinitions$NDFilterMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setOpticalZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setOrientation(Orientation settingsDefinitions$Orientation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPIPPosition(PIPPosition settingsDefinitions$PIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPanoOriginalPhotoSettings(OriginalPhotoSettings originalPhotoSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoAEBCount(PhotoAEBCount settingsDefinitions$PhotoAEBCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoAspectRatio(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoBurstCount(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoFileFormat(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoPanoramaMode(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoQuickViewDuration(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoRAWBurstCount(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoTimeIntervalSettings(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoTimeLapseSettings(PhotoTimeLapseSettings photoTimeLapseSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRecordCameraStreamSettings(CameraStreamSettings cameraStreamSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    @Deprecated
    public void setSDCardStateCallBack(dji.common.camera.StorageState.Callback storageState$Callback0) {
    }

    public void setSDCardStateCallBackForXT(dji.common.camera.StorageState.Callback storageState$Callback0) {
    }

    public void setSSDClipFileName(SSDClipFileName settingsDefinitions$SSDClipFileName0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSSDColor(SSDColor settingsDefinitions$SSDColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSSDLegacyColor(SSDLegacyColor settingsDefinitions$SSDLegacyColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSSDStateCallback(dji.common.camera.SSDState.Callback sSDState$Callback0) {
    }

    public void setSSDVideoRecordingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setSSDVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSaturation(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSharpness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setShootPhotoMode(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSpotMeteringTarget(Point point0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setStorageLocation(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setStorageStateCallBack(dji.common.camera.StorageState.Callback storageState$Callback0) {
    }

    public void setSuperResolutionCaptureArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSuperResolutionStateCallback(dji.common.camera.SuperResolutionState.Callback superResolutionState$Callback0) {
    }

    public void setSystemStateCallback(dji.common.camera.SystemState.Callback systemState$Callback0) {
    }

    public void setTapZoomEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTapZoomMultiplier(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTapZoomStateCallback(TapZoomStateCallback camera$TapZoomStateCallback0) {
    }

    public void setThermalACE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalAreaTemperatureAggregationsCallback(dji.common.camera.ThermalAreaTemperatureAggregations.Callback thermalAreaTemperatureAggregations$Callback0) {
    }

    public void setThermalAtmosphericTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalAtmosphericTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalBackgroundTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalBrightness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalCustomExternalSceneSettingsProfile(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalDDE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalDigitalZoomFactor(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalExternalSceneSettingsCallback(dji.common.camera.ThermalExternalSceneSettings.Callback thermalExternalSceneSettings$Callback0) {
    }

    public void setThermalFFCMode(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalGainMode(ThermalGainMode settingsDefinitions$ThermalGainMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermLowerValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalIsothermMiddleValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermUnit(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermUpperValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalMeasurementMode(ThermalMeasurementMode thermalMeasurementMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalMeteringArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalPalette(ThermalPalette settingsDefinitions$ThermalPalette0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalROI(ThermalROI settingsDefinitions$ThermalROI0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalSSO(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalScene(ThermalScene settingsDefinitions$ThermalScene0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalSceneEmissivity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalSpotMeteringTargetPoint(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalTemperatureCallback(TemperatureDataCallback camera$TemperatureDataCallback0) {
    }

    public void setThermalTemperatureUnit(TemperatureUnit settingsDefinitions$TemperatureUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowReflectedTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowReflection(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTimeLapsePreviewCallback(TimeLapsePreviewCallback camera$TimeLapsePreviewCallback0) {
    }

    public void setTurnOffFanWhenPossible(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setVideoCaptionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoFileCompressionStandard(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoFileFormat(VideoFileFormat settingsDefinitions$VideoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoStandard(VideoStandard settingsDefinitions$VideoStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVisionStabilizationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setWatermarkSettings(WatermarkSettings watermarkSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setWhiteBalance(WhiteBalance whiteBalance0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startContinuousOpticalZoom(ZoomDirection settingsDefinitions$ZoomDirection0, ZoomSpeed settingsDefinitions$ZoomSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void startRecordVideo(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startSensorCleaning(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void startShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopContinuousOpticalZoom(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void stopRecordVideo(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void tapZoomAtTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void triggerThermalFFC(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

