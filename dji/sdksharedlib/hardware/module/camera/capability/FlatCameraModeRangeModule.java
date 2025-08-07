package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.CameraUtils;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FlatCameraModeRangeModule extends BaseCameraModule {
    private static final String TAG;
    private DJISDKCacheKey defaultKey;
    private int[][] flatCameraModeChildRange;
    private FlatCameraMode[] flatCameraModeRange;
    private FlatCameraMode[] flatPhotoModeRange;
    private static Integer maxFlatCameraModeChildRange;

    static {
        FlatCameraModeRangeModule.TAG = FlatCameraModeRangeModule.class.getSimpleName();
        FlatCameraModeRangeModule.maxFlatCameraModeChildRange = null;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
        flatCameraModeRangeModule0.updateFlatCameraModeRange();
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void addListenersForFlatCameraModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.1 implements DJIParamAccessListener {
            final FlatCameraModeRangeModule mgC;

            dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.1(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                FlatCameraModeRangeModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mgC);
            }
        }

    }

    private void addListenersForFlatPhotoModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.2 implements DJIParamAccessListener {
            final FlatCameraModeRangeModule mgC;

            dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.2(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForShootPhotoModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.3 implements DJIParamAccessListener {
            final FlatCameraModeRangeModule mgC;

            dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.3(FlatCameraModeRangeModule flatCameraModeRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private boolean areDifferent2Degrees(int[][] arr2_v, int[][] arr2_v1) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private FlatCameraMode[] dWw() {
    }

    private FlatCameraMode[] dWx() {
    }

    public static int[] getAEBList(CameraType settingsDefinitions$CameraType0) {
    }

    private int[] getBurstList(CameraType settingsDefinitions$CameraType0) {
    }

    private PhotoFileFormat getImageFormat(int v) {
        return (PhotoFileFormat)FlatCameraModeRangeModule.getKeyAvailableValue(KeyHelper.getCameraKey(v, "PhotoFileFormat"));
    }

    public static int[] getIntervalTimeRange(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, CameraType settingsDefinitions$CameraType0) {
        if(settingsDefinitions$PhotoFileFormat0 == PhotoFileFormat.JPEG) {
            if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC220 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC330X && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC230 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC240_1 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC245_IMX477 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC1102 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6510 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6540 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6520 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC2403 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6310S && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610DualLight && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeGD610TripleLight && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTP1810) {
                if(CameraUtils.isGDCamera(settingsDefinitions$CameraType0)) {
                    return new int[]{2, 3, 4, 7, 10, 15, 20, 30};
                }
                if(settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                    return new int[]{1, 3, 5, 7, 10, 15, 20, 30};
                }
                if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC1705 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC2403 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau640 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau336) {
                    if(DataOsdGetPushCommon.getInstance().getDroneType() != DroneType.PomatoRTK && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC6310) {
                        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336 ? new int[]{2, 3, 5, 7, 10, 15, 20, 30, 60} : new int[]{2, 3, 5, 7, 10, 20, 30};
                    }
                    return new int[]{3, 5, 7, 10, 15, 20, 30, 60};
                }
                return new int[]{2, 3, 5, 7, 10, 15, 20, 30};
            }
            return new int[]{2, 3, 5, 7, 10, 15, 20, 30, 60};
        }
        if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC220 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC330X && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC230) {
            if(CameraType.DJICameraTypeFC6310 == settingsDefinitions$CameraType0) {
                return new int[]{5, 7, 10, 15, 30, 60};
            }
            if(CameraType.DJICameraTypeFC6510 != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC6520 != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC6540 != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC240 != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC245_IMX477 != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC6310S != settingsDefinitions$CameraType0 && CameraType.DJICameraTypeFC240_1 != settingsDefinitions$CameraType0) {
                if(CameraUtils.isGDCamera(settingsDefinitions$CameraType0)) {
                    return new int[]{2, 3, 4, 7, 10, 15, 20, 30};
                }
                if(settingsDefinitions$CameraType0 == CameraType.DJIPayloadCamera) {
                    return new int[]{1, 3, 5, 7, 10, 15, 20, 30};
                }
                if(settingsDefinitions$CameraType0 != CameraType.DJICameraTypeFC1705 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau640 && settingsDefinitions$CameraType0 != CameraType.DJICameraTypeTau336) {
                    return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeTP1810 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610DualLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeGD610TripleLight || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC336 ? new int[]{2, 3, 5, 7, 10, 15, 20, 30, 60} : new int[]{10, 20, 30};
                }
                return new int[]{2, 3, 5, 7, 10, 15, 20, 30};
            }
            return new int[]{5, 7, 10, 15, 20, 30, 60};
        }
        return new int[]{10, 15, 20, 30, 60};
    }

    private static Object getKeyAvailableValue(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private static Integer getMaxRangeValue() {
    }

    private int[] getPanoramaModeRangeList(CameraType settingsDefinitions$CameraType0) {
    }

    private boolean isDifferent(int[] arr_v, int[] arr_v1) {
    }

    private boolean isH1CameraForType(CameraType settingsDefinitions$CameraType0) {
    }

    private boolean isSupportSRPhoto(CameraType settingsDefinitions$CameraType0) {
        return settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC240 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC245_IMX477 || settingsDefinitions$CameraType0 == CameraType.DJICameraTypeFC2403;
    }

    private void updateFlatCameraModeRange() {
    }

    private void updateFlatCameraModeSubRange() {
        Integer integer0 = FlatCameraModeRangeModule.getMaxRangeValue();
        CameraType settingsDefinitions$CameraType0 = CameraUtils.getCameraType(this.defaultKey.getIndex());
        if(integer0 != null && settingsDefinitions$CameraType0 != null) {
            int[][] arr2_v = new int[((int)integer0) + 1][];
            arr2_v[FlatCameraMode.PHOTO_BURST.value()] = this.getBurstList(settingsDefinitions$CameraType0);
            arr2_v[FlatCameraMode.PHOTO_AEB.value()] = FlatCameraModeRangeModule.getAEBList(settingsDefinitions$CameraType0);
            arr2_v[FlatCameraMode.PHOTO_INTERVAL.value()] = FlatCameraModeRangeModule.getIntervalTimeRange(this.getImageFormat(this.defaultKey.getIndex()), settingsDefinitions$CameraType0);
            arr2_v[FlatCameraMode.PHOTO_PANORAMA.value()] = this.getPanoramaModeRangeList(settingsDefinitions$CameraType0);
            if(this.areDifferent2Degrees(this.flatCameraModeChildRange, arr2_v)) {
                this.flatCameraModeChildRange = arr2_v;
                if(this.onValueChangeListener != null) {
                    this.onValueChangeListener.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr2_v, this.defaultKey.Bp("FlatCameraModeChildRange"));
                }
            }
        }
    }

    private void updateFlatPhotoModeRange() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
            dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType = new int[CameraType.values().length];
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeFC220S.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeFC1102.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeFC6310.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeFC336.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeFC6310S.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610DualLight.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule.4.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610TripleLight.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

