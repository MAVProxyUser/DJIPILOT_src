package dji.internal.camera;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.CameraSSDVideoLicense;
import dji.common.camera.ExposureSettings;
import dji.common.camera.FocusAssistantSettings;
import dji.common.camera.OriginalPhotoSettings;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CustomSettingsProfile;
import dji.common.camera.SettingsDefinitions.EIColor;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ExposureSensitivityMode;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.camera.SettingsDefinitions.NDFilterMode;
import dji.common.camera.SettingsDefinitions.Orientation;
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
import dji.common.camera.StabilizationState;
import dji.common.camera.StorageState.Builder;
import dji.common.camera.StorageState.Callback;
import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.camera.ThermalExternalSceneSettings;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.camera.WatermarkSettings;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.logics.CommonUtil;
import dji.internal.util.CompletionTester.KeyHolder;
import dji.internal.util.CompletionTester;
import dji.log.DJILog;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.model.P3.DataCameraGetPushChartInfo;
import dji.midware.data.model.P3.DataCameraGetPushRawParams;
import dji.midware.data.model.P3.DataCameraGetPushRecordingName;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushStorageInfo;
import dji.midware.data.model.P3.DataCameraGetPushTapZoomStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraGetStateInfo.SDCardState;
import dji.midware.data.model.P3.DataCameraTauParamThermometricEnable.ThermometricType;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeGetPushStabilizationState;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.camera.Camera.HistogramCallback;
import dji.sdk.camera.Camera.TapZoomStateCallback;
import dji.sdk.camera.Camera.TemperatureDataCallback;
import dji.sdk.camera.Camera.TimeLapsePreviewCallback;
import dji.sdk.camera.Camera;
import dji.sdk.camera.Capabilities;
import dji.sdk.camera.PlaybackManager;
import dji.sdk.media.DownloadListener;
import dji.sdk.media.MediaFile.CustomizeDCFCameraType;
import dji.sdk.media.MediaFile.MediaType;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class BaseCamera extends Camera {
    protected static final String COMPONENT;
    private static final String TAG;
    protected DJISDKCache cache;
    protected Builder jpY;
    protected Builder jpZ;
    private CompletionTester jqA;
    private DJISDKCacheKey jqB;
    private DJISDKCacheKey jqC;
    private DJISDKCacheKey jqD;
    private DJISDKCacheKey jqE;
    private DJISDKCacheKey jqF;
    protected dji.common.camera.SystemState.Builder jqa;
    protected Callback jqb;
    protected Callback jqc;
    protected dji.common.camera.SystemState.Callback jqd;
    private dji.sdk.media.MediaFile.Callback jqe;
    private dji.common.camera.ExposureSettings.Callback jqf;
    private TimeLapsePreviewCallback jqg;
    private HistogramCallback jqh;
    private TapZoomStateCallback jqi;
    private dji.common.camera.FocusState.Builder jqj;
    private dji.common.camera.FocusState.Callback jqk;
    private dji.common.camera.SSDState.Builder jql;
    private dji.common.camera.SSDState.Callback jqm;
    private float jqn;
    protected TemperatureDataCallback jqo;
    protected dji.common.camera.ThermalAreaTemperatureAggregations.Callback jqp;
    protected dji.common.camera.ThermalExternalSceneSettings.Callback jqq;
    protected CameraType jqr;
    protected boolean jqs;
    private int jqt;
    private static final String jqu;
    private static final String jqv;
    private StabilizationState jqw;
    private KeyHolder jqx;
    private KeyHolder jqy;
    private CompletionTester jqz;

    static {
    }

    public BaseCamera() {
        this.cache = null;
        this.jpY = new Builder();
        this.jpZ = new Builder();
        this.jqa = new dji.common.camera.SystemState.Builder();
        this.jqb = null;
        this.jqc = null;
        this.jqd = null;
        this.jqe = null;
        this.jqf = null;
        this.jqg = null;
        this.jqh = null;
        this.jqi = null;
        this.jqj = new dji.common.camera.FocusState.Builder();
        this.jqk = null;
        this.jql = new dji.common.camera.SSDState.Builder();
        this.jqm = null;
        this.jqo = null;
        this.jqp = null;
        this.jqq = null;
        this.jqr = CameraType.OTHER;
        this.jqs = false;
        this.jqt = 0;
        this.jqx = new KeyHolder("EnableStabilization", 0);
        this.jqy = new KeyHolder("DisableStabilization", 0);
        this.jqz = new CompletionTester(null, 3000, this.jqx) {
            final BaseCamera jqG;

            @Override  // dji.internal.util.CompletionTester
            public boolean Verify() {
            }
        };
        this.jqA = new CompletionTester(null, 3000, this.jqy) {
            final BaseCamera jqG;

            @Override  // dji.internal.util.CompletionTester
            public boolean Verify() {
            }
        };
        this.cache = DJISDKCache.getInstance();
        DJIEventBusUtil.register(this);
        this.capabilities = new Capabilities(this.index);
        this.jpY = new Builder();
        this.jpZ = new Builder();
        this.jqa = new dji.common.camera.SystemState.Builder();
        this.jqj = new dji.common.camera.FocusState.Builder();
        this.jql = new dji.common.camera.SSDState.Builder();
    }

    private int Gm(int v) {
    }

    protected boolean Gn(int v) {
    }

    static TapZoomStateCallback Wwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
        return baseCamera0.jqi;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static dji.common.camera.SSDState.Builder Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static dji.common.camera.SSDState.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static dji.common.camera.FocusState.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static dji.common.camera.FocusState.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static TimeLapsePreviewCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static dji.common.camera.ExposureSettings.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    static HistogramCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
        return baseCamera0.jqh;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {

        class dji.internal.camera.BaseCamera.5 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.5(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }


        class dji.internal.camera.BaseCamera.6 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.6() {
                BaseCamera.this = baseCamera0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, boolean[] arr_z) {

        class dji.internal.camera.BaseCamera.74 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.74(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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

    static StabilizationState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseCamera baseCamera0) {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, DJICameraError dJICameraError0, boolean[] arr_z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder storageState$Builder0, SDCardState dataCameraGetStateInfo$SDCardState0) {
        boolean z = true;
        boolean z1 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Initialzing;
        boolean z2 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Invalid || dataCameraGetStateInfo$SDCardState0 == SDCardState.Illegal || dataCameraGetStateInfo$SDCardState0 == SDCardState.Unknow;
        boolean z3 = dataCameraGetStateInfo$SDCardState0 == SDCardState.WriteProtection;
        boolean z4 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Illegal;
        boolean z5 = dataCameraGetStateInfo$SDCardState0 != SDCardState.Unformat;
        boolean z6 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Formating;
        boolean z7 = dataCameraGetStateInfo$SDCardState0 == SDCardState.Full;
        if(dataCameraGetStateInfo$SDCardState0 == SDCardState.Invalid) {
            z = false;
        }
        storageState$Builder0.isInitializing(z1).hasError(z2).isReadOnly(z3).isInvalidFormat(z4).isFormatted(z5).isFormatting(z6).isFull(z7).isVerified(z);
        CallbackThreadMgr.post(new Runnable(storageState$Builder0) {
            final BaseCamera jqG;
            final Builder jqP;

            @Override
            public void run() {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, boolean[] arr_z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0, Builder storageState$Builder0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0, dji.common.camera.SystemState.Builder systemState$Builder0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {

        class dji.internal.camera.BaseCamera.7 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.7(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, CompletionCallback commonCallbacks$CompletionCallback0, boolean[] arr_z) {

        class dji.internal.camera.BaseCamera.73 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.73(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void activateSSDVideoLicense(CameraSSDVideoLicense cameraSSDVideoLicense0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    protected boolean cXM() {
    }

    private boolean cXN() {
    }

    private boolean cXO() {
    }

    private boolean cXP() {
    }

    private boolean cXQ() {
        return this.jqr == CameraType.DJICameraTypeFC550;
    }

    private boolean cXR() {
    }

    private DJIError cXS() {
    }

    @Override  // dji.sdk.camera.Camera
    public void destroy() {
    }

    @Override  // dji.sdk.camera.Camera
    public void enterPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "enterPlayback", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void exitPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void exitSensorCleaningMode(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.77 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.77(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void formatSDCard(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.60 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.60(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void formatSSD(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("FormatSSD").dXB();
        this.cache.performAction(dJISDKCacheKey0, new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void formatStorage(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getAELock(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getAntiFlickerFrequency(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getAperture(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getAudioGain(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.37 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.37(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getAudioRecordingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("AudioRecordingEnabled").dXB();
        this.cache.getValue(dJISDKCacheKey0, new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void getAutoAEUnlockEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getAutoLockGimbalEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getBeaconAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Contrast", commonCallbacks$CompletionCallbackWith0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void getDefogEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getDewarpingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public String getDisplayName() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getEI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getEIColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getEIRange(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    protected int getExpectedSenderIdByIndex() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getExposureCompensation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getExposureMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getExposureSensitivityMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getFileIndexMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.40 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.40(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getFlatMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getFocusAssistantSettings(CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getFocusMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.46 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.46(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getFocusRingValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.52 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.52(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getFocusRingValueUpperBound(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.50 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.50(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Integer)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getFocusTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.48 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.48(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getHDLiveViewEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getHighQualityPreviewEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getHistogramEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("HistogramEnabled", commonCallbacks$CompletionCallbackWith0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void getHybridZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.55 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.55(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getHybridZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.53 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.53(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getIRFilterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getISO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getLEDAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getLensInformation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.44 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.44(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getMechanicalShutterEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMediaFileCustomInformation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public MediaManager getMediaManager() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMeteringMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("MeteringMode").dXB();
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(dJISDKCacheKey0);
        if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, ((MeteringMode)dJISDKCacheParamValue0.getData()));
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.PARAMETERS_GET_FAILED);
    }

    @Override  // dji.sdk.camera.Camera
    public void getMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getNDFilterMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getOpticalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getOpticalZoomFocalLength(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.58 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.58(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getOpticalZoomSpec(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.56 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.56(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getOrientation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPanoOriginalPhotoSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoAEBCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoAspectRatio(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoBurstCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoPanoramaMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoQuickViewDuration(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoRAWBurstCount(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoTimeIntervalSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("PhotoTimeIntervalSettings").dXB();
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(dJISDKCacheKey0);
        if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, ((PhotoTimeIntervalSettings)dJISDKCacheParamValue0.getData()));
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.PARAMETERS_GET_FAILED);
    }

    @Override  // dji.sdk.camera.Camera
    public void getPhotoTimeLapseSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.42 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.42(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public PlaybackManager getPlaybackManager() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getRecommendedEI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("RecommendedEI", commonCallbacks$CompletionCallbackWith0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDClipFileName(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDLegacyColor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDVideoLicense(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDVideoLicenses(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDVideoRecordingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSSDVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSaturation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.75 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.75(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getSharpness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Sharpness", commonCallbacks$CompletionCallbackWith0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void getShootPhotoMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getShutterSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getSpotMeteringTarget(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.33 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.33(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Point)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getStorageLocation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getTapZoomEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getTapZoomMultiplier(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalACE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalACE", commonCallbacks$CompletionCallbackWith0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalBrightness(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalContrast(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalCustomExternalSceneSettingsProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalDDE(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalDigitalZoomFactor(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalFFCMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalGainMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalIsothermEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalIsothermLowerValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalIsothermMiddleValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalIsothermMiddleValue", commonCallbacks$CompletionCallbackWith0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalIsothermUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalIsothermUnit", commonCallbacks$CompletionCallbackWith0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalIsothermUpperValue(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalMeasurementMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalMeteringArea(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalPalette(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalProfile(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ThermalProfile", commonCallbacks$CompletionCallbackWith0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalROI(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalSSO(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalScene(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalSpotMeteringTargetPoint(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getTurnOffFanWhenPossible(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.BaseCamera.39 implements DJIGetCallback {
            final BaseCamera jqG;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.BaseCamera.39(BaseCamera baseCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((Boolean)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoCaptionEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoFileCompressionStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoFileFormat(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoResolutionAndFrameRate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoStandard(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVisionStabilizationEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getWatermarkSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getWhiteBalance(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("WhiteBalance").dXB();
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(dJISDKCacheKey0);
        if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, ((WhiteBalance)dJISDKCacheParamValue0.getData()));
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJICameraError.PARAMETERS_GET_FAILED);
    }

    @Override  // dji.sdk.base.BaseComponent
    public void init(int v) {

        class dji.internal.camera.BaseCamera.3 extends CompletionTester {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.3(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0, int v, KeyHolder completionTester$KeyHolder0) {
            }

            @Override  // dji.internal.util.CompletionTester
            public boolean Verify() {
                return BaseCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jqG).isActive();
            }
        }


        class dji.internal.camera.BaseCamera.4 extends CompletionTester {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.4(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0, int v, KeyHolder completionTester$KeyHolder0) {
            }

            @Override  // dji.internal.util.CompletionTester
            public boolean Verify() {
                return BaseCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jqG).isActive() ^ 1;
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void initSensorCleaningMode(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.76 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.76(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseCamera.this = baseCamera0;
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

    @Override  // dji.sdk.camera.Camera
    public boolean isAFCSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isAdjustableApertureSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isAudioRecordingSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isCaptureInVideoSupported() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isDigitalZoomSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isEIModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isFlatCameraModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isHybridZoomSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isInterchangeableLensSupported() {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("IsInterchangeableLensSupported").dXB();
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(dJISDKCacheKey0);
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? false : ((Boolean)dJISDKCacheParamValue0.getData()).booleanValue();
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isInternalStorageSupported() {
        return CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "isInternalStorageSupported"));
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMechanicalShutterSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMediaDownloadModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMeteringSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isNDFilterModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isOpticalZoomSupported() {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("IsOpticalZoomSupported").dXB();
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(dJISDKCacheKey0);
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? false : ((Boolean)dJISDKCacheParamValue0.getData()).booleanValue();
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isPhotoQuickViewSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isPlaybackSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isSSDSupported() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = this.cache.getAvailableValue(this.jqF);
        return dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? false : ((Boolean)dJISDKCacheParamValue0.getData()).booleanValue();
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isTapZoomSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isThermalCamera() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isTimeLapseSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public void loadSettingsFromProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.67 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.67(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushChartInfo dataCameraGetPushChartInfo0) {
        if(this.jqh != null) {
            CallbackThreadMgr.post(new Runnable(dataCameraGetPushChartInfo0.getParams()) {
                final BaseCamera jqG;
                final short[] jqH;

                @Override
                public void run() {
                }
            });
        }
    }

    public void onEvent3BackgroundThread(DataCameraGetPushRawParams dataCameraGetPushRawParams0) {

        class dji.internal.camera.BaseCamera.18 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.18(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushRecordingName dataCameraGetPushRecordingName0) {
        if(!this.Gn(dataCameraGetPushRecordingName0.getSenderId())) {
            return;
        }
        DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName media type: " + dataCameraGetPushRecordingName0.getFileType(), new Object[0]);
        DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName index: " + dataCameraGetPushRecordingName0.getIndex(), new Object[0]);
        DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName length: " + dataCameraGetPushRecordingName0.getSize(), new Object[0]);
        DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName time: " + dataCameraGetPushRecordingName0.getTime(), new Object[0]);
        DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName getTimeParamsType: " + DataCameraGetPushShotParams.getInstance().getTimeParamsType(), new Object[0]);
        if(!CommonUtil.isGD610Camera(DataCameraGetPushStateInfo.getInstance().getCameraType(this.getExpectedSenderIdByIndex()))) {
            StorageLocation settingsDefinitions$StorageLocation0 = (StorageLocation)CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "CameraStorageLocation");
            if(this.jqe != null && (DataCameraGetPushStateInfo.getInstance().getVerstion() < 4 || DataCameraGetPushShotParams.getInstance().getTimeParamsType() != 2 && (DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing()) || !DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing())) {
                CallbackThreadMgr.post(new Runnable(new dji.sdk.media.MediaFile.Builder().ay(dataCameraGetPushRecordingName0.getSize()).SL(dataCameraGetPushRecordingName0.getIndex()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType.find(dataCameraGetPushRecordingName0.getFileType())).aA(dataCameraGetPushRecordingName0.getTime()).az(DJIAlbumFileInfo.getParsedTime(dataCameraGetPushRecordingName0.getTime())).SJ(this.index).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$StorageLocation0).dOK()) {
                    final BaseCamera jqG;
                    final MediaFile jqJ;

                    {
                        BaseCamera.this = baseCamera0;
                        this.jqJ = mediaFile0;
                        super();
                    }

                    @Override
                    public void run() {
                        if(BaseCamera.this.jqe != null) {
                            BaseCamera.this.jqe.onNewFile(this.jqJ);
                        }
                    }
                });
            }
            if(this.jqg != null && (DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing()) && dataCameraGetPushRecordingName0.getFileType() == 0 && (this.isTimeLapseSupported()) && DataCameraGetPushStateInfo.getInstance().getVerstion() >= 4) {
                MediaFile mediaFile0 = new dji.sdk.media.MediaFile.Builder().SL(dataCameraGetPushRecordingName0.getIndex()).aA(dataCameraGetPushRecordingName0.getTime()).az(DJIAlbumFileInfo.getParsedTime(dataCameraGetPushRecordingName0.getTime())).SM(0).ay(dataCameraGetPushRecordingName0.getSize()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType.find(dataCameraGetPushRecordingName0.getFileType())).SJ(this.index).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$StorageLocation0).dOK();
                if(dataCameraGetPushRecordingName0.getIndex() != this.jqt) {
                    this.jqt = dataCameraGetPushRecordingName0.getIndex();
                    synchronized(this) {
                        this.mediaManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile0, new DownloadListener() {
                            final BaseCamera jqG;

                            public void Illlllllllllllllllllllll(Bitmap bitmap0) {

                                class dji.internal.camera.BaseCamera.15.1 implements Runnable {
                                    final Bitmap jqK;
                                    final dji.internal.camera.BaseCamera.15 jqL;

                                    dji.internal.camera.BaseCamera.15.1(dji.internal.camera.BaseCamera.15 baseCamera$150, Bitmap bitmap0) {
                                    }

                                    @Override
                                    public void run() {
                                    }
                                }

                            }

                            @Override  // dji.sdk.media.DownloadListener
                            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
                            }

                            @Override  // dji.sdk.media.DownloadListener
                            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
                            }

                            @Override  // dji.sdk.media.DownloadListener
                            public void onFailure(DJIError dJIError0) {
                            }

                            @Override  // dji.sdk.media.DownloadListener
                            public void onStart() {
                            }

                            @Override  // dji.sdk.media.DownloadListener
                            public void onSuccess(Object object0) {
                            }
                        });
                        return;
                    }
                }
            }
        }
        else if(this.jqe != null) {
            DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName fileSource = " + dataCameraGetPushRecordingName0.getFileSource(), new Object[0]);
            DJILog.d(BaseCamera.TAG, "DataCameraGetPushRecordingName sourceCamera = " + dataCameraGetPushRecordingName0.getSourceCamera(), new Object[0]);
            CustomizeDCFCameraType mediaFile$CustomizeDCFCameraType0 = CustomizeDCFCameraType.getDCFCameraType(dataCameraGetPushRecordingName0.getFileSource(), dataCameraGetPushRecordingName0.getSourceCamera());
            CallbackThreadMgr.post(new Runnable(new dji.sdk.media.MediaFile.Builder().ay(dataCameraGetPushRecordingName0.getSize()).SL(dataCameraGetPushRecordingName0.getIndex()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaType.find(dataCameraGetPushRecordingName0.getFileType())).aA(dataCameraGetPushRecordingName0.getTime()).az(DJIAlbumFileInfo.getParsedTime(dataCameraGetPushRecordingName0.getTime())).SJ(this.index).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$CustomizeDCFCameraType0).dOK()) {
                final BaseCamera jqG;
                final MediaFile jqJ;

                @Override
                public void run() {
                    if(this.jqG.jqe != null) {
                        this.jqG.jqe.onNewFile(this.jqJ);
                    }
                }
            });
            return;
        }
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {

        class dji.internal.camera.BaseCamera.16 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.16(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {

        class dji.internal.camera.BaseCamera.11 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.11() {
                BaseCamera.this = baseCamera0;
                super();
            }

            @Override
            public void run() {
            }
        }


        class dji.internal.camera.BaseCamera.12 implements Runnable {
            final BaseCamera jqG;
            final ExposureSettings jqI;

            dji.internal.camera.BaseCamera.12(BaseCamera baseCamera0, ExposureSettings exposureSettings0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushTapZoomStateInfo dataCameraGetPushTapZoomStateInfo0) {

        class dji.internal.camera.BaseCamera.72 implements Runnable {
            final BaseCamera jqG;
            final TapZoomState jqO;

            dji.internal.camera.BaseCamera.72(BaseCamera baseCamera0, TapZoomState settingsDefinitions$TapZoomState0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
        if((this.isThermalCamera()) && (this.Gn(dataCameraGetPushTauParam0.getSenderId()))) {
            if(this.jqo != null && dataCameraGetPushTauParam0.getThermometricType(this.getExpectedSenderIdByIndex()) == ThermometricType.SPOT) {
                this.jqn = dataCameraGetPushTauParam0.getThermometricTemp();
                CallbackThreadMgr.post(new Runnable() {
                    final BaseCamera jqG;

                    @Override
                    public void run() {
                        if(this.jqG.jqo != null) {
                            float f = BaseCamera.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jqG);
                            this.jqG.jqo.onUpdate(f);
                        }
                    }
                });
            }
            if(this.cXO()) {
                if(this.jqp != null && dataCameraGetPushTauParam0.getThermometricType(this.getExpectedSenderIdByIndex()) == ThermometricType.AREA) {
                    float f = dataCameraGetPushTauParam0.getAreaThermometricAverage();
                    float f1 = dataCameraGetPushTauParam0.getAreaThermometricMin();
                    int v = dataCameraGetPushTauParam0.getAreaThermometricMinX();
                    int v1 = dataCameraGetPushTauParam0.getAreaThermometricMinY();
                    float f2 = dataCameraGetPushTauParam0.getAreaThermometricMax();
                    int v2 = dataCameraGetPushTauParam0.getAreaThermometricMaxX();
                    int v3 = dataCameraGetPushTauParam0.getAreaThermometricMaxY();
                    CallbackThreadMgr.post(new Runnable(new ThermalAreaTemperatureAggregations(f, f1, new Point(v, v1), f2, new Point(v2, v3))) {
                        final BaseCamera jqG;
                        final ThermalAreaTemperatureAggregations jqM;

                        @Override
                        public void run() {
                        }
                    });
                }
                if(this.jqq != null) {
                    CallbackThreadMgr.post(new Runnable(new ThermalExternalSceneSettings(((float)dataCameraGetPushTauParam0.getAtmosphereTemperature()) / 100.0f, ((float)dataCameraGetPushTauParam0.getAtmosphereTransmission()) / 100.0f, ((float)dataCameraGetPushTauParam0.getBackgroundTemperature()) / 100.0f, ((float)dataCameraGetPushTauParam0.getTargetEmissivity()) / 100.0f, ((float)dataCameraGetPushTauParam0.getWindowReflection()) / 100.0f, ((float)dataCameraGetPushTauParam0.getWindowReflectedTemperature()) / 100.0f, ((float)dataCameraGetPushTauParam0.getWindowTemperature()) / 100.0f, ((float)dataCameraGetPushTauParam0.getWindowTransmission()) / 100.0f)) {
                        final BaseCamera jqG;
                        final ThermalExternalSceneSettings jqN;

                        @Override
                        public void run() {
                        }
                    });
                }
            }
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {

        class dji.internal.camera.BaseCamera.8 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.8() {
                BaseCamera.this = baseCamera0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataEyeGetPushStabilizationState dataEyeGetPushStabilizationState0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void restoreFactorySettings(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.65 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.65(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void saveSettingsToProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.66 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.66(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setAELock(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setAntiFlickerFrequency(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.29 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.29(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setAperture(Aperture settingsDefinitions$Aperture0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.43 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.43(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setAudioGain(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.36 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.36(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setAudioRecordingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.34 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.34(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setAutoAEUnlockEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setAutoLockGimbalEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "AutoLockGimbalEnabled", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setBeaconAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setColor(CameraColor settingsDefinitions$CameraColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.31 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.31(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setDefogEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setDewarpingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setDigitalZoomFactor(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setEI(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setEIColor(EIColor settingsDefinitions$EIColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setExposureCompensation(ExposureCompensation settingsDefinitions$ExposureCompensation0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("ExposureCompensation").dXB();
        this.cache.setValue(dJISDKCacheKey0, settingsDefinitions$ExposureCompensation0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void setExposureMode(ExposureMode settingsDefinitions$ExposureMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.23 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.23(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setExposureSensitivityMode(ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ExposureSensitivityMode0, "ExposureSensitivityMode", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setExposureSettingsCallback(dji.common.camera.ExposureSettings.Callback exposureSettings$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setFileIndexMode(FileIndexMode settingsDefinitions$FileIndexMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setFlatMode(FlatCameraMode settingsDefinitions$FlatCameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setFocusAssistantSettings(FocusAssistantSettings focusAssistantSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("FocusAssistantSettings").dXB();
        this.cache.setValue(dJISDKCacheKey0, focusAssistantSettings0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void setFocusMode(FocusMode settingsDefinitions$FocusMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.45 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.45(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setFocusRingValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.51 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.51(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setFocusStateCallback(dji.common.camera.FocusState.Callback focusState$Callback0) {

        class dji.internal.camera.BaseCamera.17 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.17(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setFocusTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.47 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.47(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setHDLiveViewEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setHighQualityPreviewEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "HighQualityPreviewEnabled", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setHistogramCallback(HistogramCallback camera$HistogramCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setHistogramEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setHybridZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.54 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.54(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setIRFilterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setISO(ISO settingsDefinitions$ISO0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.24 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.24(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setLEDAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMechanicalShutterEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMediaFileCallback(dji.sdk.media.MediaFile.Callback mediaFile$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMediaFileCustomInformation(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMeteringMode(MeteringMode settingsDefinitions$MeteringMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.27 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.27(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setMode(CameraMode settingsDefinitions$CameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setNDFilterMode(NDFilterMode settingsDefinitions$NDFilterMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setOpticalZoomFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.57 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.57(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setOrientation(Orientation settingsDefinitions$Orientation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPanoOriginalPhotoSettings(OriginalPhotoSettings originalPhotoSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(originalPhotoSettings0, "PanoOriginalPhotoSettings", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoAEBCount(PhotoAEBCount settingsDefinitions$PhotoAEBCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoAspectRatio(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoAspectRatio0, "PhotoAspectRatio", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoBurstCount(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoFileFormat(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, "PhotoFileFormat", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoPanoramaMode(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoQuickViewDuration(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoRAWBurstCount(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoTimeIntervalSettings(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPhotoTimeLapseSettings(PhotoTimeLapseSettings photoTimeLapseSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("PhotoTimeLapseSettings").dXB();
        this.cache.setValue(dJISDKCacheKey0, photoTimeLapseSettings0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void setSDCardStateCallBack(Callback storageState$Callback0) {
        this.jqc = storageState$Callback0;
        if(storageState$Callback0 != null) {
            if(!this.isInternalStorageSupported()) {
                DataCameraGetPushStateInfo.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
                this.onEvent3BackgroundThread(DataCameraGetPushStateInfo.getInstance());
                return;
            }
            DataCameraGetPushStorageInfo.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushStorageInfo.getInstance());
        }
    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDClipFileName(SSDClipFileName settingsDefinitions$SSDClipFileName0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDColor(SSDColor settingsDefinitions$SSDColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDLegacyColor(SSDLegacyColor settingsDefinitions$SSDLegacyColor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDStateCallback(dji.common.camera.SSDState.Callback sSDState$Callback0) {

        class dji.internal.camera.BaseCamera.19 implements Runnable {
            final BaseCamera jqG;

            dji.internal.camera.BaseCamera.19(BaseCamera baseCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDVideoRecordingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSSDVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.59 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.59(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setSaturation(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.32 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.32(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setSharpness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.30 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.30(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setShootPhotoMode(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setShutterSpeed(ShutterSpeed settingsDefinitions$ShutterSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("ShutterSpeed").dXB();
        this.cache.setValue(dJISDKCacheKey0, settingsDefinitions$ShutterSpeed0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            {
                BaseCamera.this = baseCamera0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void setSpotMeteringTarget(Point point0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setStorageLocation(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setStorageStateCallBack(Callback storageState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSystemStateCallback(dji.common.camera.SystemState.Callback systemState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setTapZoomEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setTapZoomMultiplier(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setTapZoomStateCallback(TapZoomStateCallback camera$TapZoomStateCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalACE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalAreaTemperatureAggregationsCallback(dji.common.camera.ThermalAreaTemperatureAggregations.Callback thermalAreaTemperatureAggregations$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalAtmosphericTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalAtmosphericTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.cXO()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalAtmosphericTransmissionCoefficient", commonCallbacks$CompletionCallback0, new boolean[]{true});
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalBackgroundTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalBrightness(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalContrast(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalCustomExternalSceneSettingsProfile(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.cXO()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, "ThermalCustomExternalSceneSettingsProfile", commonCallbacks$CompletionCallback0, new boolean[]{true});
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalDDE(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalDigitalZoomFactor(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalExternalSceneSettingsCallback(dji.common.camera.ThermalExternalSceneSettings.Callback thermalExternalSceneSettings$Callback0) {
        this.jqq = thermalExternalSceneSettings$Callback0;
        if(thermalExternalSceneSettings$Callback0 != null) {
            DataCameraGetPushTauParam.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushTauParam.getInstance());
        }
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalFFCMode(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalGainMode(ThermalGainMode settingsDefinitions$ThermalGainMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalIsothermEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalIsothermLowerValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalIsothermMiddleValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v), "ThermalIsothermMiddleValue", commonCallbacks$CompletionCallback0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalIsothermUnit(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalIsothermUpperValue(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalMeasurementMode(ThermalMeasurementMode thermalMeasurementMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(ThermalMeasurementMode.AREA_METERING.equals(thermalMeasurementMode0)) {
            if(this.cXO()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(thermalMeasurementMode0, "ThermalMeasurementMode", commonCallbacks$CompletionCallback0, new boolean[]{true});
                return;
            }
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        if(!ThermalMeasurementMode.SPOT_METERING.equals(thermalMeasurementMode0) && !ThermalMeasurementMode.DISABLED.equals(thermalMeasurementMode0)) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(thermalMeasurementMode0, "ThermalMeasurementMode", commonCallbacks$CompletionCallback0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalMeteringArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalPalette(ThermalPalette settingsDefinitions$ThermalPalette0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalPalette0, "ThermalPalette", commonCallbacks$CompletionCallback0, new boolean[]{true});
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalROI(ThermalROI settingsDefinitions$ThermalROI0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalSSO(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalScene(ThermalScene settingsDefinitions$ThermalScene0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalSceneEmissivity(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.cXO()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalSceneEmissivity", commonCallbacks$CompletionCallback0, new boolean[]{true});
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalSpotMeteringTargetPoint(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalTemperatureCallback(TemperatureDataCallback camera$TemperatureDataCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalWindowReflectedTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalWindowReflection(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.cXO()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(f), "ThermalWindowReflection", commonCallbacks$CompletionCallback0, new boolean[]{true});
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalWindowTemperature(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalWindowTransmissionCoefficient(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setTimeLapsePreviewCallback(TimeLapsePreviewCallback camera$TimeLapsePreviewCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setTurnOffFanWhenPossible(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.38 implements DJISetCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.38(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoCaptionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoFileCompressionStandard(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoFileFormat(VideoFileFormat settingsDefinitions$VideoFileFormat0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoFileFormat0, "VideoFileFormat", commonCallbacks$CompletionCallback0, new boolean[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoResolutionAndFrameRate(ResolutionAndFrameRate resolutionAndFrameRate0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoStandard(VideoStandard settingsDefinitions$VideoStandard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setVisionStabilizationEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setWatermarkSettings(WatermarkSettings watermarkSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setWhiteBalance(WhiteBalance whiteBalance0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("WhiteBalance").dXB();
        this.cache.setValue(dJISDKCacheKey0, whiteBalance0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void startContinuousOpticalZoom(ZoomDirection settingsDefinitions$ZoomDirection0, ZoomSpeed settingsDefinitions$ZoomSpeed0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.68 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.68(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void startRecordVideo(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.63 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.63(CompletionCallback commonCallbacks$CompletionCallback0) {
                BaseCamera.this = baseCamera0;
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

    @Override  // dji.sdk.camera.Camera
    public void startSensorCleaning(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.78 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.78(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void startShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCacheKey dJISDKCacheKey0 = new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("StartShootPhoto").dXB();
        this.cache.performAction(dJISDKCacheKey0, new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[0]);
    }

    @Override  // dji.sdk.camera.Camera
    public void stopContinuousOpticalZoom(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.69 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.69(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void stopRecordVideo(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.64 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.64(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void stopShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.BaseCamera.62 implements DJIActionCallback {
            final BaseCamera jqG;
            final CompletionCallback val$callback;

            dji.internal.camera.BaseCamera.62(BaseCamera baseCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void tapZoomAtTarget(PointF pointF0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void triggerThermalFFC(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.cXN()) {
            DJISDKCacheKey dJISDKCacheKey0 = this.isXT2Camera ? new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(2).Bv("TriggerThermalFFC").dXB() : new dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder().Bt("Camera").TQ(this.index).Bv("TriggerThermalFFC").dXB();
            this.cache.performAction(dJISDKCacheKey0, new DJIActionCallback(commonCallbacks$CompletionCallback0) {
                final BaseCamera jqG;
                final CompletionCallback val$callback;

                @Override  // dji.sdksharedlib.listener.DJIActionCallback
                public void onFails(DJIError dJIError0) {
                }

                @Override  // dji.sdksharedlib.listener.DJIActionCallback
                public void onSuccess(Object object0) {
                }
            }, new Object[0]);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    private MediaManager vh(int v) {
    }
}

