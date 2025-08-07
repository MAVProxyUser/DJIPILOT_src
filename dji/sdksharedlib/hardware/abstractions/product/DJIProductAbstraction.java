package dji.sdksharedlib.hardware.abstractions.product;

import dji.common.product.Model;
import dji.internal.version.VersionController.VersionChangeObserver;
import dji.log.DJILog;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.component.radar.DJIRadarDetectHelper;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.P3.DataOsdActiveStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIProductAbstraction extends DJISDKCacheHWAbstraction implements VersionChangeObserver {
    private static final String TAG;
    private DroneType mce;
    private PlatformType mcf;
    private CameraComponentType mcg;

    protected DJISDKCacheKey Bf(String s) {
        return new Builder().Bt("Product").Bv(s).dXB();
    }

    private Model Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    private Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
        switch(dji.sdksharedlib.hardware.abstractions.product.DJIProductAbstraction.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[dJIComponentManager$CameraComponentType0.ordinal()]) {
            case 1: {
                return Model.MAVIC_2_ZOOM;
            }
            case 2: {
                return Model.MAVIC_2_PRO;
            }
            default: {
                return Model.MAVIC_2;
            }
        }
    }

    private Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0, CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        this.der();
        Boolean boolean0 = Boolean.valueOf(true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, KeyHelper.getProductKey("HasFlightControllerBeenActivated"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, KeyHelper.getProductKey("HasCameraBeenActivated"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, KeyHelper.getProductKey("HasOFDMModuleBeenActivated"));
    }

    protected void der() {
        DroneType dataOsdGetPushCommon$DroneType0 = DataOsdGetPushCommon.getInstance().getDroneType();
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        boolean z = false;
        if(dJIComponentManager$PlatformType0 == null) {
            dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmD();
            DJILog.d("DJISDKCacheProductAbstraction", "last platformType : " + dJIComponentManager$PlatformType0, new Object[0]);
        }
        CameraComponentType dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().dmG();
        if(dJIComponentManager$CameraComponentType0 == null) {
            dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().dmJ();
            DJILog.d("DJISDKCacheProductAbstraction", "last cameraType: " + dJIComponentManager$CameraComponentType0, new Object[0]);
        }
        if(this.mcf == null || dJIComponentManager$PlatformType0 != this.mcf || dataOsdGetPushCommon$DroneType0 != this.mce || dJIComponentManager$CameraComponentType0 != this.mcg) {
            Model model0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$PlatformType0, dJIComponentManager$CameraComponentType0);
            DJILog.d("DJISDKCacheProductAbstraction", "model : " + model0, new Object[0]);
            if(model0 == null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), this.Bf("Connection"));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, this.Bf("ModelName"));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, this.Bf("IsOSMO"));
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(true), this.Bf("Connection"));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(model0, this.Bf("ModelName"));
                if(dJIComponentManager$PlatformType0 == PlatformType.OSMO || dJIComponentManager$PlatformType0 == PlatformType.OSMOMobile) {
                    z = true;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.Bf("IsOSMO"));
            }
        }
        this.mcf = dJIComponentManager$PlatformType0;
        this.mce = dataOsdGetPushCommon$DroneType0;
        this.mcg = dJIComponentManager$CameraComponentType0;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    @Override  // dji.internal.version.VersionController$VersionChangeObserver
    public void m(String s, String s1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, KeyHelper.getProductKey("FirmwarePackageVersion"));
        DJIRadarDetectHelper.getInstance().xF(s1);
    }

    public void onEvent3BackgroundThread(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void onEvent3BackgroundThread(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraActiveStatus dataCameraActiveStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycActiveStatus dataFlycActiveStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdActiveStatus dataOsdActiveStatus0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), KeyHelper.getProductKey("HasOFDMModuleBeenActivated"));
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    class dji.sdksharedlib.hardware.abstractions.product.DJIProductAbstraction.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;

        static {
        }
    }

}

