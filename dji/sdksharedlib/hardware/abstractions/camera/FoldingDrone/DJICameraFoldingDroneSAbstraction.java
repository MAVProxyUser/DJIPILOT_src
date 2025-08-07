package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

import dji.common.camera.SettingsDefinitions.Orientation;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetCameraRotationMode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetVOutParams;
import dji.midware.data.model.P3.DataCameraSetVOutParams.LCDFormat;
import dji.midware.data.model.P3.DataCameraSetVOutParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction;

public class DJICameraFoldingDroneSAbstraction extends DJICameraBaseAbstraction {
    public void Llllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.2 implements DJIDataCallBack {
            final DJICameraFoldingDroneSAbstraction lSB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.2(DJICameraFoldingDroneSAbstraction dJICameraFoldingDroneSAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Orientation[] arr_settingsDefinitions$Orientation = Orientation.values();
                Orientation settingsDefinitions$Orientation0 = arr_settingsDefinitions$Orientation[DataCameraGetCameraRotationMode.getInstance().getRotationAngleType().value()];
                CallbackUtils.onSuccess(this.val$callback, settingsDefinitions$Orientation0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Sssssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.4 implements DJIDataCallBack {
            final DJICameraFoldingDroneSAbstraction lSB;
            final DataCameraGetVOutParams lSd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.4(DJICameraFoldingDroneSAbstraction dJICameraFoldingDroneSAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetVOutParams dataCameraGetVOutParams0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraFoldingDroneSAbstraction dJICameraFoldingDroneSAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation settingsDefinitions$Orientation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.1 implements DJIDataCallBack {
            final DJICameraFoldingDroneSAbstraction lSB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction.1(DJICameraFoldingDroneSAbstraction dJICameraFoldingDroneSAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    @Setter("StreamQuality")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LCDFormat dataCameraSetVOutParams$LCDFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushStateInfo.getInstance().beInTrackingMode(this.getExpectedSenderIdByIndex())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_SYSTEM_BUSY);
            return;
        }
        ((DataCameraSetVOutParams)new DataCameraSetVOutParams().setReceiverId(this.dTr(), DataCameraSetVOutParams.class)).rC(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraSetVOutParams$LCDFormat0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraFoldingDroneSAbstraction lSB;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTC() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTp() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
        return true;
    }
}

