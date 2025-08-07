package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

import dji.common.camera.SettingsDefinitions.FocusMode;
import dji.common.camera.SettingsDefinitions.Orientation;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmd;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class DJICameraFoldingDroneXAbstraction extends DJICameraFoldingDroneSAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public void Llllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.2 implements DJIDataCallBack {
            final DJICameraFoldingDroneXAbstraction lSC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.2(DJICameraFoldingDroneXAbstraction dJICameraFoldingDroneXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.3 implements DJIDataCallBack {
            final DJICameraFoldingDroneXAbstraction lSC;
            final FocusMode lSD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.3(DJICameraFoldingDroneXAbstraction dJICameraFoldingDroneXAbstraction0, FocusMode settingsDefinitions$FocusMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lSD == FocusMode.AFC) {
                    new DataBaseCameraSetting().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdIdType.SetMetering).Ja(3).start(new DJIDataCallBack() {
                        final dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.3 lSE;

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onFailure(Ccode ccode0) {
                        }

                        @Override  // dji.midware.interfaces.DJIDataCallBack
                        public void onSuccess(Object object0) {
                        }
                    });
                    return;
                }
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Orientation settingsDefinitions$Orientation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.1 implements DJIDataCallBack {
            final DJICameraFoldingDroneXAbstraction lSC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.1(DJICameraFoldingDroneXAbstraction dJICameraFoldingDroneXAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    @Setter("ShootPhotoMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, dJISDKCacheHWAbstraction$InnerCallback0)) {
            return;
        }
        ShootPhotoMode settingsDefinitions$ShootPhotoMode1 = (ShootPhotoMode)CacheHelper.AC("ShootPhotoMode");
        if(settingsDefinitions$ShootPhotoMode1 != null && settingsDefinitions$ShootPhotoMode1 == ShootPhotoMode.PANORAMA) {
            new DataEyeSetPseudoCameraControl().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PseudoCameraCmd.PSEUDO_CAMERA_CMD_RELEASE).start(null);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public boolean byF() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTc() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTj() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTk() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public boolean dTp() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction.4 {
        static final int[] lSF;

        static {
        }
    }

}

