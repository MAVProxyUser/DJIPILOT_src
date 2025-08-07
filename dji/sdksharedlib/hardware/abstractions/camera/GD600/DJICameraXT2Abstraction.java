package dji.sdksharedlib.hardware.abstractions.camera.GD600;

import android.graphics.Point;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraGetting;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJICameraXT2Abstraction extends DJICameraGD600Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void QQOOOOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.1 implements DJIDataCallBack {
            final DataBaseCameraGetting lRX;
            final DJICameraXT2Abstraction lTd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.1(DJICameraXT2Abstraction dJICameraXT2Abstraction0, DataBaseCameraGetting dataBaseCameraGetting0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.5 implements DJIDataCallBack {
            final DJICameraXT2Abstraction lTd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.5(DJICameraXT2Abstraction dJICameraXT2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXT2Abstraction dJICameraXT2Abstraction0, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.2 implements DJIDataCallBack {
            final DJICameraXT2Abstraction lTd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.2(DJICameraXT2Abstraction dJICameraXT2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.3 implements DJIDataCallBack {
            final DJICameraXT2Abstraction lTd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXT2Abstraction.this = dJICameraXT2Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.4 implements DJIDataCallBack {
            final DJICameraXT2Abstraction lTd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction.4(DJICameraXT2Abstraction dJICameraXT2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dSX() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dTb() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTw() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTx() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isOpticalZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isTapZoomSupported() {
    }
}

