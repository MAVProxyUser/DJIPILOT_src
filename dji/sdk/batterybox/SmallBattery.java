package dji.sdk.batterybox;

import dji.common.battery.BatteryInfo.Builder;
import dji.common.battery.BatteryInfo.Callback;
import dji.common.batterybox.ChargerChBatteryState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class SmallBattery extends BaseComponent {
    public static final int COUNT;
    private DJIParamAccessListener lDO;
    private Builder lDQ;
    private Callback lDR;

    public SmallBattery(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback batteryInfo$Callback0) {
    }

    public void aDv() {
        if(this.lDR != null) {
            DJISDKCache.getInstance().stopListening(this.lDO);
        }
    }

    public ChargerChBatteryState dNq() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public int getCapacity() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.batterybox.SmallBattery.1 implements DJIGetCallback {
            final SmallBattery lDT;
            final CompletionCallbackWith val$callback;

            dji.sdk.batterybox.SmallBattery.1(SmallBattery smallBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public int getNumberOfCells() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    public void lambda$new$0$SmallBattery(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void registerListener() {
    }
}

