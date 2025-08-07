package com.dji.active.wm100.controller;

import android.content.Context;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.R.string;
import com.dji.api.ActiveHttpApi;
import com.dji.frame.util.V_AppUtils;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.AjaxParams;
import java.security.SignatureException;
import org.json.JSONException;
import org.json.JSONObject;

public class ScanQRActiveWebController {
    public interface DJIActiveListener {
        void GU();

        void onSuccess();
    }

    public interface GetSnListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, ScanQRActiveFailType arg2);

        void onSuccess(String arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ScanQRActiveFailType extends Enum {
        public static final enum ScanQRActiveFailType AppError;
        public static final enum ScanQRActiveFailType LoginError;
        public static final enum ScanQRActiveFailType NetError;
        public static final enum ScanQRActiveFailType Others;
        public static final enum ScanQRActiveFailType QRError;
        public static final enum ScanQRActiveFailType RealNameError;
        public static final enum ScanQRActiveFailType SNError;
        public static final enum ScanQRActiveFailType ServerBackFail;
        public static final enum ScanQRActiveFailType TokenError;
        private static final ScanQRActiveFailType[] bPw;
        public int descIds;
        public int index;

        static {
            ScanQRActiveFailType.Others = new ScanQRActiveFailType("Others", 0, 0x7FFFFFFF, string.v2_activate_scan_qr_err_token);
            ScanQRActiveFailType.NetError = new ScanQRActiveFailType("NetError", 1, 0x7FFFFFFE, string.active_qr_scan_need_net);
            ScanQRActiveFailType.TokenError = new ScanQRActiveFailType("TokenError", 2, 5, string.v2_activate_scan_qr_err_token);
            ScanQRActiveFailType.ServerBackFail = new ScanQRActiveFailType("ServerBackFail", 3, 10, string.v2_activate_scan_qr_err_server);
            ScanQRActiveFailType.AppError = new ScanQRActiveFailType("AppError", 4, 101, string.v2_activate_scan_qr_err_token);
            ScanQRActiveFailType.LoginError = new ScanQRActiveFailType("LoginError", 5, 200, string.home_account_phone_account_not_login);
            ScanQRActiveFailType.RealNameError = new ScanQRActiveFailType("RealNameError", 6, 1108, string.v2_activate_scan_qr_err_token);
            ScanQRActiveFailType.SNError = new ScanQRActiveFailType("SNError", 7, 1002, string.v2_active_errorsn_fail);
            ScanQRActiveFailType.QRError = new ScanQRActiveFailType("QRError", 8, 1109, string.qr_scan_code_error);
            ScanQRActiveFailType.bPw = new ScanQRActiveFailType[]{ScanQRActiveFailType.Others, ScanQRActiveFailType.NetError, ScanQRActiveFailType.TokenError, ScanQRActiveFailType.ServerBackFail, ScanQRActiveFailType.AppError, ScanQRActiveFailType.LoginError, ScanQRActiveFailType.RealNameError, ScanQRActiveFailType.SNError, ScanQRActiveFailType.QRError};
        }

        private ScanQRActiveFailType(String s, int v, int v1, int v2) {
        }

        public static ScanQRActiveFailType find(int v) {
        }

        public static ScanQRActiveFailType valueOf(String s) {
        }

        public static ScanQRActiveFailType[] values() {
        }
    }

    private final String TAG;
    private static IActiveInject activeInject;
    private static boolean bPr;
    private DJIActiveListener bPs;
    private ScanQRActiveFailType bPt;
    private Context context;
    private IActiveInject inject;

    static {
    }

    public ScanQRActiveWebController(Context context0, DJIActiveListener scanQRActiveWebController$DJIActiveListener0) {
    }

    public ScanQRActiveFailType Jw() {
    }

    static boolean Kkkkkkkkkkkk(String s, String s1) {
    }

    private static boolean Kkkkkkkkkkkkk(String s, String s1) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRActiveWebController scanQRActiveWebController0) {
        return scanQRActiveWebController0.context;
    }

    static DJIActiveListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRActiveWebController scanQRActiveWebController0) {
        return scanQRActiveWebController0.bPs;
    }

    static ScanQRActiveFailType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRActiveWebController scanQRActiveWebController0, ScanQRActiveFailType scanQRActiveWebController$ScanQRActiveFailType0) {
    }

    private static FinalHttp Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AjaxParams ajaxParams0) {
        String s = "";
        String s1 = ScanQRActiveWebController.activeInject == null ? "" : ScanQRActiveWebController.activeInject.getToken();
        try {
            s = ActivateUtils.Kkkkkkkkkkkkkkkkkk(ajaxParams0.toString(), "QwZkrumfm0isNgj9EY8QdNbC");
        }
        catch(SignatureException signatureException0) {
            signatureException0.printStackTrace();
        }
        FinalHttp finalHttp0 = V_AppUtils.Po();
        finalHttp0.addHeader("Token", s1);
        finalHttp0.addHeader("Signature", s);
        return finalHttp0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, GetSnListener scanQRActiveWebController$GetSnListener0) {
        AjaxParams ajaxParams0 = new AjaxParams();
        ajaxParams0.put("productType", "Spark");
        ajaxParams0.put("deviceType", "mc");
        ajaxParams0.put("sn", s);
        ajaxParams0.put("os", "android");
        FinalHttp finalHttp0 = ScanQRActiveWebController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ajaxParams0);
        if(ScanQRActiveWebController.bPr) {
            ActivateUtils.log(("scanqr get sn req param------ " + ajaxParams0));
        }
        finalHttp0.post(ActiveHttpApi.Ks(), ajaxParams0, new AjaxCallBack(scanQRActiveWebController$GetSnListener0) {
            final GetSnListener bPv;

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                if(ScanQRActiveWebController.access$000()) {
                    ActivateUtils.log(("scanqr get sn ------ " + v));
                }
                GetSnListener scanQRActiveWebController$GetSnListener0 = this.bPv;
                if(scanQRActiveWebController$GetSnListener0 != null) {
                    scanQRActiveWebController$GetSnListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, ScanQRActiveFailType.NetError);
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
                try {
                    JSONObject jSONObject0 = new JSONObject(s);
                    int v = jSONObject0.getInt("status");
                    if(v == 0) {
                        String s1 = jSONObject0.getString("sn");
                        if(!ScanQRActiveWebController.Kkkkkkkkkkkk(s1, jSONObject0.getString("signature"))) {
                            if(this.bPv != null) {
                                this.bPv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(500, ScanQRActiveFailType.SNError);
                            }
                            return;
                        }
                        if(this.bPv != null) {
                            this.bPv.onSuccess(s1);
                            return;
                        }
                    }
                    else if(this.bPv != null) {
                        ScanQRActiveFailType scanQRActiveWebController$ScanQRActiveFailType0 = ScanQRActiveFailType.find(v);
                        this.bPv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(500, scanQRActiveWebController$ScanQRActiveFailType0);
                        return;
                    }
                }
                catch(JSONException jSONException0) {
                    jSONException0.printStackTrace();
                    GetSnListener scanQRActiveWebController$GetSnListener0 = this.bPv;
                    if(scanQRActiveWebController$GetSnListener0 != null) {
                        scanQRActiveWebController$GetSnListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(500, ScanQRActiveFailType.ServerBackFail);
                        return;
                    }
                }
            }
        });
    }

    public void aF(String s) throws Exception {

        class com.dji.active.wm100.controller.ScanQRActiveWebController.1 extends AjaxCallBack {
            final ScanQRActiveWebController bPu;

            com.dji.active.wm100.controller.ScanQRActiveWebController.1(ScanQRActiveWebController scanQRActiveWebController0) {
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

    // String Decryptor: 1 succeeded, 0 failed
    static boolean access$000() {
    }

    private void log(String s) {
    }
}

