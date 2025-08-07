package dji.sdksharedlib.hardware.abstractions.battery;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCenterGetBoardNumber;
import dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.keycatalog.BigBatterySubKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BigBatterySubAbstraction extends DJISubComponentHWAbstraction {
    private int gyB;

    public void Illlllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BigBatterySubAbstraction.1 implements DJIDataCallBack {
            final BigBatterySubAbstraction lQR;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            dji.sdksharedlib.hardware.abstractions.battery.BigBatterySubAbstraction.1(BigBatterySubAbstraction bigBatterySubAbstraction0, DataCommonGetVersion dataCommonGetVersion0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private boolean O0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BigBatterySubAbstraction bigBatterySubAbstraction0, String s, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.battery.BigBatterySubAbstraction.2 implements DJIDataCallBack {
            final BigBatterySubAbstraction lQR;
            final DataCenterGetBoardNumber lQS;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.battery.BigBatterySubAbstraction.2(BigBatterySubAbstraction bigBatterySubAbstraction0, DataCenterGetBoardNumber dataCenterGetBoardNumber0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, v1, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(BigBatterySubKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCenterPushBatteryBoxInfo dataCenterPushBatteryBoxInfo0) {
    }
}

