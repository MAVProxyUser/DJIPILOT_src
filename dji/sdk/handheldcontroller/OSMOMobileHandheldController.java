package dji.sdk.handheldcontroller;

import dji.common.handheld.HardwareState.Builder;
import dji.common.handheld.HardwareState.Callback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class OSMOMobileHandheldController extends OSMOHandheldController {
    private DJIParamAccessListener controllerHardwareStateListener;
    private Builder hardwareStateBuilder;

    static Builder access$000(OSMOMobileHandheldController oSMOMobileHandheldController0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    private void initHandheldHardwareState() {
    }

    private void registerListener() {
    }

    private void removeListener() {
    }

    @Override  // dji.sdk.handheldcontroller.HandheldController
    public void setHardwareStateCallback(Callback hardwareState$Callback0) {
    }

    class dji.sdk.handheldcontroller.OSMOMobileHandheldController.1 implements DJIParamAccessListener {
        dji.sdk.handheldcontroller.OSMOMobileHandheldController.1(OSMOMobileHandheldController oSMOMobileHandheldController0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

