package dji.sdk.accessory;

import dji.common.accessory.AccessoryAggregationState.Callback;
import dji.common.accessory.AccessoryAggregationState;
import dji.internal.util.ConnectivityUtil;
import dji.sdk.accessory.beacon.Beacon;
import dji.sdk.accessory.speaker.Speaker;
import dji.sdk.accessory.spotlight.Spotlight;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class AccessoryAggregation extends BaseComponent {
    private Speaker lBP;
    private Beacon lBQ;
    private Spotlight lBR;
    private Callback lBS;
    private AccessoryAggregationState lBT;
    private DJIParamAccessListener lBU;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessoryAggregation accessoryAggregation0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback accessoryAggregationState$Callback0) {
        this.lBS = accessoryAggregationState$Callback0;
    }

    public Speaker bAK() {
    }

    public AccessoryAggregationState dMH() {
    }

    public Beacon dMI() {
    }

    public Spotlight dMJ() {
    }

    private void dMK() {
    }

    private void dML() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    private boolean isBeaconConnected() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
        return ConnectivityUtil.isAccessoryAggregationConnected;
    }

    private boolean isRTKDongleConnected() {
        Boolean boolean0 = (Boolean)CacheHelper.AO("Connection");
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    private boolean isSpeakerConnected() {
    }

    private boolean isSpotlightConnected() {
    }

    public static void lambda$EhScQdMC67u2GBasHeVewersRGc(AccessoryAggregation accessoryAggregation0) {
    }

    private void registerListener() {
        synchronized(this) {
            CacheHelper.addListener(this.lBU, new DJISDKCacheKey[]{KeyHelper.getSpeakerKey("Connection"), KeyHelper.getBeaconKey("Connection"), KeyHelper.getSpotlightKey("Connection"), KeyHelper.getRTKDongleKey("Connection")});
        }
    }

    private void unregisterListener() {
    }

    class dji.sdk.accessory.AccessoryAggregation.1 implements DJIParamAccessListener {
        final AccessoryAggregation lBV;

        dji.sdk.accessory.AccessoryAggregation.1(AccessoryAggregation accessoryAggregation0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

