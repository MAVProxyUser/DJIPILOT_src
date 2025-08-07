package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICameraX5RHandheldAbstraction extends DJICameraX5BaseAbstraction {
    private static String TAG;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5RHandheldAbstraction.1 implements DJIDataCallBack {
            final DJICameraX5RHandheldAbstraction lTL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5RHandheldAbstraction.1(DJICameraX5RHandheldAbstraction dJICameraX5RHandheldAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0) {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(this.AY("VideoResolutionFrameRateRange"));
        if(dJISDKCacheParamValue0 != null && dJISDKCacheParamValue0.getData() != null) {
            ResolutionAndFrameRate[] arr_resolutionAndFrameRate = (ResolutionAndFrameRate[])dJISDKCacheParamValue0.getData();
            for(int v = 0; v < arr_resolutionAndFrameRate.length; ++v) {
                if(arr_resolutionAndFrameRate[v].equals(resolutionAndFrameRate0)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0) && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
            return;
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, new InnerCallback(resolutionAndFrameRate0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraX5RHandheldAbstraction lTL;
            final ResolutionAndFrameRate lTM;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5BaseAbstraction
    public boolean dSZ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraX5BaseAbstraction
    public boolean dTd() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTj() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTk() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
        return "Zenmuse X5R";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isPlaybackSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isSSDSupported() {
    }
}

