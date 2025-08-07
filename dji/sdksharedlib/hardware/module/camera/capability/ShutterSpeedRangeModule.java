package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.LinkedList;

public class ShutterSpeedRangeModule extends BaseCameraModule {
    private static final String TAG;
    private ShutterSpeed[] shutterSpeedRange;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeedRangeModule shutterSpeedRangeModule0) {
        shutterSpeedRangeModule0.updateShutterSpeedRange();
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void addListenersForShutterSpeedRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.ShutterSpeedRangeModule.1 implements DJIParamAccessListener {
            final ShutterSpeedRangeModule mgK;

            dji.sdksharedlib.hardware.module.camera.capability.ShutterSpeedRangeModule.1(ShutterSpeedRangeModule shutterSpeedRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private ShutterSpeed[] dWP() {
    }

    private ExposureMode dWQ() {
    }

    private FlatCameraMode dWR() {
        return (FlatCameraMode)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(this.componentIndex, "FlatCameraMode"));
    }

    private ResolutionAndFrameRate dWS() {
    }

    private ShutterSpeed[] dWT() {
    }

    private static ShutterSpeed[] defaultAircraftRange() {
        return new ShutterSpeed[]{ShutterSpeed.SHUTTER_SPEED_1_8000, ShutterSpeed.SHUTTER_SPEED_1_6400, ShutterSpeed.SHUTTER_SPEED_1_5000, ShutterSpeed.SHUTTER_SPEED_1_4000, ShutterSpeed.SHUTTER_SPEED_1_3200, ShutterSpeed.SHUTTER_SPEED_1_2500, ShutterSpeed.SHUTTER_SPEED_1_2000, ShutterSpeed.SHUTTER_SPEED_1_1600, ShutterSpeed.SHUTTER_SPEED_1_1250, ShutterSpeed.SHUTTER_SPEED_1_1000, ShutterSpeed.SHUTTER_SPEED_1_800, ShutterSpeed.SHUTTER_SPEED_1_640, ShutterSpeed.SHUTTER_SPEED_1_500, ShutterSpeed.SHUTTER_SPEED_1_400, ShutterSpeed.SHUTTER_SPEED_1_320, ShutterSpeed.SHUTTER_SPEED_1_240, ShutterSpeed.SHUTTER_SPEED_1_200, ShutterSpeed.SHUTTER_SPEED_1_160, ShutterSpeed.SHUTTER_SPEED_1_120, ShutterSpeed.SHUTTER_SPEED_1_100, ShutterSpeed.SHUTTER_SPEED_1_80, ShutterSpeed.SHUTTER_SPEED_1_60, ShutterSpeed.SHUTTER_SPEED_1_50, ShutterSpeed.SHUTTER_SPEED_1_40, ShutterSpeed.SHUTTER_SPEED_1_30, ShutterSpeed.SHUTTER_SPEED_1_25, ShutterSpeed.SHUTTER_SPEED_1_20, ShutterSpeed.SHUTTER_SPEED_1_15, ShutterSpeed.SHUTTER_SPEED_1_12_DOT_5, ShutterSpeed.SHUTTER_SPEED_1_10, ShutterSpeed.SHUTTER_SPEED_1_8, ShutterSpeed.SHUTTER_SPEED_1_6_DOT_25, ShutterSpeed.SHUTTER_SPEED_1_5, ShutterSpeed.SHUTTER_SPEED_1_4, ShutterSpeed.SHUTTER_SPEED_1_3, ShutterSpeed.SHUTTER_SPEED_1_2_DOT_5, ShutterSpeed.SHUTTER_SPEED_1_2, ShutterSpeed.SHUTTER_SPEED_1_1_DOT_67, ShutterSpeed.SHUTTER_SPEED_1_1_DOT_25, ShutterSpeed.SHUTTER_SPEED_1, ShutterSpeed.SHUTTER_SPEED_1_DOT_3, ShutterSpeed.SHUTTER_SPEED_1_DOT_6, ShutterSpeed.SHUTTER_SPEED_2, ShutterSpeed.SHUTTER_SPEED_2_DOT_5, ShutterSpeed.SHUTTER_SPEED_3, ShutterSpeed.SHUTTER_SPEED_3_DOT_2, ShutterSpeed.SHUTTER_SPEED_4, ShutterSpeed.SHUTTER_SPEED_5, ShutterSpeed.SHUTTER_SPEED_6, ShutterSpeed.SHUTTER_SPEED_7, ShutterSpeed.SHUTTER_SPEED_8};
    }

    private static LinkedList pruneByVideoFrameRate(ShutterSpeed[] arr_settingsDefinitions$ShutterSpeed, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private void updateShutterSpeedRange() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.ShutterSpeedRangeModule.2 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$VideoFrameRate;
        static final int[] mgB;

        static {
        }
    }

}

