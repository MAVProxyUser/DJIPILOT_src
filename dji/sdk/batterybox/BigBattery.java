package dji.sdk.batterybox;

import dji.common.battery.BatteryInfo.Builder;
import dji.common.battery.BatteryInfo.Callback;
import dji.common.batterybox.ChargerChBatteryState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class BigBattery extends BaseComponent {
    public static final int COUNT;
    private DJIParamAccessListener lDO;
    private Builder lDQ;
    private Callback lDR;

    public BigBattery(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback batteryInfo$Callback0) {
    }

    public void aDv() {
    }

    public ChargerChBatteryState dNq() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
        super.destroy();
        this.aDv();
    }

    public int getCapacity() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.batterybox.BigBattery.1 implements DJIGetCallback {
            final BigBattery lDS;
            final CompletionCallbackWith val$callback;

            dji.sdk.batterybox.BigBattery.1(BigBattery bigBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.batterybox.BigBattery.2 implements DJIGetCallback {
            final BigBattery lDS;
            final CompletionCallbackWith val$callback;

            dji.sdk.batterybox.BigBattery.2(BigBattery bigBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    public void lambda$new$0$BigBattery(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        if(dJISDKCacheParamValue1 != null && dJISDKCacheParamValue1.getData() != null) {
            ChargerChBatteryState chargerChBatteryState0 = (ChargerChBatteryState)DJISDKCache.getInstance().getAvailableValue(KeyHelper.getBigBatteryKey(this.index, "state")).getData();
            int v = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCache.getInstance().getAvailableValue(KeyHelper.getBigBatteryKey(this.index, "capacity")).getData(), -1);
            this.lDQ.chargerChBatteryState(chargerChBatteryState0).capacity(v);
            Callback batteryInfo$Callback0 = this.lDR;
            if(batteryInfo$Callback0 != null) {
                batteryInfo$Callback0.onUpdate(this.lDQ.build());
            }
        }
    }

    private void registerListener() {
    }
}

