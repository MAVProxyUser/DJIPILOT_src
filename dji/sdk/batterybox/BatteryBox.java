package dji.sdk.batterybox;

import dji.common.batterybox.BoxState;
import dji.common.batterybox.BoxType;
import dji.common.batterybox.ChargerChBatteryState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;

public class BatteryBox extends BaseComponent {
    public interface OnConnectListener {
        void vw(boolean arg1);
    }

    private List lDL;
    private List lDM;
    private OnConnectListener lDN;
    private DJIParamAccessListener lDO;

    public BoxType HY() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getBatteryBoxKey(this.index, "BoxType"));
        return dJISDKCacheParamValue0 == null ? BoxType.UNKNOWN : ((BoxType)dJISDKCacheParamValue0.getData());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnConnectListener batteryBox$OnConnectListener0) {
    }

    public void aDv() {
    }

    public BoxState dNl() {
    }

    public ChargerChBatteryState[] dNm() {
        ChargerChBatteryState[] arr_chargerChBatteryState = new ChargerChBatteryState[8];
        DJISDKCache dJISDKCache0 = DJISDKCache.getInstance();
        for(int v = 0; v < 8; ++v) {
            DJISDKCacheParamValue dJISDKCacheParamValue0 = dJISDKCache0.getAvailableValue(KeyHelper.getBigBatteryKey(v, "state"));
            arr_chargerChBatteryState[v] = dJISDKCacheParamValue0 == null ? ChargerChBatteryState.UNKNOWN : ((ChargerChBatteryState)dJISDKCacheParamValue0.getData());
        }
        return arr_chargerChBatteryState;
    }

    public ChargerChBatteryState[] dNn() {
    }

    public List dNo() {
    }

    public List dNp() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
        super.destroy();
        this.aDv();
        List list0 = this.lDL;
        if(list0 != null) {
            for(Object object0: list0) {
                ((BigBattery)object0).destroy();
            }
        }
        List list1 = this.lDM;
        if(list1 != null) {
            for(Object object1: list1) {
                ((SmallBattery)object1).destroy();
            }
        }
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.batterybox.BatteryBox.1 implements DJIGetCallback {
            final BatteryBox lDP;
            final CompletionCallbackWith val$callback;

            dji.sdk.batterybox.BatteryBox.1(BatteryBox batteryBox0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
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

    public void lambda$new$0$BatteryBox(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

