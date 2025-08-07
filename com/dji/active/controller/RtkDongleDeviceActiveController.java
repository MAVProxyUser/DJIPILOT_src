package com.dji.active.controller;

import android.content.Context;
import com.dji.active.ActivateUtils;
import com.dji.active.model.DJIActiveFailType;
import com.dji.active.model.DJIActiveSnModel;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class RtkDongleDeviceActiveController extends BaseActiveDeviceController {
    public RtkDongleDeviceActiveController(Context context0, DJIActiveDeviceListener baseActiveDeviceController$DJIActiveDeviceListener0) {
    }

    @Override  // com.dji.active.controller.BaseActiveDeviceController
    public DJIActiveFailType GV() {
    }

    @Override  // com.dji.active.controller.BaseActiveDeviceController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

        class com.dji.active.controller.RtkDongleDeviceActiveController.1 implements DJIDataCallBack {
            final RtkDongleDeviceActiveController bJg;

            com.dji.active.controller.RtkDongleDeviceActiveController.1() {
                RtkDongleDeviceActiveController.this = rtkDongleDeviceActiveController0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                ActivateUtils.log(("激活RTK Dongle失败: " + ccode0));
                RtkDongleDeviceActiveController.this.bGN = DJIActiveFailType.LocalMcFail;
                if(RtkDongleDeviceActiveController.this.bGJ != null) {
                    RtkDongleDeviceActiveController.this.bGJ.GU();
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.active.controller.BaseActiveDeviceController
    public void g(boolean z) {
    }
}

