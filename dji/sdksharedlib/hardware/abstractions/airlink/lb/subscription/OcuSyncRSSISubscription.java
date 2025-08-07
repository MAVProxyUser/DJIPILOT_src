package dji.sdksharedlib.hardware.abstractions.airlink.lb.subscription;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdSetSweepFrequency;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription;

public class OcuSyncRSSISubscription extends DJISDKCacheSubscription {
    @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription
    public void dSA() {
        DataOsdSetSweepFrequency.getInstance().tb(true).start(new DJIDataCallBack() {
            final OcuSyncRSSISubscription lOy;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheSubscription
    public void dSz() {
    }
}

