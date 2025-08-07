package com.dji.active.controller;

import android.content.Context;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.HashMap;

public class PayloadActiveWebController extends BaseActiveWebController {
    private static final String KEY;

    public PayloadActiveWebController(Context context0, DJIActiveWebListener baseActiveWebController$DJIActiveWebListener0) {
        super(context0, baseActiveWebController$DJIActiveWebListener0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.active.controller.BaseActiveWebController
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActiveWebController payloadActiveWebController0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActiveWebController payloadActiveWebController0, String s, boolean z) {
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

        class com.dji.active.controller.PayloadActiveWebController.1 extends AjaxCallBack {
            final boolean bJc;
            final PayloadActiveWebController bJf;

            com.dji.active.controller.PayloadActiveWebController.1(boolean z) {
                PayloadActiveWebController.this = payloadActiveWebController0;
                this.bJc = z;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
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

