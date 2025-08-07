package dji.sdksharedlib.hardware.abstractions.camera.phantom;

import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetCalibrationControl;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraParamsOption;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJICameraPhantom4RTKAbstraction extends DJICameraPhantom4PAbstraction {
    private static final String lTr;

    public void Uuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction.2 implements DJIDataCallBack {
            final DJICameraPhantom4RTKAbstraction lTt;
            final DataCameraParamsOption lTu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction.2(DJICameraPhantom4RTKAbstraction dJICameraPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraParamsOption dataCameraParamsOption0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Uuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction.1 implements DJIDataCallBack {
            final DataCameraGetCalibrationControl lTs;
            final DJICameraPhantom4RTKAbstraction lTt;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4RTKAbstraction.1(DJICameraPhantom4RTKAbstraction dJICameraPhantom4RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetCalibrationControl dataCameraGetCalibrationControl0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Boolean boolean0 = Boolean.valueOf(this.lTs.isDeWarpCalibrationEnabled());
                CallbackUtils.onSuccess(this.val$callback, boolean0);
            }
        }

    }

    public void Wwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4PAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTn() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4PAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dj(int v, int v1) {
        PhotoFileFormat[] arr_settingsDefinitions$PhotoFileFormat = PhotoFileFormat.values();
        return arr_settingsDefinitions$PhotoFileFormat[DataCameraGetPushShotParams.getInstance().getImageFormat(this.getExpectedSenderIdByIndex())] != PhotoFileFormat.JPEG || v >= 3;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.phantom.DJICameraPhantom4PAbstraction
    public String getDisplayName() {
    }
}

