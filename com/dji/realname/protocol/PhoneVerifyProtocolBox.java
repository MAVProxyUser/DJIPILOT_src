package com.dji.realname.protocol;

import android.content.Context;
import com.dji.api.DJIServiceHttpApi.KongDjiService;
import com.dji.api.DJIServiceHttpApi;
import com.dji.frame.util.V_AppUtils;
import com.dji.realname.RealNameConfig;
import dji.log.DJILog;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.AjaxParams;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.OkHttpClient.Builder;
import dji.thirdparty.okhttp3.OkHttpClient;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.json.JSONException;
import org.json.JSONObject;

public class PhoneVerifyProtocolBox {
    public interface VerifyPhoneCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject arg1);

        void eN(int arg1);
    }

    public static int hhO;
    public static int hhP;
    public static int hhQ;
    public static int hhR;
    public static int hhS;
    public static String hhT;
    private static boolean hhU;
    private static final String hhV;
    private static final String hhW;
    private static final String hhX;
    private static final String hhY;

    static {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
        String s1 = KongDjiService.Lb();
        AjaxParams ajaxParams0 = new AjaxParams();
        ajaxParams0.put("main_sn", s);
        ajaxParams0.put("app_version", PhoneVerifyProtocolBox.getVersion());
        ajaxParams0.put("platform", "android");
        Builder okHttpClient$Builder0 = new Builder();
        okHttpClient$Builder0.connectTimeout(30L, TimeUnit.SECONDS);
        OkHttpClient okHttpClient0 = okHttpClient$Builder0.build();
        HashMap hashMap0 = PhoneVerifyProtocolBox.oS(null);
        dji.thirdparty.okhttp3.Request.Builder request$Builder0 = new dji.thirdparty.okhttp3.Request.Builder().url(s1 + "?" + ajaxParams0.toString()).get();
        for(Object object0: hashMap0.keySet()) {
            request$Builder0.addHeader(((String)object0), ((String)hashMap0.get(((String)object0))));
        }
        okHttpClient0.newCall(request$Builder0.build()).enqueue(new Callback() {
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, String s) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.10 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;
            final AjaxParams hia;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.10(AjaxParams ajaxParams0, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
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

    public static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.9 implements VerifyPhoneCallBack {
            final String bGQ;
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.9(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.5 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.5(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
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
                PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.hhZ);
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
        PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIServiceHttpApi.KR(), new AjaxCallBack(phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
            final VerifyPhoneCallBack hhZ;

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
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
        AjaxParams ajaxParams0 = new AjaxParams();
        ajaxParams0.put("main_sn", s);
        ajaxParams0.put("token", "");
        ajaxParams0.put("product_type", "Unknown");
        if(RealNameConfig.bVd) {
            DJILog.logWriteE("VerPhone", "verPhoneCode params=" + ajaxParams0, "VerPhone");
        }
        V_AppUtils.Po().post("https://active.dji.com/bind_service/direct_binding", ajaxParams0, new AjaxCallBack(phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
            final VerifyPhoneCallBack hhZ;

            {
                this.hhZ = phoneVerifyProtocolBox$VerifyPhoneCallBack0;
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
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.6 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.6(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
                this.hhZ = phoneVerifyProtocolBox$VerifyPhoneCallBack0;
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

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.13 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.13(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                this.hhZ.eN(v);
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

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.7 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.7(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
                this.hhZ = phoneVerifyProtocolBox$VerifyPhoneCallBack0;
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
                this.onSuccess(((String)object0));
            }

            public void onSuccess(String s) {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.8 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.8(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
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
                try {
                    JSONObject jSONObject0 = new JSONObject(s);
                    this.hhZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jSONObject0);
                }
                catch(JSONException jSONException0) {
                    jSONException0.printStackTrace();
                    this.hhZ.eN(-1);
                }
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AjaxCallBack ajaxCallBack0) {
        new OkHttpClient().newCall(new dji.thirdparty.okhttp3.Request.Builder().url(s).get().build()).enqueue(new Callback(ajaxCallBack0) {
            final AjaxCallBack hic;

            {
                this.hic = ajaxCallBack0;
                super();
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, String s) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.1 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.1(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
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

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.3 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.3(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
                this.hhZ = phoneVerifyProtocolBox$VerifyPhoneCallBack0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                this.hhZ.eN(v);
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
                PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwww(s, this.hhZ);
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.2 extends AjaxCallBack {
            final VerifyPhoneCallBack hhZ;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.2(VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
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

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.12 implements VerifyPhoneCallBack {
            final String bGQ;
            final VerifyPhoneCallBack hhZ;
            final boolean hib;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.12(String s, boolean z, VerifyPhoneCallBack phoneVerifyProtocolBox$VerifyPhoneCallBack0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private static String bZG() {
    }

    private static String bZH() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static String bZI() {
    }

    private static String getDate() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static String getToken() {
    }

    private static String getVersion() {
    }

    public static JSONObject oQ(String s) {
    }

    private static Header[] oR(String s) {

        final class com.dji.realname.protocol.PhoneVerifyProtocolBox.15 implements Header {
            final HashMap bGy;
            final String val$key;

            com.dji.realname.protocol.PhoneVerifyProtocolBox.15(String s, HashMap hashMap0) {
            }

            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }

    }

    private static HashMap oS(String s) {
    }
}

