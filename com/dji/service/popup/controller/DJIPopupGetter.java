package com.dji.service.popup.controller;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.dji.service.popup.IDJIPopupInject;
import com.dji.service.popup.model.PopupModel.Result;
import com.dji.service.popup.model.PopupModel;
import dji.thirdparty.afinal.http.AjaxCallBack;

class DJIPopupGetter {
    private static final int STATUS_NORMAL;
    private static final int hoA;
    private IDJIPopupInject hoB;
    private static final String hoq;
    private static final int hor;
    private static final int hos;
    private static final int hot;
    private static final int hou;
    private static final int hov;
    private static final int how;
    private static final int hox;
    private static final int hoy;
    private static final int hoz;
    private Context mContext;

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPopupGetter dJIPopupGetter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPopupGetter dJIPopupGetter0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Result popupModel$Result0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Result popupModel$Result0, String s, String s1, String s2, String s3) {
        com.dji.service.popup.controller.DJIPopupGetter.3 dJIPopupGetter$30 = null;
        com.dji.service.popup.controller.DJIPopupGetter.2 dJIPopupGetter$20 = TextUtils.isEmpty(s2) ? null : new DialogInterface.OnClickListener(popupModel$Result0) {
            final DJIPopupGetter hoC;
            final Result hoD;

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        };
        if(!TextUtils.isEmpty(s3)) {
            dJIPopupGetter$30 = new DialogInterface.OnClickListener(popupModel$Result0) {
                final DJIPopupGetter hoC;
                final Result hoD;

                @Override  // android.content.DialogInterface$OnClickListener
                public void onClick(DialogInterface dialogInterface0, int v) {
                }
            };
        }
        this.hoB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, s3, dJIPopupGetter$20, dJIPopupGetter$30);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupModel popupModel0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, IDJIPopupInject iDJIPopupInject0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s, String s1, String s2, String s3) {

        class com.dji.service.popup.controller.DJIPopupGetter.1 extends AjaxCallBack {
            final DJIPopupGetter hoC;

            com.dji.service.popup.controller.DJIPopupGetter.1(DJIPopupGetter dJIPopupGetter0) {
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

    private String cco() {
    }

    private static String getAppVersionName(Context context0) {
    }

    private void ph(String s) {
    }
}

