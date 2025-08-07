package com.dji.active.controller;

import android.content.Context;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.List;
import java.util.Map;

public class PayloadActiveDeviceController extends BaseActiveDeviceController {
    private Map bIY;
    private Map bIZ;
    private static final Object mLock;

    static {
    }

    public PayloadActiveDeviceController(Context context0, DJIActiveDeviceListener baseActiveDeviceController$DJIActiveDeviceListener0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(List list0) {
    }

    @Override  // com.dji.active.controller.BaseActiveDeviceController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {

        class com.dji.active.controller.PayloadActiveDeviceController.1 implements DJIDataCallBack {
            final DeviceType bGW;
            final DJISnModel bJa;
            final PayloadActiveDeviceController bJe;

            com.dji.active.controller.PayloadActiveDeviceController.1(PayloadActiveDeviceController payloadActiveDeviceController0, DeviceType deviceType0, DJISnModel dJIActiveSnModel$DJISnModel0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.bJe.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGW, this.bJa.sn, true);
                PayloadActiveDeviceController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bJe, "########## set to GD610 success. DType=" + this.bGW + " sn=" + this.bJa.sn);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActiveDeviceController payloadActiveDeviceController0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, String s, boolean z) {
    }

    private void aq(String s) {
    }
}

