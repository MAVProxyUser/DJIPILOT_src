package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.error.DJIBatteryError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCenterSelfDischarge;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class BatteryInspire1Abstraction extends BatteryAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    @Getter("SelfDischargeInDays")
    public void Illlllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCenterSelfDischarge dataCenterSelfDischarge0 = DataCenterSelfDischarge.getInstance();
        dataCenterSelfDischarge0.setFlag(true).setDays(0).start(new DJIDataCallBack(dataCenterSelfDischarge0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCenterSelfDischarge lPY;
            final BatteryInspire1Abstraction lQt;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                int v = this.lPY.getDay();
                this.val$callback.onSuccess(Integer.valueOf(v));
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    @Setter("SelfDischargeInDays")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = integer0.shortValue();
        if((v < 1 || v > 10) && dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIBatteryError.getDJIError(Ccode.INVALID_PARAM));
            return;
        }
        DataCenterSelfDischarge.getInstance().setDays(v).setFlag(false).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryInspire1Abstraction lQt;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }
}

