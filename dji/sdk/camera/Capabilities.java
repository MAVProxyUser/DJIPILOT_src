package dji.sdk.camera;

import dji.common.camera.CameraParamRangeManager;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.Arrays;

public class Capabilities implements DJIParamAccessListener {
    class CameraApertureRange {
        public Aperture[] rangeList;

        public CameraApertureRange(Capabilities capabilities0) {
        }

        private void updateValue() {
            Aperture[] arr_settingsDefinitions$Aperture = CameraParamRangeManager.getApertureRange(Capabilities.this.cameraComponentIndex);
            if(Arrays.deepEquals(arr_settingsDefinitions$Aperture, this.rangeList)) {
                return;
            }
            this.rangeList = arr_settingsDefinitions$Aperture;
            if(Capabilities.this.djiCameraParametersListeners != null && Capabilities.this.djiCameraParametersListeners.size() > 0) {
                CallbackThreadMgr.post(new Runnable() {
                    @Override
                    public void run() {
                    }
                });
            }
        }
    }

    class CameraExposureCompensationRange {
        public ExposureCompensation[] rangeList;

        public CameraExposureCompensationRange(Capabilities capabilities0) {
        }

        static void access$100(CameraExposureCompensationRange capabilities$CameraExposureCompensationRange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraExposureCompensationRange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraExposureCompensationRange.1(CameraExposureCompensationRange capabilities$CameraExposureCompensationRange0) {
                }

                @Override
                public void run() {
                    for(Object object0: Capabilities.this.djiCameraParametersListeners) {
                        ((DJICameraParametersListener)object0).onCameraExposureCompensationRangeChange(CameraExposureCompensationRange.this.rangeList);
                    }
                }
            }

        }
    }

    class CameraExposureModeRange {
        public ExposureMode[] rangeList;

        public CameraExposureModeRange() {
            this.updateValue();
        }

        static void access$200(CameraExposureModeRange capabilities$CameraExposureModeRange0) {
            capabilities$CameraExposureModeRange0.updateValue();
        }

        private void updateValue() {
            ExposureMode[] arr_settingsDefinitions$ExposureMode = CameraParamRangeManager.getExposureModeRange(Capabilities.this.cameraComponentIndex);
            if(Arrays.deepEquals(arr_settingsDefinitions$ExposureMode, this.rangeList)) {
                return;
            }
            this.rangeList = arr_settingsDefinitions$ExposureMode;
            if(Capabilities.this.djiCameraParametersListeners != null && Capabilities.this.djiCameraParametersListeners.size() > 0) {
                CallbackThreadMgr.post(new Runnable() {
                    @Override
                    public void run() {
                        for(Object object0: Capabilities.this.djiCameraParametersListeners) {
                            ((DJICameraParametersListener)object0).onCameraExposureModeRangeChange(CameraExposureModeRange.this.rangeList);
                        }
                    }
                });
            }
        }
    }

    class CameraISORange {
        public ISO[] rangeList;

        public CameraISORange(Capabilities capabilities0) {
        }

        static void access$000(CameraISORange capabilities$CameraISORange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraISORange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraISORange.1(CameraISORange capabilities$CameraISORange0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    class CameraModeRange {
        public CameraMode[] rangeList;

        public CameraModeRange() {
            this.updateValue();
        }

        static void access$400(CameraModeRange capabilities$CameraModeRange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraModeRange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraModeRange.1(CameraModeRange capabilities$CameraModeRange0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    class CameraSSDVideoResolutionRange {
        public VideoResolution[] rangeList;

        public CameraSSDVideoResolutionRange(Capabilities capabilities0) {
        }

        static void access$700(CameraSSDVideoResolutionRange capabilities$CameraSSDVideoResolutionRange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraSSDVideoResolutionRange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraSSDVideoResolutionRange.1(CameraSSDVideoResolutionRange capabilities$CameraSSDVideoResolutionRange0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    class CameraShutterSpeedRange {
        public ShutterSpeed[] rangeList;

        public CameraShutterSpeedRange(Capabilities capabilities0) {
        }

        static void access$300(CameraShutterSpeedRange capabilities$CameraShutterSpeedRange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraShutterSpeedRange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraShutterSpeedRange.1(CameraShutterSpeedRange capabilities$CameraShutterSpeedRange0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    class CameraVideoResolutionAndFrameRateRange {
        public ResolutionAndFrameRate[] rangeList;

        public CameraVideoResolutionAndFrameRateRange(Capabilities capabilities0) {
        }

        static void access$500(CameraVideoResolutionAndFrameRateRange capabilities$CameraVideoResolutionAndFrameRateRange0) {
        }

        private void updateValue() {

            class dji.sdk.camera.Capabilities.CameraVideoResolutionAndFrameRateRange.1 implements Runnable {
                dji.sdk.camera.Capabilities.CameraVideoResolutionAndFrameRateRange.1(CameraVideoResolutionAndFrameRateRange capabilities$CameraVideoResolutionAndFrameRateRange0) {
                }

                @Override
                public void run() {
                    for(Object object0: Capabilities.this.djiCameraParametersListeners) {
                        ((DJICameraParametersListener)object0).onCameraVideoResolutionAndFrameRateRangeChange(CameraVideoResolutionAndFrameRateRange.this.rangeList);
                    }
                }
            }

        }
    }

    public interface DJICameraParametersListener {
        void onCameraApertureRangeChange(Aperture[] arg1);

        void onCameraExposureCompensationRangeChange(ExposureCompensation[] arg1);

        void onCameraExposureModeRangeChange(ExposureMode[] arg1);

        void onCameraISORangeChange(ISO[] arg1);

        void onCameraModeRangeChange(CameraMode[] arg1);

        void onCameraSSDRawVideoResolutionRangeChange(VideoResolution[] arg1);

        void onCameraShutterSpeedRangeChange(ShutterSpeed[] arg1);

        void onCameraVideoResolutionAndFrameRateRangeChange(ResolutionAndFrameRate[] arg1);

        void onFlatCameraModeRangeChange(FlatCameraMode[] arg1);
    }

    class MultispectralExposureCompensationRange {
        private ExposureCompensation[] rangeList;

        MultispectralExposureCompensationRange(Capabilities capabilities0) {
        }

        static void access$900(MultispectralExposureCompensationRange capabilities$MultispectralExposureCompensationRange0) {
        }

        private void updateValue() {
        }
    }

    public interface MultispectralExposureCompensationRangeCallback {
        void onRangeChange(ExposureCompensation[] arg1);
    }

    class MultispectralShutterSpeedRange {
        private ShutterSpeed[] rangeList;

        MultispectralShutterSpeedRange() {
            this.updateValue();
        }

        static void access$800(MultispectralShutterSpeedRange capabilities$MultispectralShutterSpeedRange0) {
        }

        private void updateValue() {
        }
    }

    public interface MultispectralShutterSpeedRangeCallback {
        void onRangeChange(ShutterSpeed[] arg1);
    }

    private CameraApertureRange cameraApertureRange;
    private int cameraComponentIndex;
    private CameraExposureCompensationRange cameraExposureCompensationRange;
    private CameraExposureModeRange cameraExposureModeRange;
    private CameraISORange cameraISORange;
    private CameraModeRange cameraModeRange;
    private CameraSSDVideoResolutionRange cameraSSDVideoResolutionRange;
    private CameraShutterSpeedRange cameraShutterSpeedRange;
    private CameraVideoResolutionAndFrameRateRange cameraVideoResolutionAndFrameRateRange;
    private ArrayList djiCameraParametersListeners;
    private MultispectralExposureCompensationRange multispectralExposureCompensationRange;
    private MultispectralExposureCompensationRangeCallback multispectralExposureCompensationRangeCallback;
    private MultispectralShutterSpeedRange multispectralShutterSpeedRange;
    private MultispectralShutterSpeedRangeCallback multispectralShutterSpeedRangeCallback;

    public Capabilities(int v) {
    }

    public FlatCameraMode[] FlatCameraModeRange() {
    }

    public ISO[] ISORange() {
    }

    public VideoResolution[] SSDVideoResolutionRange() {
    }

    static MultispectralShutterSpeedRangeCallback access$1200(Capabilities capabilities0) {
    }

    static MultispectralExposureCompensationRangeCallback access$1300(Capabilities capabilities0) {
    }

    public void addDJICameraParametersListener(DJICameraParametersListener capabilities$DJICameraParametersListener0) {
    }

    public Aperture[] apertureRange() {
    }

    public void destroy() {
    }

    public ExposureCompensation[] exposureCompensationRange() {
    }

    public ExposureMode[] exposureModeRange() {
    }

    public void lambda$updateFlatCameraModeRange$0$Capabilities() {
    }

    public CameraMode[] modeRange() {
        return this.cameraModeRange.rangeList;
    }

    public ExposureCompensation[] multispectralExposureCompensationRange() {
        return (ExposureCompensation[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.cameraComponentIndex, "MultispectralExposureCompensationRange");
    }

    public ShutterSpeed[] multispectralShutterSpeedRange() {
        return (ShutterSpeed[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.cameraComponentIndex, "MultispectralShutterSpeedRange");
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
            if("ISORange".equals(dJISDKCacheKey0.dXy())) {
                CameraISORange.access$000(this.cameraISORange);
                return;
            }
            if("ExposureCompensationRange".equals(dJISDKCacheKey0.dXy())) {
                CameraExposureCompensationRange.access$100(this.cameraExposureCompensationRange);
                return;
            }
            if("ExposureModeRange".equals(dJISDKCacheKey0.dXy())) {
                CameraExposureModeRange.access$200(this.cameraExposureModeRange);
                return;
            }
            if("ShutterSpeedRange".equals(dJISDKCacheKey0.dXy())) {
                CameraShutterSpeedRange.access$300(this.cameraShutterSpeedRange);
                return;
            }
            if("CameraModeRange".equals(dJISDKCacheKey0.dXy())) {
                CameraModeRange.access$400(this.cameraModeRange);
                return;
            }
            if("FlatCameraModeRange ".equals(dJISDKCacheKey0.dXy())) {
                this.updateFlatCameraModeRange();
                return;
            }
            if("VideoResolutionFrameRateRange".equals(dJISDKCacheKey0.dXy())) {
                CameraVideoResolutionAndFrameRateRange.access$500(this.cameraVideoResolutionAndFrameRateRange);
                return;
            }
            if("ApertureRange".equals(dJISDKCacheKey0.dXy())) {
                this.cameraApertureRange.updateValue();
                return;
            }
            if("SSDVideoResolutionRange".equals(dJISDKCacheKey0.dXy())) {
                CameraSSDVideoResolutionRange.access$700(this.cameraSSDVideoResolutionRange);
                return;
            }
            if("MultispectralShutterSpeedRange".equals(dJISDKCacheKey0.dXy())) {
                MultispectralShutterSpeedRange.access$800(this.multispectralShutterSpeedRange);
                return;
            }
            if("MultispectralExposureCompensationRange".equals(dJISDKCacheKey0.dXy())) {
                MultispectralExposureCompensationRange.access$900(this.multispectralExposureCompensationRange);
            }
        }
    }

    public void removeAllListener() {
    }

    public void removeListener(DJICameraParametersListener capabilities$DJICameraParametersListener0) {
        for(Object object0: this.djiCameraParametersListeners) {
            DJICameraParametersListener capabilities$DJICameraParametersListener1 = (DJICameraParametersListener)object0;
            if(capabilities$DJICameraParametersListener0 != capabilities$DJICameraParametersListener1) {
                continue;
            }
            this.djiCameraParametersListeners.remove(capabilities$DJICameraParametersListener1);
            return;
        }
    }

    public void setCameraComponentIndex(int v) {
    }

    public void setMultispectralExposureCompensationRangeCallback(MultispectralExposureCompensationRangeCallback capabilities$MultispectralExposureCompensationRangeCallback0) {
    }

    public void setMultispectralShutterSpeedRangeCallback(MultispectralShutterSpeedRangeCallback capabilities$MultispectralShutterSpeedRangeCallback0) {
    }

    public ShutterSpeed[] shutterSpeedRange() {
    }

    public ThermalPalette[] thermalPaletteRange() {
    }

    private void updateFlatCameraModeRange() {
    }

    public ResolutionAndFrameRate[] videoResolutionAndFrameRateRange() {
        return this.cameraVideoResolutionAndFrameRateRange.rangeList;
    }
}

