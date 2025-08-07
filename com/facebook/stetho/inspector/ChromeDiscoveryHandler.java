package com.facebook.stetho.inspector;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.net.Uri.Builder;
import com.facebook.stetho.common.ProcessUtil;
import com.facebook.stetho.server.SocketLike;
import com.facebook.stetho.server.http.HandlerRegistry;
import com.facebook.stetho.server.http.HttpHandler;
import com.facebook.stetho.server.http.LightHttpBody;
import com.facebook.stetho.server.http.LightHttpRequest;
import com.facebook.stetho.server.http.LightHttpResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ChromeDiscoveryHandler implements HttpHandler {
    private static final String PAGE_ID;
    private static final String PATH_ACTIVATE;
    private static final String PATH_PAGE_LIST;
    private static final String PATH_VERSION;
    private static final String PROTOCOL_VERSION;
    private static final String USER_AGENT;
    private static final String WEBKIT_REV;
    private static final String WEBKIT_VERSION;
    private final Context mContext;
    private final String mInspectorPath;
    private LightHttpBody mPageListResponse;
    private LightHttpBody mVersionResponse;

    public ChromeDiscoveryHandler(Context context0, String s) {
    }

    private CharSequence getAppLabel() {
    }

    private String getAppLabelAndVersion() {
        StringBuilder stringBuilder0 = new StringBuilder();
        PackageManager packageManager0 = this.mContext.getPackageManager();
        stringBuilder0.append(this.getAppLabel());
        stringBuilder0.append('/');
        try {
            stringBuilder0.append(packageManager0.getPackageInfo("com.dji.industry.pilot", 0).versionName);
            return stringBuilder0.toString();
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            throw new RuntimeException(packageManager$NameNotFoundException0);
        }
    }

    private void handleActivate(LightHttpResponse lightHttpResponse0) {
    }

    private void handlePageList(LightHttpResponse lightHttpResponse0) throws JSONException {
        if(this.mPageListResponse == null) {
            JSONArray jSONArray0 = new JSONArray();
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("type", "app");
            jSONObject0.put("title", this.makeTitle());
            jSONObject0.put("id", "1");
            jSONObject0.put("description", "");
            jSONObject0.put("webSocketDebuggerUrl", "ws://" + this.mInspectorPath);
            jSONObject0.put("devtoolsFrontendUrl", new Uri.Builder().scheme("http").authority("chrome-devtools-frontend.appspot.com").appendEncodedPath("serve_rev").appendEncodedPath("@188492").appendEncodedPath("devtools.html").appendQueryParameter("ws", this.mInspectorPath).build().toString());
            jSONArray0.put(jSONObject0);
            this.mPageListResponse = LightHttpBody.create(jSONArray0.toString(), "application/json");
        }
        ChromeDiscoveryHandler.setSuccessfulResponse(lightHttpResponse0, this.mPageListResponse);
    }

    @Override  // com.facebook.stetho.server.http.HttpHandler
    public boolean handleRequest(SocketLike socketLike0, LightHttpRequest lightHttpRequest0, LightHttpResponse lightHttpResponse0) {
        String s = lightHttpRequest0.uri.getPath();
        try {
            if("/json/version".equals(s)) {
                this.handleVersion(lightHttpResponse0);
                return true;
            }
            if("/json".equals(s)) {
                this.handlePageList(lightHttpResponse0);
                return true;
            }
            if("/json/activate/1".equals(s)) {
                this.handleActivate(lightHttpResponse0);
                return true;
            }
            lightHttpResponse0.code = 501;
            lightHttpResponse0.reasonPhrase = "Not implemented";
            lightHttpResponse0.body = LightHttpBody.create(("No support for " + s + "\n"), "text/plain");
        }
        catch(JSONException jSONException0) {
            lightHttpResponse0.code = 500;
            lightHttpResponse0.reasonPhrase = "Internal server error";
            lightHttpResponse0.body = LightHttpBody.create((jSONException0.toString() + "\n"), "text/plain");
        }
        return true;
    }

    private void handleVersion(LightHttpResponse lightHttpResponse0) throws JSONException {
    }

    private String makeTitle() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getAppLabel());
        stringBuilder0.append(" (powered by Stetho)");
        String s = ProcessUtil.getProcessName();
        int v = s.indexOf(58);
        if(v >= 0) {
            stringBuilder0.append(s.substring(v));
        }
        return stringBuilder0.toString();
    }

    public void register(HandlerRegistry handlerRegistry0) {
    }

    private static void setSuccessfulResponse(LightHttpResponse lightHttpResponse0, LightHttpBody lightHttpBody0) {
    }
}

