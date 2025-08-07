package dji.internal.camera;

import android.graphics.RectF;
import android.util.SparseArray;
import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.CustomExpandNameSettings;
import dji.common.camera.LaserServiceMode;
import dji.common.camera.LogExportState;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.CustomSettingsProfile;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.camera.StorageState;
import dji.common.camera.SuperResolutionState;
import dji.common.camera.SystemState.Callback;
import dji.common.camera.SystemState;
import dji.common.camera.WatermarkSettings;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.camera.Lens.BaseLens;
import dji.midware.data.model.P3.DataCameraGetPushRecordingName;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.camera.Camera;
import dji.sdk.camera.Lens;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class MultiLensCamera extends Camera {
    private static final String TAG;
    private CameraType jgb;
    private boolean jqs;
    private SparseArray jrB;
    private Callback jrC;
    private dji.common.camera.StorageState.Callback jrD;
    private dji.sdk.media.MediaFile.Callback jrE;
    private dji.common.camera.SuperResolutionState.Callback jrF;
    private dji.common.camera.LogExportState.Callback jrG;
    protected dji.common.camera.CameraVideoStreamSource.Callback jrH;
    private SystemState jrI;
    private StorageState jrJ;
    private StorageState jrK;
    private SuperResolutionState jrL;
    private LogExportState jrM;
    private CameraVideoStreamSource jrN;
    private DJIParamAccessListener listener;

    static {
    }

    public MultiLensCamera() {
        this.jqs = false;
        DJIEventBusUtil.register(this);
        this.jrB = new SparseArray();
    }

    protected boolean Gn(int v) {
    }

    static dji.sdk.media.MediaFile.Callback Wwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static void Wwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static CameraVideoStreamSource Wwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static void Wwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static LogExportState Wwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static dji.common.camera.LogExportState.Callback Wwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static SuperResolutionState Wwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static dji.common.camera.SuperResolutionState.Callback Wwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static StorageState Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static dji.common.camera.StorageState.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static SystemState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static StorageState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, StorageState storageState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, s, object0, new DJISetCallback(commonCallbacks$CompletionCallback0) {
            final MultiLensCamera jrO;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallback commonCallbacks$CompletionCallback0, Object[] arr_object) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, s, new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final MultiLensCamera jrO;
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, arr_object);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.MultiLensCamera.15 implements DJIGetCallback {
            final MultiLensCamera jrO;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.MultiLensCamera.15(MultiLensCamera multiLensCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    static CameraVideoStreamSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, CameraVideoStreamSource cameraVideoStreamSource0) {
    }

    static LogExportState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, LogExportState logExportState0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0) {
    }

    static CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, CameraType settingsDefinitions$CameraType0) {
    }

    static StorageState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, StorageState storageState0) {
    }

    static SuperResolutionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, SuperResolutionState superResolutionState0) {
    }

    static SystemState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLensCamera multiLensCamera0, SystemState systemState0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLens baseLens0, int v) {
        synchronized(this) {
            if(baseLens0 != null) {
                baseLens0.setCameraIndex(this.index);
                baseLens0.setIndex(v);
                this.jrB.put(v, baseLens0);
            }
        }
    }

    protected void cXT() {
    }

    private void cXU() {

        class dji.internal.camera.MultiLensCamera.1 implements DJIParamAccessListener {
            final MultiLensCamera jrO;

            dji.internal.camera.MultiLensCamera.1(MultiLensCamera multiLensCamera0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                if(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) {
                    if("CameraType".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((CameraType)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO);
                            return;
                        }
                    }
                    else if("CameraSystemState".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((SystemState)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null && MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO);
                            return;
                        }
                    }
                    else if("SDCardStorageState".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((StorageState)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null && MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            this.jrO.cYp();
                            return;
                        }
                    }
                    else if("InternalStorageState".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((StorageState)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null && this.jrO.jrK != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwww(this.jrO);
                            return;
                        }
                    }
                    else if("SuperResolutionState".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((SuperResolutionState)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null && MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwww(this.jrO);
                            return;
                        }
                    }
                    else if("LogExportState".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((LogExportState)dJISDKCacheParamValue1.getData()));
                        if(MultiLensCamera.Wwwwwwwwwwwwwwwwwwwww(this.jrO) != null && MultiLensCamera.Wwwwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwwwww(this.jrO);
                            return;
                        }
                    }
                    else if("CameraVideoStreamSource".equals(dJISDKCacheKey0.dXy())) {
                        MultiLensCamera.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jrO, ((CameraVideoStreamSource)dJISDKCacheParamValue1.getData()));
                        if(this.jrO.jrH != null && MultiLensCamera.Wwwwwwwwwwwwwwwwww(this.jrO) != null) {
                            MultiLensCamera.Wwwwwwwwwwwwwwwww(this.jrO);
                        }
                    }
                }
            }
        }

    }

    private void cXV() {
    }

    private void cYn() {
    }

    private void cYo() {
        CallbackThreadMgr.post(new Runnable() {
            final MultiLensCamera jrO;

            @Override
            public void run() {
            }
        });
    }

    private void cYp() {
        CallbackThreadMgr.post(new Runnable() {
            final MultiLensCamera jrO;

            @Override
            public void run() {
            }
        });
    }

    private void cYq() {

        class dji.internal.camera.MultiLensCamera.6 implements Runnable {
            final MultiLensCamera jrO;

            dji.internal.camera.MultiLensCamera.6(MultiLensCamera multiLensCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cYr() {

        class dji.internal.camera.MultiLensCamera.7 implements Runnable {
            final MultiLensCamera jrO;

            dji.internal.camera.MultiLensCamera.7(MultiLensCamera multiLensCamera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cYs() {

        class dji.internal.camera.MultiLensCamera.8 implements Runnable {
            final MultiLensCamera jrO;

            dji.internal.camera.MultiLensCamera.8() {
                MultiLensCamera.this = multiLensCamera0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void cYt() {
        CallbackThreadMgr.post(new Runnable() {
            final MultiLensCamera jrO;

            @Override
            public void run() {
            }
        });
    }

    @Override  // dji.sdk.camera.Camera
    public void clearLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MultiLensCamera.11 implements DJIActionCallback {
            final MultiLensCamera jrO;
            final CompletionCallback val$callback;

            dji.internal.camera.MultiLensCamera.11(MultiLensCamera multiLensCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    public void destroy() {
    }

    @Override  // dji.sdk.camera.Camera
    public void enterPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void exitPlayback(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void formatSDCard(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void formatStorage(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getBeaconAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getCameraVideoStreamSource(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getCaptureCameraStreamSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getCustomExpandDirectoryNameSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getCustomExpandFileNameSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("CustomExpandFileNameSettings", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Camera
    public String getDisplayName() {
    }

    protected int getExpectedSenderIdByIndex() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getFileIndexMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("FileIndexMode", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.MultiLensCamera.3 implements DJIGetCallback {
            final MultiLensCamera jrO;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.MultiLensCamera.3(MultiLensCamera multiLensCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((String)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void getFlatMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getLEDAutoTurnOffEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getLaserEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getLaserServiceMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("LaserCtrlEnabled", commonCallbacks$CompletionCallbackWith0);
    }

    @Override  // dji.sdk.camera.Camera
    public Lens getLens(int v) {
        return this.jrB == null ? null : ((Lens)this.jrB.get(v));
    }

    @Override  // dji.sdk.camera.Camera
    public List getLenses() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMediaFileCustomInformation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public MediaManager getMediaManager() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getRecordCameraStreamSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.camera.MultiLensCamera.2 implements DJIGetCallback {
            final MultiLensCamera jrO;
            final CompletionCallbackWith val$callback;

            dji.internal.camera.MultiLensCamera.2(MultiLensCamera multiLensCamera0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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
    public void getStorageLocation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getVideoCaptionEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getWatermarkSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void init(int v) {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isCaptureInVideoSupported() {
        return CacheHelper.toBool(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "isCaptureInVideoSupported"));
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isFlatCameraModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMediaDownloadModeSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMultiLensCameraSupported() {
        return true;
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isMultiVideoStreamSourceSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public boolean isSupperResolutionSupported() {
    }

    @Override  // dji.sdk.camera.Camera
    public void loadSettingsFromProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("LoadSettingsFromProfile", commonCallbacks$CompletionCallback0, new Object[0]);
    }

    public void onEvent3BackgroundThread(DataCameraGetPushRecordingName dataCameraGetPushRecordingName0) {

        class dji.internal.camera.MultiLensCamera.13 implements Runnable {
            final MediaFile jqJ;
            final MultiLensCamera jrO;

            dji.internal.camera.MultiLensCamera.13(MultiLensCamera multiLensCamera0, MediaFile mediaFile0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void removeAllListeners() {
    }

    @Override  // dji.sdk.camera.Camera
    public void restoreFactorySettings(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void saveSettingsToProfile(CustomSettingsProfile settingsDefinitions$CustomSettingsProfile0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setBeaconAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setCameraVideoStreamSource(CameraVideoStreamSource cameraVideoStreamSource0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setCameraVideoStreamSourceCallback(dji.common.camera.CameraVideoStreamSource.Callback cameraVideoStreamSource$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setCaptureCameraStreamSettings(CameraStreamSettings cameraStreamSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setCustomExpandDirectoryNameSettings(CustomExpandNameSettings customExpandNameSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(customExpandNameSettings0, "CustomExpandDirectoryNameSettings", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Camera
    public void setCustomExpandFileNameSettings(CustomExpandNameSettings customExpandNameSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setFileIndexMode(FileIndexMode settingsDefinitions$FileIndexMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$FileIndexMode0, "FileIndexMode", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Camera
    public void setFlatMode(FlatCameraMode settingsDefinitions$FlatCameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setLEDAutoTurnOffEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setLaserEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setLaserServiceMode(LaserServiceMode laserServiceMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setLogExportStateCallback(dji.common.camera.LogExportState.Callback logExportState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMediaFileCallback(dji.sdk.media.MediaFile.Callback mediaFile$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMediaFileCustomInformation(String s, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMode(CameraMode settingsDefinitions$CameraMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setRecordCameraStreamSettings(CameraStreamSettings cameraStreamSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setStorageLocation(StorageLocation settingsDefinitions$StorageLocation0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setStorageStateCallBack(dji.common.camera.StorageState.Callback storageState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSuperResolutionCaptureArea(RectF rectF0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rectF0, "SuperResolutionCaptureArea", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Camera
    public void setSuperResolutionStateCallback(dji.common.camera.SuperResolutionState.Callback superResolutionState$Callback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSystemStateCallback(Callback systemState$Callback0) {
        this.jrC = systemState$Callback0;
        if(this.jrC != null && this.jrI != null) {
            this.cYo();
        }
    }

    @Override  // dji.sdk.camera.Camera
    public void setVideoCaptionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "VideoCaptionEnabled", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Camera
    public void setWatermarkSettings(WatermarkSettings watermarkSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(watermarkSettings0, "WatermarkSettings", commonCallbacks$CompletionCallback0);
    }

    @Override  // dji.sdk.camera.Camera
    public void startLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MultiLensCamera.9 implements DJIActionCallback {
            final MultiLensCamera jrO;
            final CompletionCallback val$callback;

            dji.internal.camera.MultiLensCamera.9(MultiLensCamera multiLensCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    }

    @Override  // dji.sdk.camera.Camera
    public void startShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void stopLogExport(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MultiLensCamera.10 implements DJIActionCallback {
            final MultiLensCamera jrO;
            final CompletionCallback val$callback;

            dji.internal.camera.MultiLensCamera.10(MultiLensCamera multiLensCamera0, CompletionCallback commonCallbacks$CompletionCallback0) {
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
    public void stopRecordVideo(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void stopShootPhoto(CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

