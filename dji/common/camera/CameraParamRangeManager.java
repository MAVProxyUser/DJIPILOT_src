package dji.common.camera;

import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.FlightMode;
import dji.common.util.DJIParamMinMaxCapability;
import dji.internal.camera.SSDRawMode;
import dji.internal.logics.CommonUtil;
import dji.log.DJILog;
import dji.logic.utils.DJICameraSupportUtil;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class CameraParamRangeManager {
    private static final String TAG;
    private AntiFlickerFrequency[] antiFlickerRange;
    private Aperture[] cameraApertureRange;
    private CameraColor[] cameraFilterRange;
    private ISO[] cameraISORange;
    private CameraMode[] cameraModeRange;
    private SSDColor[] cameraSSDColorRange;
    private DJISDKCacheKey defaultKey;
    private DisplayMode[] displayModeRange;
    private ExposureCompensation[] exposureCompensationRange;
    private ExposureMode[] exposureModeRange;
    private int[][] flatCameraModeChildRange;
    private FlatCameraMode[] flatCameraModeRange;
    private FlatCameraMode[] flatPhotoModeRange;
    private PhotoFileFormat[] hyperlapseOriginalImagesFormatRange;
    private ArrayList listeners;
    private static Integer maxFlatCameraModeChildRange;
    private OnValueChangeListener onValueChangeListener;
    private Orientation[] orientationRange;
    private PhotoFileFormat[] panoOriginalImagesFormatRange;
    private PhotoAspectRatio[] photoAspectRatioRange;
    private PhotoFileFormat[] photoFileFormatRange;
    private ResolutionAndFrameRate[] resolutionAndFrameRateRange;
    private int[][] shootPhotoModeChildRange;
    private ShootPhotoMode[] shootPhotoModeRange;
    private ShutterSpeed[] shutterSpeedRange;
    private ResolutionAndFrameRate[] ssdResolutionAndFrameRateRange;
    private VideoResolution[] ssdVideoResolutionRange;
    private ThermalPalette[] thermalPaletteRange;
    private VideoFileCompressionStandard[] videoFileCompressionStandardsRange;
    private VideoFileFormat[] videoFileFormatRange;
    private VideoStandard[] videoStandardRange;
    private int[] whiteBalanceCustomColorTemperatureRange;
    private WhiteBalancePreset[] whiteBalancePresentRange;

    static {
    }

    public CameraParamRangeManager(OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0, DJISDKCacheKey dJISDKCacheKey0) {
        this.cameraISORange = null;
        this.ssdVideoResolutionRange = null;
        this.ssdResolutionAndFrameRateRange = null;
        this.exposureCompensationRange = null;
        this.exposureModeRange = null;
        this.cameraModeRange = null;
        this.flatCameraModeRange = null;
        this.flatPhotoModeRange = null;
        this.shootPhotoModeRange = null;
        this.photoFileFormatRange = null;
        this.panoOriginalImagesFormatRange = null;
        this.hyperlapseOriginalImagesFormatRange = null;
        this.shootPhotoModeChildRange = (int[][])0;
        this.flatCameraModeChildRange = (int[][])0;
        this.whiteBalancePresentRange = null;
        this.whiteBalanceCustomColorTemperatureRange = null;
        this.photoAspectRatioRange = null;
        this.videoFileFormatRange = null;
        this.antiFlickerRange = null;
        this.videoStandardRange = null;
        this.videoFileCompressionStandardsRange = null;
        this.orientationRange = null;
        this.resolutionAndFrameRateRange = null;
        this.shutterSpeedRange = null;
        this.cameraApertureRange = null;
        this.cameraFilterRange = null;
        this.cameraSSDColorRange = null;
        this.displayModeRange = null;
        this.thermalPaletteRange = null;
        this.onValueChangeListener = dJISDKCacheHWAbstraction$OnValueChangeListener0;
        this.defaultKey = dJISDKCacheKey0;
        if(this.onValueChangeListener != null) {
            this.triggerUpdateAll();
            this.listeners = new ArrayList();
            this.addListenersForISORange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("ExposureMode"), dJISDKCacheKey0.Bp("Mode"), dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("CameraColor"), dJISDKCacheKey0.Bp("ISOCapability")});
            this.addListenersForExposureCompensationRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureMode")});
            this.addListenersForExposureModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureSensitivityMode")});
            this.addListenersForCameraModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForFlatCameraModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureMode")});
            this.addListenersForFlatPhotoModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureMode")});
            this.addListenersForShootPhotoModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), KeyHelper.getFlightControllerKey("control_gimbal_behavior")});
            this.addListenersForShootPhotoModeChildRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("PhotoFileFormat")});
            this.addListenersForPhotoFileFormatRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("CameraTrackingMode"), dJISDKCacheKey0.Bp("FlatCameraMode")});
            this.addListenersForWhiteBalancePresentRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForWhiteBalanceCustomColorTemperatureRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForPhotoAspectRatioRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("CameraTrackingMode")});
            this.addListenersForVideoFileFormatRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForAntiFlickerRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForVideoStandardRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForVideoCompressionStandardRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForOrientationRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("CameraTrackingMode")});
            this.addListenersForShutterSpeedRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("ExposureMode"), dJISDKCacheKey0.Bp("Mode"), dJISDKCacheKey0.Bp("ResolutionFrameRate")});
            this.addListenersForApertureRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureMode")});
            this.addListenersForSSDVideoLookRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ExposureSensitivityMode"), dJISDKCacheKey0.Bp("ActivateSSDVideoLicense")});
            this.addListenersForCameraFilterRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("Mode"), dJISDKCacheKey0.Bp("SSDVideoRecordingEnabled"), dJISDKCacheKey0.Bp("ExposureSensitivityMode")});
            this.addListenersForSSDVideoResolutionRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ssdRawMode"), dJISDKCacheKey0.Bp("ResolutionFrameRate")});
            this.addListenersForSSDVideoResolutionAndFrameRateRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType"), dJISDKCacheKey0.Bp("ssdRawMode"), dJISDKCacheKey0.Bp("Mode"), dJISDKCacheKey0.Bp("VideoStandard"), dJISDKCacheKey0.Bp("VideoFileCompressionStandard")});
            this.addListenersForPanoOriginalImagesFormatRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForHyperlapseOriginalImagesFormatRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForDualCameraDisplayModeRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
            this.addListenersForThermalPaletteRange(new DJISDKCacheKey[]{dJISDKCacheKey0.Bp("CameraType")});
        }
    }

    static void access$000(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$100(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1000(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1100(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1200(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1300(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1400(CameraParamRangeManager cameraParamRangeManager0) {
        cameraParamRangeManager0.updateCameraWhiteBalancePresentRange();
    }

    static void access$1500(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1600(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1700(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1800(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$1900(CameraParamRangeManager cameraParamRangeManager0) {
        cameraParamRangeManager0.updateCameraVideoStandardRange();
    }

    static void access$200(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2000(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2100(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2200(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2400(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2500(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2600(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$2700(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$300(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$400(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$500(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$600(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$700(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$800(CameraParamRangeManager cameraParamRangeManager0) {
    }

    static void access$900(CameraParamRangeManager cameraParamRangeManager0) {
    }

    private void addListener(DJIParamAccessListener dJIParamAccessListener0, DJISDKCacheKey[] arr_dJISDKCacheKey) {
    }

    private void addListenersForAntiFlickerRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.18 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.18(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForApertureRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.23 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.23(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                CameraParamRangeManager.this.updateApertureRange();
            }
        }

    }

    private void addListenersForCameraFilterRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.24 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.24(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForCameraModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.6 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.6() {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForDualCameraDisplayModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForExposureCompensationRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.4 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.4(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForExposureModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.5 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.5() {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                CameraParamRangeManager.access$400(CameraParamRangeManager.this);
            }
        }

    }

    private void addListenersForFlatCameraModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForFlatPhotoModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForHyperlapseOriginalImagesFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForISORange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.3 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.3(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForOrientationRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.21 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.21() {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForPanoOriginalImagesFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.12 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.12(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForPhotoAspectRatioRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.16 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.16(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForPhotoFileFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForSSDVideoLookRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.25 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.25() {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForSSDVideoResolutionAndFrameRateRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.2 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.2(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForSSDVideoResolutionRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.1 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.1(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForShootPhotoModeChildRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.10 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.10(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForShootPhotoModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.9 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.9(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForShutterSpeedRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.22 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.22() {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForThermalPaletteRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            {
                CameraParamRangeManager.this = cameraParamRangeManager0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                CameraParamRangeManager.access$2700(CameraParamRangeManager.this);
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForVideoCompressionStandardRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.20 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.20(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForVideoFileFormatRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.17 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.17(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForVideoStandardRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.19 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.19(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForWhiteBalanceCustomColorTemperatureRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                CameraParamRangeManager.access$1500(CameraParamRangeManager.this);
            }
        }, arr_dJISDKCacheKey);
    }

    private void addListenersForWhiteBalancePresentRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.common.camera.CameraParamRangeManager.14 implements DJIParamAccessListener {
            dji.common.camera.CameraParamRangeManager.14(CameraParamRangeManager cameraParamRangeManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addOneListener(DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
    }

    private boolean areDifferent2Degrees(int[][] arr2_v, int[][] arr2_v1) {
    }

    private static ShutterSpeed[] defaultAircraftRange() {
    }

    private static ExposureCompensation[] defaultExposureCompensationList() {
    }

    private static ShutterSpeed[] defaultGD600ShutterSpeedRange() {
    }

    private static ShutterSpeed[] defaultGD610ShutterSpeedRange() {
    }

    private static ShutterSpeed[] defaultHandheldRange() {
        return new ShutterSpeed[]{ShutterSpeed.SHUTTER_SPEED_1_8000, ShutterSpeed.SHUTTER_SPEED_1_6400, ShutterSpeed.SHUTTER_SPEED_1_5000, ShutterSpeed.SHUTTER_SPEED_1_4000, ShutterSpeed.SHUTTER_SPEED_1_3200, ShutterSpeed.SHUTTER_SPEED_1_2500, ShutterSpeed.SHUTTER_SPEED_1_2000, ShutterSpeed.SHUTTER_SPEED_1_1600, ShutterSpeed.SHUTTER_SPEED_1_1250, ShutterSpeed.SHUTTER_SPEED_1_1000, ShutterSpeed.SHUTTER_SPEED_1_800, ShutterSpeed.SHUTTER_SPEED_1_640, ShutterSpeed.SHUTTER_SPEED_1_500, ShutterSpeed.SHUTTER_SPEED_1_400, ShutterSpeed.SHUTTER_SPEED_1_320, ShutterSpeed.SHUTTER_SPEED_1_240, ShutterSpeed.SHUTTER_SPEED_1_200, ShutterSpeed.SHUTTER_SPEED_1_160, ShutterSpeed.SHUTTER_SPEED_1_120, ShutterSpeed.SHUTTER_SPEED_1_100, ShutterSpeed.SHUTTER_SPEED_1_80, ShutterSpeed.SHUTTER_SPEED_1_60, ShutterSpeed.SHUTTER_SPEED_1_50, ShutterSpeed.SHUTTER_SPEED_1_40, ShutterSpeed.SHUTTER_SPEED_1_30, ShutterSpeed.SHUTTER_SPEED_1_25, ShutterSpeed.SHUTTER_SPEED_1_20, ShutterSpeed.SHUTTER_SPEED_1_15, ShutterSpeed.SHUTTER_SPEED_1_12_DOT_5, ShutterSpeed.SHUTTER_SPEED_1_10, ShutterSpeed.SHUTTER_SPEED_1_8, ShutterSpeed.SHUTTER_SPEED_1_6_DOT_25, ShutterSpeed.SHUTTER_SPEED_1_5, ShutterSpeed.SHUTTER_SPEED_1_4, ShutterSpeed.SHUTTER_SPEED_1_3, ShutterSpeed.SHUTTER_SPEED_1_2_DOT_5, ShutterSpeed.SHUTTER_SPEED_1_2, ShutterSpeed.SHUTTER_SPEED_1_1_DOT_67, ShutterSpeed.SHUTTER_SPEED_1_1_DOT_25, ShutterSpeed.SHUTTER_SPEED_1, ShutterSpeed.SHUTTER_SPEED_1_DOT_3, ShutterSpeed.SHUTTER_SPEED_1_DOT_6, ShutterSpeed.SHUTTER_SPEED_2, ShutterSpeed.SHUTTER_SPEED_2_DOT_5, ShutterSpeed.SHUTTER_SPEED_3, ShutterSpeed.SHUTTER_SPEED_3_DOT_2, ShutterSpeed.SHUTTER_SPEED_4, ShutterSpeed.SHUTTER_SPEED_5, ShutterSpeed.SHUTTER_SPEED_6, ShutterSpeed.SHUTTER_SPEED_7, ShutterSpeed.SHUTTER_SPEED_8, ShutterSpeed.SHUTTER_SPEED_9, ShutterSpeed.SHUTTER_SPEED_10, ShutterSpeed.SHUTTER_SPEED_13, ShutterSpeed.SHUTTER_SPEED_15, ShutterSpeed.SHUTTER_SPEED_20, ShutterSpeed.SHUTTER_SPEED_25, ShutterSpeed.SHUTTER_SPEED_30};
    }

    private static ShutterSpeed[] defaultMavicShutterSpeedRange() {
    }

    private static ShutterSpeed[] defaultP4MRange() {
    }

    private static ShutterSpeed[] defaultSparkShutterSpeedRange() {
    }

    public static int[] getAEBList(CameraType settingsDefinitions$CameraType0) {
    }

    public static Aperture[] getApertureRange(int v) {
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(v);
            if(settingsDefinitions$CameraType0 == null) {
                return null;
            }
            ExposureMode settingsDefinitions$ExposureMode0 = CameraParamRangeManager.getExposureMode(v);
            if(settingsDefinitions$ExposureMode0 == null) {
                return null;
            }
            if(ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 || ExposureMode.APERTURE_PRIORITY == settingsDefinitions$ExposureMode0) {
                if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC550 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC550Raw && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6520) {
                    if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6540) {
                        return new Aperture[]{Aperture.F_2_DOT_8, Aperture.F_3_DOT_2, Aperture.F_3_DOT_5, Aperture.F_4, Aperture.F_4_DOT_5, Aperture.F_5, Aperture.F_5_DOT_6, Aperture.F_6_DOT_3, Aperture.F_7_DOT_1, Aperture.F_8, Aperture.F_9, Aperture.F_10, Aperture.F_11, Aperture.F_13, Aperture.F_14, Aperture.F_16};
                    }
                    if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD600 && settingsDefinitions$CameraType0 != CameraType.DJIPayloadCamera) {
                        if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6310 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240_1 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6510 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6310S) {
                            return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336 ? new Aperture[]{Aperture.F_2_DOT_2} : null;
                        }
                        return new Aperture[]{Aperture.F_2_DOT_8, Aperture.F_3_DOT_2, Aperture.F_3_DOT_5, Aperture.F_4, Aperture.F_4_DOT_5, Aperture.F_5, Aperture.F_5_DOT_6, Aperture.F_6_DOT_3, Aperture.F_7_DOT_1, Aperture.F_8, Aperture.F_9, Aperture.F_10, Aperture.F_11};
                    }
                    return new Aperture[]{Aperture.F_1_DOT_6, Aperture.F_2, Aperture.F_2_DOT_4, Aperture.F_2_DOT_8, Aperture.F_3_DOT_4, Aperture.F_4, Aperture.F_4_DOT_8, Aperture.F_5_DOT_6, Aperture.F_6_DOT_8, Aperture.F_8, Aperture.F_9_DOT_6, Aperture.F_11, Aperture.F_14};
                }
                return new Aperture[]{Aperture.F_1_DOT_7, Aperture.F_1_DOT_8, Aperture.F_2, Aperture.F_2_DOT_2, Aperture.F_2_DOT_5, Aperture.F_2_DOT_8, Aperture.F_3_DOT_2, Aperture.F_3_DOT_5, Aperture.F_4, Aperture.F_4_DOT_5, Aperture.F_5, Aperture.F_5_DOT_6, Aperture.F_6_DOT_3, Aperture.F_7_DOT_1, Aperture.F_8, Aperture.F_9, Aperture.F_10, Aperture.F_11, Aperture.F_13, Aperture.F_14, Aperture.F_16};
            }
        }
        return null;
    }

    private int[] getBurstList(CameraType settingsDefinitions$CameraType0) {
    }

    private static ResolutionAndFrameRate[] getCV600AndFC350ResolutionAndFrameRateArray(PlatformType dJIComponentManager$PlatformType0, VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getCamera240ResolutionAndFrameRateArray(int v) {
        return CameraParamRangeManager.getTrackingMode(v) ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_120_FPS)};
    }

    private static ResolutionAndFrameRate[] getCamera240_1ResolutionAndFrameRateArray(int v) {
    }

    private static ResolutionAndFrameRate[] getCamera245ResolutionAndFrameRateArray(int v) {
        return CameraParamRangeManager.getTrackingMode(v) ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)};
    }

    private static CameraColor getCameraColor(int v) {
        return (CameraColor)CameraParamRangeManager.getKeyAvailableValue(KeyHelper.getCameraKey(v, "CameraColor"));
    }

    public static ArrayList getCameraISOList(int v, int v1) {
    }

    private static CameraMode getCameraMode(int v) {
    }

    public static CameraMode[] getCameraModeRange(int v) {
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(v);
        if(settingsDefinitions$CameraType0 == null) {
            return null;
        }
        switch(dji.common.camera.CameraParamRangeManager.28.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[settingsDefinitions$CameraType0.ordinal()]) {
            case 3: {
                return new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.PLAYBACK};
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                return new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.PLAYBACK, CameraMode.MEDIA_DOWNLOAD};
            }
            case 8: 
            case 9: {
                return dJIComponentManager$PlatformType0 == PlatformType.OSMO ? new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.MEDIA_DOWNLOAD} : new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.PLAYBACK, CameraMode.MEDIA_DOWNLOAD};
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: 
            case 26: 
            case 27: {
                return new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.MEDIA_DOWNLOAD};
            }
            case 1: 
            case 2: 
            case 28: {
                return new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO, CameraMode.MEDIA_DOWNLOAD, CameraMode.BROADCAST};
            }
            case 29: {
                return new CameraMode[]{CameraMode.SHOOT_PHOTO, CameraMode.RECORD_VIDEO};
            }
            default: {
                return null;
            }
        }
    }

    private static ResolutionAndFrameRate[] getDual245ResolutionAndFrameRateArray(int v) {
        return v == 2 ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_640x360, VideoFrameRate.FRAME_RATE_8_DOT_7_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2688x1512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS)};
    }

    public static DisplayMode[] getDualCameraDisplayModeRange(int v) {
    }

    private int getExpectedSenderIdByIndex() {
    }

    public static ExposureCompensation[] getExposureCompensationRange(int v) {
    }

    private static ExposureMode getExposureMode(int v) {
    }

    public static ExposureMode[] getExposureModeRange(int v) {
    }

    private static ResolutionAndFrameRate[] getFC220ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC220SResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
        return settingsDefinitions$VideoStandard0 == VideoStandard.NTSC ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1280x720, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1280x720, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1280x720, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1280x720, VideoFrameRate.FRAME_RATE_25_FPS)};
    }

    private static ResolutionAndFrameRate[] getFC230ResolutionAndFrameRateArray() {
    }

    private static ResolutionAndFrameRate[] getFC260ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC300SResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC300XAndFC300XWResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC330XResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC550AndFC550RawResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getFC6310ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0, VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, boolean z) {
    }

    private static ResolutionAndFrameRate[] getFC6510ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0, VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, CameraMode settingsDefinitions$CameraMode0) {
        ResolutionAndFrameRate[] arr_resolutionAndFrameRate;
        if(settingsDefinitions$CameraMode0 != null && settingsDefinitions$CameraMode0 == CameraMode.BROADCAST) {
            return settingsDefinitions$VideoStandard0 == VideoStandard.NTSC ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS)};
        }
        if(settingsDefinitions$VideoFileCompressionStandard0 != VideoFileCompressionStandard.H264) {
            arr_resolutionAndFrameRate = settingsDefinitions$VideoStandard0 == VideoStandard.NTSC ? new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)} : new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x1572, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x1572, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_120_FPS)};
        }
        else if(settingsDefinitions$VideoStandard0 == VideoStandard.NTSC) {
            arr_resolutionAndFrameRate = new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_59_DOT_940_FPS)};
            if(DataCameraGetPushStateInfo.getInstance().getVerstion() >= 4) {
                LinkedList linkedList0 = new LinkedList(Arrays.asList(arr_resolutionAndFrameRate));
                linkedList0.add(new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_120_FPS));
                ResolutionAndFrameRate[] arr_resolutionAndFrameRate1 = (ResolutionAndFrameRate[])linkedList0.toArray(new ResolutionAndFrameRate[linkedList0.size()]);
            }
        }
        else {
            arr_resolutionAndFrameRate = new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_23_DOT_976_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_25_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_47_DOT_950_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_4096x2160, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_2720x1530, VideoFrameRate.FRAME_RATE_50_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_50_FPS)};
        }
        if(DataCameraGetPushStateInfo.getInstance().getVerstion() >= 4) {
            LinkedList linkedList1 = new LinkedList(Arrays.asList(arr_resolutionAndFrameRate));
            linkedList1.add(new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_120_FPS));
            return (ResolutionAndFrameRate[])linkedList1.toArray(new ResolutionAndFrameRate[linkedList1.size()]);
        }
        return arr_resolutionAndFrameRate;
    }

    private static ResolutionAndFrameRate[] getFC6520ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0, VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, CameraMode settingsDefinitions$CameraMode0) {
    }

    private static ResolutionAndFrameRate[] getFC6540ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0, VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, CameraMode settingsDefinitions$CameraMode0) {
    }

    public static FlatCameraMode[] getFlatCameraMode(int v) {
    }

    public static FlatCameraMode[] getFlatPhotoMode(int v) {
    }

    private static ResolutionAndFrameRate[] getGD600ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0) {
    }

    private static ResolutionAndFrameRate[] getGD610DualResolutionAndFrameRateArray(int v) {
    }

    private static ResolutionAndFrameRate[] getGD610TripleResolutionAndFrameRateArray(int v) {
        switch(v) {
            case 0: {
                return new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_3840x2160, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS), new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS)};
            }
            case 3: {
                return new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS)};
            }
            default: {
                return new ResolutionAndFrameRate[]{new ResolutionAndFrameRate(VideoResolution.RESOLUTION_640x512, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS)};
            }
        }
    }

    public static ISO[] getISORange(int v) {
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(v);
            if(settingsDefinitions$CameraType0 == null) {
                return null;
            }
            CameraMode settingsDefinitions$CameraMode0 = CameraParamRangeManager.getCameraMode(v);
            if(settingsDefinitions$CameraMode0 == null) {
                return null;
            }
            ExposureMode settingsDefinitions$ExposureMode0 = CameraParamRangeManager.getExposureMode(v);
            if(settingsDefinitions$ExposureMode0 == null) {
                return null;
            }
            CameraColor settingsDefinitions$CameraColor0 = CameraParamRangeManager.getCameraColor(v);
            ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0 = CameraUtils.getExposureSensitivityMode(v);
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD600 || settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600} : new ISO[]{ISO.AUTO};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC260 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC300S || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC300X || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC350 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC300XW || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC330X || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeCV600 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220S || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1102) {
                goto label_57;
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC550 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC550Raw || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6540 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6520) {
                goto label_52;
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310S) {
                goto label_49;
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336) {
                return new ISO[]{ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6510) {
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC230) {
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC240_1) {
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    if(settingsDefinitions$CameraColor0 == null) {
                        return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400};
                    }
                    switch(dji.common.camera.CameraParamRangeManager.28.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraColor[settingsDefinitions$CameraColor0.ordinal()]) {
                        case 1: 
                        case 2: {
                            return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400};
                        }
                        case 3: {
                            return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600};
                        }
                        case 4: {
                            break;
                        }
                        default: {
                            return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
                        }
                    }
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC240) {
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC245_IMX477) {
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600};
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight) {
                return v == 0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800, ISO.ISO_25600} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800};
            }
            DJIParamMinMaxCapability dJIParamMinMaxCapability0 = (DJIParamMinMaxCapability)CacheHelper.Kkkkkkkkkkkkkkkkkk(v, "ISOCapability");
            if(dJIParamMinMaxCapability0 != null) {
                ArrayList arrayList0 = CameraParamRangeManager.getCameraISOList(dJIParamMinMaxCapability0.getMin().intValue(), dJIParamMinMaxCapability0.getMax().intValue());
                int v1 = arrayList0.size();
                return v1 <= 0 ? null : ((ISO[])arrayList0.toArray(new ISO[v1]));
            label_49:
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800} : new ISO[]{ISO.AUTO, ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200};
            label_52:
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    if(ExposureMode.MANUAL == settingsDefinitions$ExposureMode0) {
                        return settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6540 || settingsDefinitions$ExposureSensitivityMode0 == null || settingsDefinitions$ExposureSensitivityMode0 != ExposureSensitivityMode.EI ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600};
                    }
                    return settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6540 || settingsDefinitions$ExposureSensitivityMode0 == null || settingsDefinitions$ExposureSensitivityMode0 != ExposureSensitivityMode.EI ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.AUTO} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.AUTO};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800, ISO.ISO_25600} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.ISO_6400, ISO.ISO_12800, ISO.ISO_25600, ISO.AUTO};
            label_57:
                if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                    return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.ISO_3200, ISO.AUTO};
                }
                return ExposureMode.MANUAL == settingsDefinitions$ExposureMode0 ? new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600} : new ISO[]{ISO.ISO_100, ISO.ISO_200, ISO.ISO_400, ISO.ISO_800, ISO.ISO_1600, ISO.AUTO};
            }
        }
        return null;
    }

    private PhotoFileFormat getImageFormat(int v) {
    }

    public static int[] getIntervalTimeRange(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CameraType settingsDefinitions$CameraType0) {
    }

    private static Object getKeyAvailableValue(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private static Integer getMaxRangeValue() {
        Integer integer0 = CameraParamRangeManager.maxFlatCameraModeChildRange;
        if(integer0 != null) {
            return integer0;
        }
        int v1 = 0;
        for(int v = 0; v < FlatCameraMode.values().length; ++v) {
            if(FlatCameraMode.values()[v] != FlatCameraMode.UNKNOWN && FlatCameraMode.values()[v].value() > v1) {
                v1 = FlatCameraMode.values()[v].value();
            }
        }
        CameraParamRangeManager.maxFlatCameraModeChildRange = v1;
        return CameraParamRangeManager.maxFlatCameraModeChildRange;
    }

    private int[] getPanoramaModeRangeList(CameraType settingsDefinitions$CameraType0) {
        if(CameraUtils.isProductSupportPanoSphere()) {
            return this.isSupportSRPhoto(settingsDefinitions$CameraType0) ? new int[]{PhotoPanoramaMode.PANORAMA_MODE_3X1.value(), PhotoPanoramaMode.PANORAMA_MODE_3X3.value(), PhotoPanoramaMode.PANORAMA_MODE_SPHERE.value(), PhotoPanoramaMode.PANORAMA_MODE_180.value(), PhotoPanoramaMode.PANORAMA_MODE_SUPER_RESOLUTION.value()} : new int[]{PhotoPanoramaMode.PANORAMA_MODE_3X1.value(), PhotoPanoramaMode.PANORAMA_MODE_3X3.value(), PhotoPanoramaMode.PANORAMA_MODE_SPHERE.value(), PhotoPanoramaMode.PANORAMA_MODE_180.value()};
        }
        return new int[]{PhotoPanoramaMode.PANORAMA_MODE_3X1.value(), PhotoPanoramaMode.PANORAMA_MODE_3X3.value(), PhotoPanoramaMode.PANORAMA_MODE_180.value()};
    }

    private static ResolutionAndFrameRate getResolutionAndFrameRate(int v) {
        return (ResolutionAndFrameRate)CameraParamRangeManager.getKeyAvailableValue(KeyHelper.getCameraKey(v, "ResolutionFrameRate"));
    }

    private static SSDRawMode getSSDRawMode(int v) {
        return (SSDRawMode)CameraParamRangeManager.getKeyAvailableValue(KeyHelper.getCameraKey(v, "ssdRawMode"));
    }

    public static ResolutionAndFrameRate[] getSSDVideoResolutionAndFrameRateRange(int v) {
    }

    public static VideoResolution[] getSSDVideoResolutionRange(int v) {
    }

    public static ShutterSpeed[] getShutterSpeedRange(int v) {
        ShutterSpeed[] arr_settingsDefinitions$ShutterSpeed1;
        ExposureMode settingsDefinitions$ExposureMode0 = CameraParamRangeManager.getExposureMode(v);
        ShutterSpeed[] arr_settingsDefinitions$ShutterSpeed = null;
        if(settingsDefinitions$ExposureMode0 == null) {
            return null;
        }
        CameraMode settingsDefinitions$CameraMode0 = CameraParamRangeManager.getCameraMode(v);
        if(settingsDefinitions$CameraMode0 == null) {
            return null;
        }
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(v);
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        if(dJIComponentManager$PlatformType0 == null) {
            return null;
        }
        if((DJIComponentManager.getInstance().acg()) && (settingsDefinitions$ExposureMode0 == ExposureMode.SHUTTER_PRIORITY || settingsDefinitions$ExposureMode0 == ExposureMode.MANUAL)) {
            switch(dji.common.camera.CameraParamRangeManager.28.$SwitchMap$dji$midware$component$DJIComponentManager$PlatformType[dJIComponentManager$PlatformType0.ordinal()]) {
                case 4: 
                case 9: {
                    arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultHandheldRange();
                    break;
                }
                default: {
                    if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220S) {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultMavicShutterSpeedRange();
                    }
                    else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD600 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC2403 || settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultGD600ShutterSpeedRange();
                    }
                    else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1102) {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultSparkShutterSpeedRange();
                    }
                    else if(v == 0 && (settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight)) {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultGD610ShutterSpeedRange();
                    }
                    else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336) {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultP4MRange();
                    }
                    else {
                        arr_settingsDefinitions$ShutterSpeed1 = CameraParamRangeManager.defaultAircraftRange();
                    }
                }
            }
            if(settingsDefinitions$CameraMode0 == CameraMode.RECORD_VIDEO) {
                ResolutionAndFrameRate resolutionAndFrameRate0 = CameraParamRangeManager.getResolutionAndFrameRate(v);
                if(resolutionAndFrameRate0 != null) {
                    LinkedList linkedList0 = CameraParamRangeManager.pruneByVideoFrameRate(arr_settingsDefinitions$ShutterSpeed1, resolutionAndFrameRate0.getFrameRate());
                    arr_settingsDefinitions$ShutterSpeed1 = (ShutterSpeed[])linkedList0.toArray(new ShutterSpeed[linkedList0.size()]);
                }
            }
            arr_settingsDefinitions$ShutterSpeed = arr_settingsDefinitions$ShutterSpeed1;
            if(CameraParamRangeManager.getTrackingMode(v)) {
                LinkedList linkedList1 = CameraParamRangeManager.pruneByVideoFrameRate(arr_settingsDefinitions$ShutterSpeed, VideoFrameRate.FRAME_RATE_29_DOT_970_FPS);
                return (ShutterSpeed[])linkedList1.toArray(new ShutterSpeed[linkedList1.size()]);
            }
        }
        return arr_settingsDefinitions$ShutterSpeed;
    }

    public static ThermalPalette[] getThermalPaletteRange(int v) {
    }

    private static boolean getTrackingMode(int v) {
    }

    private static VideoFileCompressionStandard getVideoFileCompressionStandard(int v) {
    }

    public static ResolutionAndFrameRate[] getVideoResolutionAndFrameRateRange(int v) {
    }

    private static VideoStandard getVideoStandard(int v) {
    }

    public static ResolutionAndFrameRate[] getX5sSSDVideoResolutionAndFrameRateRange(int v) {
    }

    public static ResolutionAndFrameRate[] getX7SSDVideoResolutionAndFrameRateRange(int v) {
    }

    private static ResolutionAndFrameRate[] getXT2ResolutionAndFrameRateArray(VideoStandard settingsDefinitions$VideoStandard0, int v) {
    }

    private boolean isDifferent(int[] arr_v, int[] arr_v1) {
    }

    private boolean isH1CameraForType(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6510 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6520 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6540 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310S;
    }

    private boolean isInPoiMode() {
    }

    private boolean isInTapFlyMode() {
        FlightMode flightMode0 = (FlightMode)CacheHelper.AG("FlightMode");
        return FlightMode.TAP_FLY == flightMode0;
    }

    private boolean isNeedSyncCameraMode() {
        return ((ControlGimbalBehavior)CacheHelper.AG("control_gimbal_behavior")) == ControlGimbalBehavior.BOTH_MOVE && (CommonUtil.isM200Product(null)) && !CommonUtil.isPM430Platform();
    }

    private static boolean isProductOrange(ProductType productType0) {
        if(productType0 == null) {
            productType0 = DJIProductManager.getInstance().dpo();
        }
        return productType0 == ProductType.Orange || productType0 == ProductType.N1 || productType0 == ProductType.BigBanana || productType0 == ProductType.Olives || productType0 == ProductType.OrangeRAW || productType0 == ProductType.OrangeCV600 || productType0 == ProductType.Orange2 || (CommonUtil.isM200Product(productType0));
    }

    private boolean isSupportSRPhoto(CameraType settingsDefinitions$CameraType0) {
    }

    private boolean isTripodMode() {
    }

    public void onDestory() {
    }

    private static LinkedList pruneByVideoFrameRate(ShutterSpeed[] arr_settingsDefinitions$ShutterSpeed, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private void triggerUpdateAll() {
        try {
            this.updateCameraISORange();
            this.updateExposureModeRange();
            this.updateExposureCompensationRange();
            this.updateCameraModeRange();
            this.updateShootPhotoModeRange();
            this.updateShootPhotoModeChildRange();
            this.updateFlatCameraModeRange();
            this.updateFlatPhotoModeRange();
            this.updateFlatCameraModeSubRange();
            this.updateCameraPhotoFileFormatRange();
            this.updateCameraWhiteBalancePresentRange();
            this.updateCameraWhiteBalanceCustomColorTemperatureRange();
            this.updateCameraPhotoAspectRatioRange();
            this.updateVideoFileFormatRange();
            this.updateCameraAntiFlickerRange();
            this.updateCameraOrientationRange();
            this.updateShutterSpeedRange();
            this.updateApertureRange();
            this.updateCameraDigitalFilterRange();
            this.updateSSDVideoResolutionRange();
            this.updateSSDVideoLookRange();
            this.updateSSDVideoResolutionAndFrameRateRange();
            this.updateDualCameraDisplayModeRange();
            this.updateThermalPaletteRange();
        }
        catch(Exception exception0) {
            DJILog.e("CameraParamRangeManager", "init RangeManager fail in triggerUpdateAll method", new Object[0]);
            DJILog.e("CameraParamRangeManager", DJILog.exceptionToString(exception0), new Object[0]);
        }
    }

    private void updateApertureRange() {
    }

    private void updateCameraAntiFlickerRange() {
    }

    private void updateCameraDigitalFilterRange() {
        CameraColor[] arr_settingsDefinitions$CameraColor;
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
            int v = DataCameraGetPushStateInfo.getInstance().getVerstion(this.getExpectedSenderIdByIndex());
            if(settingsDefinitions$CameraType0 == null) {
                return;
            }
            boolean z = CameraUtils.getSSDVideoRecordingEnabled(this.defaultKey.getIndex());
            CameraMode settingsDefinitions$CameraMode0 = (CameraMode)CacheHelper.Kkkkkkkkkkkkkkkkkk(this.defaultKey.getIndex(), "Mode");
            ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0 = CameraUtils.getExposureSensitivityMode(this.defaultKey.getIndex());
            if(!z || settingsDefinitions$CameraMode0 != CameraMode.RECORD_VIDEO) {
                if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6520) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.D_CINELIKE, CameraColor.D_LOG, CameraColor.NONE, CameraColor.TRUE_COLOR, CameraColor.ART, CameraColor.FILM_A, CameraColor.FILM_B, CameraColor.FILM_C, CameraColor.FILM_D, CameraColor.FILM_E, CameraColor.FILM_F, CameraColor.FILM_G, CameraColor.FILM_H, CameraColor.FILM_I};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6540) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.D_CINELIKE};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6510 && v >= 5 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6310S) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.TRUE_COLOR, CameraColor.D_CINELIKE, CameraColor.D_LOG, CameraColor.FILM_A, CameraColor.FILM_B, CameraColor.FILM_C, CameraColor.FILM_D, CameraColor.FILM_E, CameraColor.FILM_F, CameraColor.FILM_G, CameraColor.FILM_H, CameraColor.FILM_I};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220 && v >= 9) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.BRIGHT, CameraColor.TRUE_COLOR_EXT, CameraColor.D_CINELIKE, CameraColor.D_LOG, CameraColor.FILM_A, CameraColor.FILM_B, CameraColor.FILM_C, CameraColor.FILM_D, CameraColor.FILM_E, CameraColor.FILM_F, CameraColor.FILM_G, CameraColor.FILM_H, CameraColor.FILM_I};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC330X && v >= 7) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.D_LOG, CameraColor.D_CINELIKE, CameraColor.TRUE_COLOR, CameraColor.NONE, CameraColor.ART, CameraColor.BLACK_AND_WHITE, CameraColor.BRIGHT, CameraColor.M_31, CameraColor.K_DX, CameraColor.PRISMO, CameraColor.JUGO};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD600 || settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.BLACK_AND_WHITE};
                }
                else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1102 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC2403) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE};
                }
                else if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC230) {
                    if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240_1 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC245_IMX477) {
                        arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.D_LOG, CameraColor.D_CINELIKE, CameraColor.NONE, CameraColor.ART, CameraColor.BLACK_AND_WHITE, CameraColor.BRIGHT, CameraColor.M_31, CameraColor.K_DX, CameraColor.PRISMO, CameraColor.JUGO};
                    }
                    else if(settingsDefinitions$CameraMode0 == CameraMode.SHOOT_PHOTO) {
                        arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE};
                    }
                    else if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC245_IMX477) {
                        arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.D_LOG, CameraColor.HLG};
                    }
                    else {
                        arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.D_CINELIKE};
                    }
                }
                else if(CameraParamRangeManager.getCameraMode(this.defaultKey.getIndex()) == CameraMode.RECORD_VIDEO) {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.D_CINELIKE};
                }
                else {
                    arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE};
                }
            }
            else if(settingsDefinitions$ExposureSensitivityMode0 != ExposureSensitivityMode.EI) {
                arr_settingsDefinitions$CameraColor = new CameraColor[]{CameraColor.NONE, CameraColor.D_CINELIKE};
            }
            else {
                arr_settingsDefinitions$CameraColor = null;
            }
        }
        else {
            arr_settingsDefinitions$CameraColor = null;
        }
        if(arr_settingsDefinitions$CameraColor == null) {
            return;
        }
        if(this.cameraFilterRange != null && (Arrays.deepEquals(this.cameraFilterRange, arr_settingsDefinitions$CameraColor))) {
            return;
        }
        this.cameraFilterRange = arr_settingsDefinitions$CameraColor;
        OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
        if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
            dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$CameraColor, this.defaultKey.Bp("cameraColorRange"));
        }
    }

    private void updateCameraHyperlapseOriginalImagesFormatRange() {
        PhotoFileFormat[] arr_settingsDefinitions$PhotoFileFormat;
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
            if(settingsDefinitions$CameraType0 == null) {
                return;
            }
            switch(dji.common.camera.CameraParamRangeManager.28.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[settingsDefinitions$CameraType0.ordinal()]) {
                case 22: 
                case 24: 
                case 25: {
                    arr_settingsDefinitions$PhotoFileFormat = new PhotoFileFormat[]{PhotoFileFormat.RAW, PhotoFileFormat.JPEG};
                    break;
                }
                default: {
                    arr_settingsDefinitions$PhotoFileFormat = null;
                }
            }
            if(arr_settingsDefinitions$PhotoFileFormat == null) {
                return;
            }
            if(this.hyperlapseOriginalImagesFormatRange != null && (Arrays.deepEquals(this.hyperlapseOriginalImagesFormatRange, arr_settingsDefinitions$PhotoFileFormat))) {
                return;
            }
            this.hyperlapseOriginalImagesFormatRange = arr_settingsDefinitions$PhotoFileFormat;
            OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
            if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
                dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$PhotoFileFormat, this.defaultKey.Bp("HyperlapseOriginalImagesFormatRange"));
            }
        }
    }

    private void updateCameraISORange() {
    }

    private void updateCameraModeRange() {
    }

    private void updateCameraOrientationRange() {
        Orientation[] arr_settingsDefinitions$Orientation;
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
            if(settingsDefinitions$CameraType0 == null) {
                return;
            }
            Boolean boolean0 = Boolean.valueOf(CameraParamRangeManager.getTrackingMode(this.defaultKey.getIndex()));
            if(boolean0 != null && (boolean0.booleanValue())) {
                arr_settingsDefinitions$Orientation = new Orientation[]{Orientation.LANDSCAPE};
            }
            else {
                arr_settingsDefinitions$Orientation = settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220S || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220 ? new Orientation[]{Orientation.LANDSCAPE, Orientation.PORTRAIT} : new Orientation[]{Orientation.LANDSCAPE};
            }
            if(this.orientationRange != null && (Arrays.deepEquals(this.orientationRange, arr_settingsDefinitions$Orientation))) {
                return;
            }
            this.orientationRange = arr_settingsDefinitions$Orientation;
            OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
            if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
                dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$Orientation, this.defaultKey.Bp("CameraOrientationRange"));
            }
        }
    }

    private void updateCameraPanoOriginalImagesFormatRange() {
    }

    private void updateCameraPhotoAspectRatioRange() {
    }

    private void updateCameraPhotoFileFormatRange() {
    }

    private void updateCameraVideoCompressionStandardRange() {
    }

    private void updateCameraVideoStandardRange() {
    }

    private void updateCameraWhiteBalanceCustomColorTemperatureRange() {
    }

    private void updateCameraWhiteBalancePresentRange() {
        WhiteBalancePreset[] arr_settingsDefinitions$WhiteBalancePreset;
        if(DJIComponentManager.getInstance().acg()) {
            CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
            if(settingsDefinitions$CameraType0 == null) {
                return;
            }
            if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC220S || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1102) {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[]{WhiteBalancePreset.AUTO, WhiteBalancePreset.SUNNY, WhiteBalancePreset.CLOUDY, WhiteBalancePreset.INDOOR_INCANDESCENT, WhiteBalancePreset.INDOOR_FLUORESCENT, WhiteBalancePreset.CUSTOM};
            }
            else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeTau336 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeTau640 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC2403 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeTP1810) {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[0];
            }
            else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD600 || settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[]{WhiteBalancePreset.AUTO, WhiteBalancePreset.SUNNY, WhiteBalancePreset.CLOUDY, WhiteBalancePreset.INDOOR_INCANDESCENT};
            }
            else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC6540) {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[]{WhiteBalancePreset.PRESET_NEUTRAL, WhiteBalancePreset.AUTO, WhiteBalancePreset.SUNNY, WhiteBalancePreset.CLOUDY, WhiteBalancePreset.INDOOR_INCANDESCENT, WhiteBalancePreset.INDOOR_FLUORESCENT, WhiteBalancePreset.CUSTOM};
            }
            else if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610DualLight && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610TripleLight) {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[]{WhiteBalancePreset.AUTO, WhiteBalancePreset.SUNNY, WhiteBalancePreset.CLOUDY, WhiteBalancePreset.INDOOR_INCANDESCENT, WhiteBalancePreset.INDOOR_FLUORESCENT, WhiteBalancePreset.CUSTOM};
            }
            else {
                arr_settingsDefinitions$WhiteBalancePreset = new WhiteBalancePreset[]{WhiteBalancePreset.PRESET_NEUTRAL, WhiteBalancePreset.AUTO, WhiteBalancePreset.SUNNY, WhiteBalancePreset.CLOUDY, WhiteBalancePreset.INDOOR_INCANDESCENT, WhiteBalancePreset.INDOOR_FLUORESCENT, WhiteBalancePreset.CUSTOM};
            }
            if(this.whiteBalancePresentRange != null && (Arrays.deepEquals(this.whiteBalancePresentRange, arr_settingsDefinitions$WhiteBalancePreset))) {
                return;
            }
            this.whiteBalancePresentRange = arr_settingsDefinitions$WhiteBalancePreset;
            OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
            if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
                dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$WhiteBalancePreset, this.defaultKey.Bp("WhiteBalancePresentRange"));
            }
        }
    }

    private void updateDualCameraDisplayModeRange() {
    }

    private void updateExposureCompensationRange() {
    }

    private void updateExposureModeRange() {
        ExposureMode[] arr_settingsDefinitions$ExposureMode = CameraParamRangeManager.getExposureModeRange(this.defaultKey.getIndex());
        if(arr_settingsDefinitions$ExposureMode == null) {
            return;
        }
        if(this.exposureModeRange != null && (Arrays.deepEquals(this.exposureModeRange, arr_settingsDefinitions$ExposureMode))) {
            return;
        }
        this.exposureModeRange = arr_settingsDefinitions$ExposureMode;
        OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
        if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
            dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ExposureMode, this.defaultKey.Bp("ExposureModeRange"));
        }
    }

    private void updateFlatCameraModeRange() {
        FlatCameraMode[] arr_settingsDefinitions$FlatCameraMode = CameraParamRangeManager.getFlatCameraMode(this.defaultKey.getIndex());
        if(arr_settingsDefinitions$FlatCameraMode == null) {
            return;
        }
        if(this.flatCameraModeRange != null && (Arrays.deepEquals(this.flatCameraModeRange, arr_settingsDefinitions$FlatCameraMode))) {
            return;
        }
        this.flatCameraModeRange = arr_settingsDefinitions$FlatCameraMode;
        OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
        if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
            dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$FlatCameraMode, this.defaultKey.Bp("FlatCameraModeRange "));
        }
    }

    private void updateFlatCameraModeSubRange() {
    }

    private void updateFlatPhotoModeRange() {
    }

    private void updateSSDVideoLookRange() {
    }

    private void updateSSDVideoResolutionAndFrameRateRange() {
    }

    private void updateSSDVideoResolutionRange() {
    }

    private void updateShootPhotoModeChildRange() {
    }

    private void updateShootPhotoModeRange() {
        ShootPhotoMode[] arr_settingsDefinitions$ShootPhotoMode;
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
        if(settingsDefinitions$CameraType0 == null) {
            return;
        }
        if((CameraUtils.isGDCamera(settingsDefinitions$CameraType0)) || settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.INTERVAL};
        }
        else if((CameraUtils.isXTCamera(settingsDefinitions$CameraType0)) || productType0 == ProductType.PomatoRTK || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeTP1810 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.INTERVAL};
        }
        else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC1705) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.INTERVAL};
        }
        else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE};
        }
        else if(settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC2403) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.INTERVAL, ShootPhotoMode.PANORAMA};
        }
        else if(!CameraParamRangeManager.isProductOrange(productType0)) {
            ProductType productType1 = DJIProductManager.getInstance().dpo();
            if((CommonUtil.isProductM600Series(productType1)) || productType1 == ProductType.A3 || productType1 == ProductType.N3) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
            }
            else if(productType0 == ProductType.KumquatX) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.HDR, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
            }
            else if(productType0 == ProductType.Pomato || productType0 == ProductType.KumquatS || productType0 == ProductType.PomatoSDR || productType0 == ProductType.Potato) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
            }
            else if(productType0 == ProductType.Mammoth || productType0 == ProductType.WM230) {
                arr_settingsDefinitions$ShootPhotoMode = this.isTripodMode() ? new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL} : new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL, ShootPhotoMode.SHALLOW_FOCUS, ShootPhotoMode.PANORAMA};
            }
            else if(productType0 != ProductType.WM240 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC245_IMX477) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.HDR, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
            }
            else if((this.isTripodMode()) || (this.isInTapFlyMode()) || (this.isInPoiMode())) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL, ShootPhotoMode.EHDR, ShootPhotoMode.HYPER_LIGHT};
            }
            else if(CameraParamRangeManager.getTrackingMode(this.defaultKey.getIndex())) {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE};
            }
            else {
                arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL, ShootPhotoMode.EHDR, ShootPhotoMode.HYPER_LIGHT, ShootPhotoMode.PANORAMA};
            }
        }
        else if(ProductType.OrangeCV600 == productType0) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.HDR, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
        }
        else if(DJICameraSupportUtil.Wwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType.find(settingsDefinitions$CameraType0.value()))) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL, ShootPhotoMode.RAW_BURST};
        }
        else if(CameraType.DJICameraTypeFC6510 == settingsDefinitions$CameraType0) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
        }
        else if(!CameraUtils.supportCameraManualFocus(settingsDefinitions$CameraType0) && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6540 && DataCameraGetPushStateInfo.getInstance().getVerstion(this.getExpectedSenderIdByIndex()) >= 1) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.HDR, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
        }
        else {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE, ShootPhotoMode.BURST, ShootPhotoMode.AEB, ShootPhotoMode.INTERVAL};
        }
        if(this.isNeedSyncCameraMode()) {
            arr_settingsDefinitions$ShootPhotoMode = new ShootPhotoMode[]{ShootPhotoMode.SINGLE};
        }
        if(this.shootPhotoModeRange != null && (Arrays.deepEquals(this.shootPhotoModeRange, arr_settingsDefinitions$ShootPhotoMode))) {
            return;
        }
        this.shootPhotoModeRange = arr_settingsDefinitions$ShootPhotoMode;
        OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0 = this.onValueChangeListener;
        if(dJISDKCacheHWAbstraction$OnValueChangeListener0 != null) {
            dJISDKCacheHWAbstraction$OnValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ShootPhotoMode, this.defaultKey.Bp("ShootPhotoModeRange"));
        }
    }

    private void updateShutterSpeedRange() {
    }

    private void updateThermalPaletteRange() {
    }

    private void updateVideoFileFormatRange() {
    }

    class dji.common.camera.CameraParamRangeManager.28 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraColor;
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$VideoFrameRate;
        static final int[] $SwitchMap$dji$internal$camera$SSDRawMode;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;

        static {
        }
    }

}

