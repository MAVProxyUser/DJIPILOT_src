package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.error.DJIBatteryError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class SmallBatterySubAbstraction extends DJISubComponentHWAbstraction {
    private int gyB;

    public void Illllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.SmallBatterySubAbstraction.1 implements DJIDataCallBack {
            final SmallBatterySubAbstraction lRe;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.battery.SmallBatterySubAbstraction.1(SmallBatterySubAbstraction smallBatterySubAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean O0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.gyB == -1) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(Ccode.BATTERY_NOT_READY));
            }
            return true;
        }
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
        synchronized(this) {
            DJIEventBusUtil.fj(this);
            super.destroy();
        }
    }

    public void onEvent3BackgroundThread(DataCenterPushBatteryBoxInfo dataCenterPushBatteryBoxInfo0) {
    }
}

