package com.dji.active.controller.detector;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.dji.active.ActivateUtils;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import dji.common.batterybox.BoxType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataBatteryBoxActiveStatus;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.DJIActiveVersion;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class BatteryBoxDeviceDetector extends DeviceDetector implements DJIParamAccessListener {
    private DJISDKCacheKey bJh;
    private DJISDKCacheKey bJi;
    private boolean bJj;
    private DJISnModel bJk;
    private Handler handler;

    public BatteryBoxDeviceDetector(DeviceListener deviceDetector$DeviceListener0) {

        class com.dji.active.controller.detector.BatteryBoxDeviceDetector.1 extends Handler {
            final BatteryBoxDeviceDetector bJl;

            com.dji.active.controller.detector.BatteryBoxDeviceDetector.1(Looper looper0) {
                BatteryBoxDeviceDetector.this = batteryBoxDeviceDetector0;
                super(looper0);
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector.this);
            }
        }

    }

    private void HV() {
    }

    private void HW() {
    }

    private void HX() {

        class com.dji.active.controller.detector.BatteryBoxDeviceDetector.2 implements DJIDataCallBack {
            final DataCommonActiveGetVer bGV;
            final BatteryBoxDeviceDetector bJl;

            com.dji.active.controller.detector.BatteryBoxDeviceDetector.2(BatteryBoxDeviceDetector batteryBoxDeviceDetector0, DataCommonActiveGetVer dataCommonActiveGetVer0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                ActivateUtils.log(("获取电池箱激活版本失败: " + ccode0));
                BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl);
                if(this.bJl.bJm != null && BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl) != null) {
                    this.bJl.bJm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private BoxType HY() {
    }

    private void HZ() {
        if(this.bJj) {
            this.handler.sendEmptyMessageDelayed(0, 1000L);
        }
    }

    static DJISnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector batteryBoxDeviceDetector0) {
        return batteryBoxDeviceDetector0.bJk;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector batteryBoxDeviceDetector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0) {

        class com.dji.active.controller.detector.BatteryBoxDeviceDetector.3 implements DJIDataCallBack {
            final DataBatteryBoxActiveStatus bGR;
            final BatteryBoxDeviceDetector bJl;

            com.dji.active.controller.detector.BatteryBoxDeviceDetector.3(BatteryBoxDeviceDetector batteryBoxDeviceDetector0, DataBatteryBoxActiveStatus dataBatteryBoxActiveStatus0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ActivateUtils.log(("电池箱激活状态: " + this.bGR.getActiveStatus()));
                if(!this.bGR.getActiveStatus()) {
                    DJISnModel dJIActiveSnModel$DJISnModel0 = new DJISnModel();
                    BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl, dJIActiveSnModel$DJISnModel0);
                    BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl).deviceType = DeviceType.BOX_BATTERY.value();
                    BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl).productType = ProductType.CS60_BATTERY_BOX.value();
                    BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl).sn = this.bGR.getPushSN();
                    BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl).deviceIndex = 0;
                    ActivateUtils.log(("电池箱model=" + BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl).toString()));
                    if(this.bJl.bJm != null) {
                        this.bJl.bJm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl));
                    }
                }
                BatteryBoxDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJl);
            }
        }

    }

    static DJISnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector batteryBoxDeviceDetector0, DJISnModel dJIActiveSnModel$DJISnModel0) {
        batteryBoxDeviceDetector0.bJk = dJIActiveSnModel$DJISnModel0;
        return dJIActiveSnModel$DJISnModel0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector batteryBoxDeviceDetector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxDeviceDetector batteryBoxDeviceDetector0, DJIActiveVersion dataAbstractGetPushActiveStatus$DJIActiveVersion0) {
        batteryBoxDeviceDetector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataAbstractGetPushActiveStatus$DJIActiveVersion0);
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // com.dji.active.controller.detector.DeviceDetector
    public void start() {
    }
}

