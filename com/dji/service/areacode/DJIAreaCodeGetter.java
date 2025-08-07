package com.dji.service.areacode;

import android.content.Context;
import android.text.TextUtils;
import com.dji.api.DJIServiceHttpApi;
import com.dji.frame.util.V_AppUtils;
import com.dji.service.areacode.wire.DJIACBorderLineModel;
import dji.midware.util.NetworkUtils;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.util.List;
import org.apache.http.HttpEntity;
import org.apache.http.entity.StringEntity;
import org.json.JSONException;
import org.json.JSONObject;

class DJIAreaCodeGetter {
    class AreaCodeGetterResult {
        String ac;
        int errorCode;
        final DJIAreaCodeGetter hnI;
        int type;

        AreaCodeGetterResult(int v, String s) {
            this.errorCode = 0x80000000;
            this.type = v;
            this.ac = s;
        }
    }

    interface GetCityCallback {
        void Xxx(String arg1, String arg2);

        void onFailure(int arg1);
    }

    private SoftReference hnB;
    private SoftReference hnC;
    private static final int hnD;
    static final int hnE;
    static final int hnF;
    private static final int hnG;
    private DJIACConfig mConfig;
    private Context mContext;

    DJIAreaCodeGetter(Context context0, DJIACConfig dJIACConfig0) {
    }

    AreaCodeGetterResult Kkkkkkkkkkkkkkk(double f, double f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, DJIACBorderLineModel dJIACBorderLineModel0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, String s) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, double f, double f1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, GetCityCallback dJIAreaCodeGetter$GetCityCallback0) {
        StringEntity stringEntity1;
        StringEntity stringEntity0;
        if(!NetworkUtils.isOnline()) {
            dJIAreaCodeGetter$GetCityCallback0.onFailure(0);
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("lat=");
        stringBuilder0.append(f);
        stringBuilder0.append("&lng=");
        stringBuilder0.append(f1);
        try {
            stringEntity0 = new StringEntity(stringBuilder0.toString());
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            unsupportedEncodingException0.printStackTrace();
            stringEntity1 = null;
            goto label_16;
        }
        stringEntity1 = stringEntity0;
    label_16:
        V_AppUtils.Po().post("https://apigateway.djiservice.org/api/v1/geocoder/reverse_online", DJIServiceHttpApi.getFinalHttpHeader(), ((HttpEntity)stringEntity1), "application/x-www-form-urlencoded; charset=utf-8", new AjaxCallBack(dJIAreaCodeGetter$GetCityCallback0) {
            final DJIAreaCodeGetter hnI;
            final GetCityCallback hnJ;

            {
                DJIAreaCodeGetter.this = dJIAreaCodeGetter0;
                this.hnJ = dJIAreaCodeGetter$GetCityCallback0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("get city failure no=");
                stringBuilder0.append(v);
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
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("get city success t");
                stringBuilder0.append(s);
                try {
                    JSONObject jSONObject0 = new JSONObject(s);
                    if(jSONObject0.getInt("status") == 0) {
                        JSONObject jSONObject1 = new JSONObject(jSONObject0.getString("data"));
                        String s1 = jSONObject1.getString("city");
                        String s2 = jSONObject1.getString("province");
                        if(!TextUtils.isEmpty(s1) && !TextUtils.isEmpty(s2) && this.hnJ != null) {
                            this.hnJ.Xxx(s2, s1);
                            return;
                        }
                    }
                }
                catch(JSONException jSONException0) {
                    jSONException0.printStackTrace();
                    return;
                }
            }
        });
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {

        class com.dji.service.areacode.DJIAreaCodeGetter.1 extends AjaxCallBack {
            final DJIAreaCodeCallback hnH;
            final DJIAreaCodeGetter hnI;

            com.dji.service.areacode.DJIAreaCodeGetter.1(DJIAreaCodeGetter dJIAreaCodeGetter0, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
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

    private AreaCodeGetterResult aC(int v, int v1) {
    }

    private String cbS() {
    }

    String cbT() {
    }

    private KDTree pb(String s) {
    }

    private String pc(String s) {
        String s1 = this.mConfig.cbR();
        return s1.endsWith("/") ? String.format((s1 + "ac/%s_w.txt"), s) : String.format((s1 + "/ac/%s_w.txt"), s);
    }
}

