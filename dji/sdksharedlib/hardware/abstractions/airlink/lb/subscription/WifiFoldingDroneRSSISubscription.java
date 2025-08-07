package dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription;

public class WifiFoldingDroneRSSISubscription extends DJISDKCacheSubscription {
    @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription
    public void dSA() {

        class dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription.WifiFoldingDroneRSSISubscription.1 implements DJIDataCallBack {
            final WifiFoldingDroneRSSISubscription lOz;

            dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription.WifiFoldingDroneRSSISubscription.1(WifiFoldingDroneRSSISubscription wifiFoldingDroneRSSISubscription0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription
    public void dSz() {
    }
}

