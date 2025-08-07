package dji.sdksharedlib.hardware.module.camera.push;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalProfile.Builder;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.TauVideoFormat;
import dji.common.camera.ThermalVersion;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ThermalParamsPushModule extends BaseCameraModule {
    private static final String TAG;
    private static final int lTT;
    private static final int lTU;
    private static final int lTV;
    private static final int lTW;
    private static final int lTX;
    private static final int lTY;
    private static final int lTZ;
    private static final int lUa;
    private static final int lUb;
    private static final int lUc;

    static {
    }

    protected ThermalDigitalZoomFactor Tk(int v) {
    }

    private PhotoTimeIntervalSettings Tq(int v) {
    }

    private PhotoFileFormat Ts(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
        int v = dataCameraGetPushTauParam0.getImageFormat();
        PhotoFileFormat settingsDefinitions$PhotoFileFormat0 = this.Ts(dataCameraGetPushTauParam0.getImageFormat());
        VideoStandard settingsDefinitions$VideoStandard0 = this.dk(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps());
        VideoFileFormat settingsDefinitions$VideoFileFormat0 = VideoFileFormat.find(dataCameraGetPushTauParam0.getVideoFileFormat());
        ResolutionAndFrameRate resolutionAndFrameRate0 = DJICameraEnumMappingUtil.wrapResolutionAndFrameRate(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "PhotoFormat");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, this.AY("PhotoFileFormat"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoStandard0, this.AY("VideoStandard"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoFileFormat0, this.AY("VideoFileFormat"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, this.AY("ResolutionFrameRate"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode.find(dataCameraGetPushTauParam0.getDisplayModeOfLiveStream()), this.AY("DisplayModeForXT2"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PIPPosition.find(dataCameraGetPushTauParam0.getPipModeOfLiveStream()), this.AY("PipModeForXT2"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushTauParam0.getBlendingLevel(), this.AY("BlendingLevel"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushTauParam0.getHorizontalPosition(), this.AY("DualFeedHorizontalAlignmentOffset"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushTauParam0.getVerticalPosition(), this.AY("DualFeedVerticalAlignmentOffset"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new TauVideoFormat(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps()), "ThermalVideoFormat");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Tq(dataCameraGetPushTauParam0.getPhotoInterval()), this.AY("PhotoTimeIntervalSettings"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Tk(dataCameraGetPushTauParam0.getZoomScale()), this.AY("ThermalDigitalZoomFactor"));
        boolean z = dataCameraGetPushTauParam0.isIsothermEnable();
        int v1 = dataCameraGetPushTauParam0.getIsothermLower();
        int v2 = dataCameraGetPushTauParam0.getIsothermMiddle();
        int v3 = dataCameraGetPushTauParam0.getIsothermUpper();
        ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0 = ThermalIsothermUnit.find(dataCameraGetPushTauParam0.getIsothermUnit());
        ThermalScene settingsDefinitions$ThermalScene0 = ThermalScene.innerFind(dataCameraGetPushTauParam0.getAGC().value());
        ThermalPalette settingsDefinitions$ThermalPalette0 = ThermalPalette.innerFind(dataCameraGetPushTauParam0.getDigitalFilter());
        ThermalGainMode settingsDefinitions$ThermalGainMode0 = ThermalGainMode.values()[dataCameraGetPushTauParam0.getGainMode().value()];
        ThermalROI settingsDefinitions$ThermalROI0 = ThermalROI.innerFind(dataCameraGetPushTauParam0.getROIType().value());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("ThermalIsothermEnabled"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalIsothermUnit0, this.AY("ThermalIsothermUnit"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v1), this.AY("ThermalIsothermLowerValue"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v2), this.AY("ThermalIsothermMiddleValue"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v3), this.AY("ThermalIsothermUpperValue"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalScene0, this.AY("ThermalScene"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalPalette0, this.AY("ThermalPalette"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalGainMode0, this.AY("ThermalGainMode"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalROI0, this.AY("ThermalROI"));
        boolean z1 = dataCameraGetPushTauParam0.supportSpotThermometric();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), this.AY("supportSpotThermometric"));
        Builder settingsDefinitions$ThermalProfile$Builder0 = new Builder();
        int v4 = dataCameraGetPushTauParam0.getLenFocusLength().value();
        int v5 = dataCameraGetPushTauParam0.getVideoResolution().value();
        int v6 = dataCameraGetPushTauParam0.getLenFps().value();
        settingsDefinitions$ThermalProfile$Builder0.version((z1 ? ThermalVersion.XT_ADVANCED_RADIOMETRY_ENABLED : ThermalVersion.XT_STANDARD));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalProfile$Builder0, v4, v5, v6), this.AY("ThermalProfile"));
    }

    private ThermalProfile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder settingsDefinitions$ThermalProfile$Builder0, int v, int v1, int v2) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    private VideoStandard dk(int v, int v1) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
        if(dataCameraGetPushTauParam0 != null && (dataCameraGetPushTauParam0.isGetted()) && (this.Gn(dataCameraGetPushTauParam0.getSenderId()))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushTauParam0);
        }
    }
}

