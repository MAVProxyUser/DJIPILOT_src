package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.batterybox.BatteryType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCenterPushBatteryBoxInfo;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BatteryBoxAbstraction extends DJISDKCacheHWAbstraction {
    private DataCenterPushBatteryBoxInfo lQq;
    protected DJISDKCacheStoreLayer storeLayer;

    @Getter("FirmwareVersion")
    public void Illllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.CENTER);
        dataCommonGetVersion0.setDeviceModel(7);
        dataCommonGetVersion0.startForce(new DJIDataCallBack(dataCommonGetVersion0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final BatteryBoxAbstraction lQr;
            final InnerCallback val$callback;
            final DataCommonGetVersion val$dcgv;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryType batteryType0, boolean z, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISubComponentHWAbstraction dJISubComponentHWAbstraction0, String s, boolean z, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.storeLayer = dJISDKCacheStoreLayer0;
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
        super.dej();
        if(DataCenterPushBatteryBoxInfo.getInstance().isGetted()) {
            this.onEvent3BackgroundThread(DataCenterPushBatteryBoxInfo.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCenterPushBatteryBoxInfo dataCenterPushBatteryBoxInfo0) {
    }
}

