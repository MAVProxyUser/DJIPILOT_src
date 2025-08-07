package com.dji.active.controller;

import android.content.Context;
import android.util.Base64;
import com.dji.active.model.DJIActiveFailType;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import com.dji.proto.DJIProtoUtil;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataEagleActiveStatus;
import dji.proto.active.v3.DeviceActiveV3;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okio.ByteString;

public class EagleActiveWebController extends BaseActiveWebController {
    private static final String KEY;

    public EagleActiveWebController(Context context0, DJIActiveWebListener baseActiveWebController$DJIActiveWebListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
        byte[] arr_b = Base64.decode(s, 2);
        ArrayList arrayList0 = new ArrayList();
        this.log("check server type isOnline=" + z);
        try {
            byte[] arr_b1 = DJIProtoUtil.Illlllllllllllllllllllll(arr_b);
            Iterator iterator0 = ((DeviceActiveV3)DeviceActiveV3.ADAPTER.Illlllllllll(arr_b1)).contents.iterator();
            int v = 0;
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                DJISnModel dJIActiveSnModel$DJISnModel0 = new DJISnModel();
                dJIActiveSnModel$DJISnModel0.data = ((ByteString)object0).toByteArray();
                DeviceType deviceType0 = DataEagleActiveStatus.getActiveDeviceType(dJIActiveSnModel$DJISnModel0.data);
                dJIActiveSnModel$DJISnModel0.deviceType = deviceType0.value();
                dJIActiveSnModel$DJISnModel0.sn = DataEagleActiveStatus.getActiveDeviceSn(dJIActiveSnModel$DJISnModel0.data);
                if(DJIActiveLauncher.getInstance().eC(deviceType0.value())) {
                    v = 1;
                }
                this.aq("checkServerResponse=" + dJIActiveSnModel$DJISnModel0.toString());
                arrayList0.add(dJIActiveSnModel$DJISnModel0);
            }
            if(this.bGZ != null) {
                DJIActiveSnModel dJIActiveSnModel0 = new DJIActiveSnModel();
                dJIActiveSnModel0.item = arrayList0;
                if(v == 0 && arrayList0.size() != this.bHa.size()) {
                    this.bGN = DJIActiveFailType.ServerBackFail;
                    this.bGY = -2;
                    this.bGZ.GU();
                    return;
                }
                this.bGZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveSnModel0);
                return;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            this.aq("checkServerResponse exception " + exception0.toString());
            if(this.bGZ != null) {
                this.bGN = DJIActiveFailType.ServerBackFail;
                this.bGY = -2;
                this.bGZ.GU();
            }
            return;
        }
    }

    @Override  // com.dji.active.controller.BaseActiveWebController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EagleActiveWebController eagleActiveWebController0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EagleActiveWebController eagleActiveWebController0, String s, boolean z) {
    }

    private void aq(String s) {
    }

    @Override  // com.dji.active.controller.BaseActiveWebController
    public void i(boolean z) {
    }

    @Override  // com.dji.active.controller.BaseActiveWebController
    public void log(String s) {
    }

    public void m(boolean z) {

        class com.dji.active.controller.EagleActiveWebController.1 extends AjaxCallBack {
            final boolean bJc;
            final EagleActiveWebController bJd;

            com.dji.active.controller.EagleActiveWebController.1(EagleActiveWebController eagleActiveWebController0, boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                this.bJd.log("eagle web failure s=" + s + " i=" + v);
                if(this.bJd.bGZ != null) {
                    this.bJd.bGN = DJIActiveFailType.ServerBackFail;
                    this.bJd.bGY = v;
                    this.bJd.bGZ.GU();
                }
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }
}

