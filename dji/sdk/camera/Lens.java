package dji.sdk.camera;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.CameraInfraredSensorState;
import dji.common.camera.ExposureSettings.Callback;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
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
import dji.common.error.DJICameraError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.callback.CallbackThreadMgr;

public abstract class Lens {
    public interface CameraInfraredSensorStateCallback {
        void onUpdate(CameraInfraredSensorState arg1);
    }

    public interface TapZoomStateCallback {
        void onUpdate(TapZoomState arg1);
    }

    public interface TemperatureDataCallback {
        void onUpdate(float arg1);
    }

    public interface ThermalGlobalTemperatureCallback {
        void onUpdate(float arg1, float arg2);
    }

    protected int cameraIndex;
    protected LensCapabilities lensCapabilities;
    protected int lensIndex;

    public void destroy() {
    }

    public void getAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAntiFlickerFrequency(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAperture(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAutoAEUnlockEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public int getCameraIndex() {
        return this.cameraIndex;
    }

    public LensCapabilities getCapabilities() {
    }

    public void getColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public String getDisplayName() {
    }

    public void getDualFeedHorizontalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDualFeedVerticalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusAssistantSettings(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    public void getFocusMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusRingValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusRingValueUpperBound(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFocusTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHybridZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHybridZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getIRFilterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getISO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public int getIndex() {
    }

    public void getMSXLevel(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMechanicalShutterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getOpticalZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getOpticalZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getPhotoAspectRatio(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getPhotoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSaturation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getSharpness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSpotMeteringTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getTapZoomEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getTapZoomMultiplier(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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
    }

    public void getThermalGainMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalGainModeRange(ThermalGainMode settingsDefinitions$ThermalGainMode0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermLowerValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalIsothermMiddleValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void getThermalSpotMeteringTargetPoint(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getThermalTemperatureUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public LensType getType() {
    }

    public void getVideoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVideoStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getWhiteBalance(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getZoomBoxRelativeFov(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public boolean isAdjustableApertureSupported() {
    }

    public boolean isAdjustableFocalPointSupported() {
    }

    public boolean isDigitalZoomSupported() {
    }

    public boolean isHybridZoomSupported() {
    }

    public boolean isMechanicalShutterSupported() {
    }

    public boolean isOpticalZoomSupported() {
    }

    public boolean isTapZoomSupported() {
    }

    public boolean isThermalLens() {
    }

    public void setAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAntiFlickerFrequency(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAperture(Aperture settingsDefinitions$Aperture0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAutoAEUnlockEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCameraIndex(int v) {
    }

    public void setCameraInfraredSensorStateCallback(CameraInfraredSensorStateCallback lens$CameraInfraredSensorStateCallback0) {
    }

    public void setColor(CameraColor settingsDefinitions$CameraColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDigitalZoomFactor(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDisplayMode(DisplayMode settingsDefinitions$DisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDualFeedHorizontalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDualFeedVerticalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setExposureSettingsCallback(Callback exposureSettings$Callback0) {
    }

    public void setFocusAssistantSettings(FocusAssistantSettings focusAssistantSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFocusMode(FocusMode settingsDefinitions$FocusMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFocusRingValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFocusStateCallback(dji.common.camera.FocusState.Callback focusState$Callback0) {
    }

    public void setFocusTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHybridZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setIRFilterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setISO(ISO settingsDefinitions$ISO0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setIndex(int v) {
        this.lensIndex = v;
    }

    public void setInfraredThermalCameraSensorBurningProtectionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setInfraredThermalCameraShutterEnabled(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setLaserMeasureInformationCallback(dji.common.camera.LaserMeasureInformation.Callback laserMeasureInformation$Callback0) {
    }

    public void setMSXLevel(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMechanicalShutterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setOpticalZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPIPPosition(PIPPosition settingsDefinitions$PIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setPhotoAspectRatio(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setPhotoFileFormat(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSaturation(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setSharpness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSpotMeteringTarget(Point point0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setTapZoomEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTapZoomMultiplier(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTapZoomStateCallback(TapZoomStateCallback lens$TapZoomStateCallback0) {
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

    public void setThermalGlobalTemperatureCallback(ThermalGlobalTemperatureCallback lens$ThermalGlobalTemperatureCallback0) {
    }

    public void setThermalIsothermEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermLowerValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermMiddleValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalIsothermUnit(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalIsothermUpperValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalMeasurementMode(ThermalMeasurementMode thermalMeasurementMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalMeteringArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalPalette(ThermalPalette settingsDefinitions$ThermalPalette0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalROI(ThermalROI settingsDefinitions$ThermalROI0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalSSO(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalScene(ThermalScene settingsDefinitions$ThermalScene0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalSceneEmissivity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalSpotMeteringTargetPoint(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalTemperatureCallback(TemperatureDataCallback lens$TemperatureDataCallback0) {
    }

    public void setThermalTemperatureUnit(TemperatureUnit settingsDefinitions$TemperatureUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalWindowReflectedTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowReflection(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void setThermalWindowTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setThermalWindowTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoFileFormat(VideoFileFormat settingsDefinitions$VideoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVideoStandard(VideoStandard settingsDefinitions$VideoStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setWhiteBalance(WhiteBalance whiteBalance0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void startContinuousOpticalZoom(ZoomDirection settingsDefinitions$ZoomDirection0, ZoomSpeed settingsDefinitions$ZoomSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopContinuousOpticalZoom(CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    public void tapZoomAtTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void triggerThermalFFC(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

