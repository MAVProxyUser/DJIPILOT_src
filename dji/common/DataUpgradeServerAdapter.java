package dji.common;

import android.content.Context;
import dji.midware.sdk.AES;
import dji.midware.util.NetworkUtils;
import dji.thirdparty.afinal.FinalHttp;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.HttpHandler;
import java.util.Locale;

public class DataUpgradeServerAdapter {
    private String fileAppend;
    private final FinalHttp finalHttp;

    public DataUpgradeServerAdapter(Context context0) {
    }

    public HttpHandler downloadDB(String s, String s1, AjaxCallBack ajaxCallBack0) {
    }

    public void getNewestAppDB(String s, AjaxCallBack ajaxCallBack0) {
        this.getNewestDB("https://flysafe-api.dji.com/api/v3/geofence/query_update_for_onboard_static_data", s, ajaxCallBack0);
    }

    private void getNewestDB(String s, String s1, AjaxCallBack ajaxCallBack0) {
        if(!NetworkUtils.isOnline()) {
            return;
        }
        long v = System.currentTimeMillis() / 1000L;
        Locale locale0 = Locale.US;
        this.finalHttp.get(s + "?" + "version=" + s1 + "&" + "timestamp=" + v + "&" + "signature=" + AES.encryptHmacSha256((s1 + v), "YTS7yyTAkmHkMwut").toUpperCase(locale0), ajaxCallBack0);
    }

    public void getNewestOnboardDB(String s, AjaxCallBack ajaxCallBack0) {
    }
}

