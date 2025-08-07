package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class StreamSourceRangeModule extends BaseCameraModule {
    private static final String TAG;
    private CameraVideoStreamSource[] mgL;

    static {
        StreamSourceRangeModule.TAG = "StreamSourceRangeModule";
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey[] arr_dJISDKCacheKey) {

        class dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.1 implements DJIParamAccessListener {
            final StreamSourceRangeModule mgM;

            dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.1() {
                StreamSourceRangeModule.this = streamSourceRangeModule0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                StreamSourceRangeModule.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamSourceRangeModule.this);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StreamSourceRangeModule streamSourceRangeModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private void dWU() {
    }

    private CameraVideoStreamSource[] dWV() {
    }

    class dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.2 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;

        static {
            dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType = new int[CameraType.values().length];
            try {
                dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610DualLight.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610TripleLight.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

