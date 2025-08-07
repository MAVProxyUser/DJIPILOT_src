package dji.sdksharedlib.hardware.module.camera.capability;

import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.LensType;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.Arrays;

public class ISORangeModule extends BaseCameraModule {
    private static final String TAG;
    private ISO[] mgD;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISORangeModule iSORangeModule0) {
        iSORangeModule0.dWy();
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.addListenersForISORange(new DJISDKCacheKey[]{this.AY("LensType"), this.AY("ISOCapability")});
    }

    private void addListenersForISORange(DJISDKCacheKey[] arr_dJISDKCacheKey) {
        this.addListener(new DJIParamAccessListener() {
            final ISORangeModule mgE;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }, arr_dJISDKCacheKey);
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dSh() {
    }

    private ISO[] dWA() {
    }

    private static ISO[] dWB() {
    }

    private ISO[] dWC() {
    }

    private void dWy() {
        ISO[] arr_settingsDefinitions$ISO = this.dWz();
        if(arr_settingsDefinitions$ISO == null) {
            return;
        }
        if(this.mgD != null && (Arrays.deepEquals(this.mgD, arr_settingsDefinitions$ISO))) {
            return;
        }
        this.mgD = arr_settingsDefinitions$ISO;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ISO, this.AY("ISORange"));
    }

    private ISO[] dWz() {
    }

    private static ArrayList getCameraISOList(int v, int v1) {
        ArrayList arrayList0 = new ArrayList();
        ISO[] arr_settingsDefinitions$ISO = ISO.values();
        for(int v2 = 0; v2 < arr_settingsDefinitions$ISO.length; ++v2) {
            ISO settingsDefinitions$ISO0 = arr_settingsDefinitions$ISO[v2];
            if(settingsDefinitions$ISO0.value() >= v && settingsDefinitions$ISO0.value() <= v1) {
                arrayList0.add(settingsDefinitions$ISO0);
            }
        }
        return arrayList0;
    }

    class dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$CameraType;
        static final int[] mgB;

        static {
            dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.mgB = new int[LensType.values().length];
            try {
                dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.mgB[LensType.ZOOM.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType = new int[CameraType.values().length];
            try {
                dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610DualLight.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeGD610TripleLight.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule.2.$SwitchMap$dji$common$camera$SettingsDefinitions$CameraType[CameraType.DJICameraTypeWM247.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

