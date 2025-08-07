package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.Arrays;

public class CameraModeRangeModule extends BaseCameraModule {
    private static final String TAG;
    private CameraMode[] cameraModeRange;
    private int[][] shootPhotoModeChildRange;
    private ShootPhotoMode[] shootPhotoModeRange;

    static {
        CameraModeRangeModule.TAG = "CameraModeRangeModule";
    }

    public CameraModeRangeModule() {
        this.shootPhotoModeChildRange = (int[][])0;
    }

    public static int[] Wwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraModeRangeModule cameraModeRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraModeRangeModule cameraModeRangeModule0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraModeRangeModule cameraModeRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void addListenersForCameraModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.CameraModeRangeModule.1 implements DJIParamAccessListener {
            final CameraModeRangeModule mgz;

            dji.sdksharedlib.hardware.module.camera.capability.CameraModeRangeModule.1(CameraModeRangeModule cameraModeRangeModule0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private void addListenersForShootPhotoModeRange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            final CameraModeRangeModule mgz;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    private boolean areDifferent2Degrees(int[][] arr2_v, int[][] arr2_v1) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
        super.dSh();
        this.updateCameraModeRange();
        this.updateShootPhotoModeRange();
        this.updateShootPhotoModeChildRange();
    }

    private CameraMode[] dWr() {
    }

    private ShootPhotoMode[] dWs() {
    }

    private static int[] getAEBList(CameraType settingsDefinitions$CameraType0) {
    }

    private int[] getBurstList(CameraType settingsDefinitions$CameraType0) {
    }

    private int[] getPanoramaModeRangeList(CameraType settingsDefinitions$CameraType0) {
    }

    private boolean isDifferent(int[] arr_v, int[] arr_v1) {
    }

    private void updateCameraModeRange() {
    }

    private void updateShootPhotoModeChildRange() {
    }

    private void updateShootPhotoModeRange() {
        ShootPhotoMode[] arr_settingsDefinitions$ShootPhotoMode = this.dWs();
        if(arr_settingsDefinitions$ShootPhotoMode == null) {
            return;
        }
        if(this.shootPhotoModeRange != null && (Arrays.deepEquals(this.shootPhotoModeRange, arr_settingsDefinitions$ShootPhotoMode))) {
            return;
        }
        this.shootPhotoModeRange = arr_settingsDefinitions$ShootPhotoMode;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ShootPhotoMode, this.AY("ShootPhotoModeRange"));
    }

    class dji.sdksharedlib.hardware.module.camera.capability.CameraModeRangeModule.3 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
        }
    }

}

