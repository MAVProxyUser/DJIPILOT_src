package com.dji.active.controller;

import android.content.Context;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJIActiveErrorModel;
import com.dji.active.model.DJIActiveFailType;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;
import java.util.HashMap;
import org.apache.http.entity.StringEntity;

public class BaseActiveWebController {
    public interface DJIActiveWebListener {
        void GU();

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel arg1);
    }

    private static final String TAG;
    protected static IActiveInject activeInject;
    protected int bGA;
    protected DJIActiveSnModel bGM;
    protected DJIActiveFailType bGN;
    public static final String bGX;
    protected int bGY;
    protected DJIActiveWebListener bGZ;
    protected HashMap bHa;
    protected DJIActiveErrorModel bHb;
    private boolean bHc;
    protected Context context;
    protected FinalHttp finalHttp;

    public BaseActiveWebController(Context context0, DJIActiveWebListener baseActiveWebController$DJIActiveWebListener0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static String GM() {
        return BaseActiveWebController.activeInject == null ? "" : BaseActiveWebController.activeInject.GM();
    }

    public DJIActiveFailType GV() {
    }

    public int GX() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected static String Gt() {
    }

    public void Kkkkkkkkkkkkkkkkk(String s, String s1) {

        class com.dji.active.controller.BaseActiveWebController.3 implements DJIDataCallBack {
            final BaseActiveWebController bHd;
            final DataCommonGetVersion bHe;
            final String bHf;
            final String bHg;

            com.dji.active.controller.BaseActiveWebController.3(BaseActiveWebController baseActiveWebController0, DataCommonGetVersion dataCommonGetVersion0, String s, String s1) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private StringEntity Wwwwwwwwwwwwwww(Context context0, String s) throws Exception {
        String s1 = System.currentTimeMillis() + "";
        String s2 = this.bHc ? s1 + s + "androiddjipilot" + "" + "" + "" + "" + "" + "true" : s1 + s + "androiddjipilot" + "" + "" + "" + "" + "";
        DJILogHelper.getInstance().LOGD("DJIActiveController", "---------------signNature: " + s2, false, true);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("date=" + s1);
        stringBuilder0.append("&");
        stringBuilder0.append("info=" + s);
        stringBuilder0.append("&");
        stringBuilder0.append("os=android");
        stringBuilder0.append("&");
        stringBuilder0.append("appVersion=");
        stringBuilder0.append("&");
        stringBuilder0.append("app_name=");
        stringBuilder0.append("djipilot");
        stringBuilder0.append("&");
        stringBuilder0.append("email=");
        stringBuilder0.append("&");
        stringBuilder0.append("user_id=");
        stringBuilder0.append("&");
        stringBuilder0.append("token=");
        stringBuilder0.append("&");
        stringBuilder0.append("mobg=");
        stringBuilder0.append("&");
        stringBuilder0.append("signature=" + ActivateUtils.Kkkkkkkkkkkkkkkkkk(s2, "QwZkrumfm0isNgj9EY8QdNbC"));
        if(this.bHc) {
            stringBuilder0.append("&");
            stringBuilder0.append("mobileflag=true");
        }
        String s3 = stringBuilder0.toString();
        DJILogHelper.getInstance().LOGD("", "post参数" + s3, true, true);
        return new StringEntity(s3, "UTF-8");
    }

    private static StringEntity Wwwwwwwwwwwwwwww(Context context0, String s) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwww(String s, int v) throws Exception {

        class com.dji.active.controller.BaseActiveWebController.1 extends AjaxCallBack {
            final BaseActiveWebController bHd;

            com.dji.active.controller.BaseActiveWebController.1(BaseActiveWebController baseActiveWebController0) {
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

    public static String Wwwwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    protected String Wwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) throws Exception {

        class com.dji.active.controller.BaseActiveWebController.4 extends AjaxCallBack {
            final BaseActiveWebController bHd;

            com.dji.active.controller.BaseActiveWebController.4(BaseActiveWebController baseActiveWebController0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISnModel dJIActiveSnModel$DJISnModel0) {
    }

    private StringEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveWebController baseActiveWebController0, DJIActiveSnModel dJIActiveSnModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActiveWebController baseActiveWebController0, String s, String s1, String s2) throws Exception {
    }

    public static ProductType al(String s) {
    }

    protected String eA(int v) {
    }

    private int ey(int v) {
    }

    private int ez(int v) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    protected static String getAppVersion() {
    }

    private String getDeviceName(int v) {
    }

    // String Decryptor: 2 succeeded, 0 failed
    protected static String getEmail() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    protected static String getToken() {
    }

    public void h(boolean z) {
    }

    public void i(boolean z) throws Exception {

        class com.dji.active.controller.BaseActiveWebController.2 extends AjaxCallBack {
            final BaseActiveWebController bHd;

            com.dji.active.controller.BaseActiveWebController.2(BaseActiveWebController baseActiveWebController0) {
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

    public void log(String s) {
    }
}

