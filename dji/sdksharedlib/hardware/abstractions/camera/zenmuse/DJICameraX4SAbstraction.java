package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJICameraX4SAbstraction extends DJICameraInspire2Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX4SAbstraction.1 implements DJIDataCallBack {
            final DJICameraX4SAbstraction lTF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX4SAbstraction.1(DJICameraX4SAbstraction dJICameraX4SAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSW() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
        return "Zenmuse X4S";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMechanicalShutterSupported() {
    }
}

