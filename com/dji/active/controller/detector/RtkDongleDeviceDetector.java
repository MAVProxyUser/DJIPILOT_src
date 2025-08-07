package com.dji.active.controller.detector;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.dji.active.ActivateUtils;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataRTKGetActivateInfo.CmdType;
import dji.midware.data.model.P3.DataRTKGetActivateInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class RtkDongleDeviceDetector extends DeviceDetector implements DJIParamAccessListener {
    private DJISDKCacheKey bJh;
    private DJISnModel bJk;
    public static final int bJn;
    private Handler handler;
    private boolean rtkDongleConnected;

    public RtkDongleDeviceDetector(DeviceListener deviceDetector$DeviceListener0) {

        class com.dji.active.controller.detector.RtkDongleDeviceDetector.1 extends Handler {
            final RtkDongleDeviceDetector bJo;

            com.dji.active.controller.detector.RtkDongleDeviceDetector.1(RtkDongleDeviceDetector rtkDongleDeviceDetector0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    private void HZ() {
    }

    private void Ia() {
    }

    private void Ib() {
    }

    private void Ic() {
        DataRTKGetActivateInfo dataRTKGetActivateInfo0 = new DataRTKGetActivateInfo();
        dataRTKGetActivateInfo0.setCmdType(CmdType.GetParam);
        dataRTKGetActivateInfo0.start(new DJIDataCallBack() {
            final RtkDongleDeviceDetector bJo;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ActivateUtils.log(("查询RTK Dongle激活信息成功: " + ((DataRTKGetActivateInfo)object0).getActiveStatus() + " time:" + ((DataRTKGetActivateInfo)object0).getActivationTime() + " sn:" + ((DataRTKGetActivateInfo)object0).getSerialNumber()));
                if(!((DataRTKGetActivateInfo)object0).getActiveStatus() && !TextUtils.isEmpty(((DataRTKGetActivateInfo)object0).getSerialNumber())) {
                    DJISnModel dJIActiveSnModel$DJISnModel0 = new DJISnModel();
                    RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo, dJIActiveSnModel$DJISnModel0);
                    RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo).deviceType = 26;
                    RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo).productType = DJIProductManager.getInstance().dpo().value();
                    RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo).sn = ((DataRTKGetActivateInfo)object0).getSerialNumber();
                    RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo).deviceIndex = 0;
                    if(this.bJo.bJm != null) {
                        this.bJo.bJm.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDongleDeviceDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJo));
                    }
                }
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDongleDeviceDetector rtkDongleDeviceDetector0) {
    }

    static DJISnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDongleDeviceDetector rtkDongleDeviceDetector0) {
    }

    static DJISnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDongleDeviceDetector rtkDongleDeviceDetector0, DJISnModel dJIActiveSnModel$DJISnModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDongleDeviceDetector rtkDongleDeviceDetector0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // com.dji.active.controller.detector.DeviceDetector
    public void start() {
        this.bJh = KeyHelper.getRTKDongleKey("Connection");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.bJh);
        if(CacheHelper.AO("Connection") != null) {
            this.rtkDongleConnected = ((Boolean)CacheHelper.AO("Connection")).booleanValue();
        }
        if(this.rtkDongleConnected) {
            this.Ia();
        }
        ActivateUtils.log(("start rtk dongle connection=" + this.rtkDongleConnected));
    }
}

