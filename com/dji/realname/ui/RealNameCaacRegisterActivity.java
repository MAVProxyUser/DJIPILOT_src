package com.dji.realname.ui;

import android.app.Activity;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.dji.realname.IRealNameInject;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.util.RealNameUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class RealNameCaacRegisterActivity extends Activity implements View.OnClickListener {
    class JsBridgeHandler {
        final RealNameCaacRegisterActivity hir;

        private JsBridgeHandler() {
        }

        JsBridgeHandler(RealNameCaacRegisterActivity realNameCaacRegisterActivity0, com.dji.realname.ui.RealNameCaacRegisterActivity.1 realNameCaacRegisterActivity$10) {
        }

        public String bodySign(String s) {
        }

        @JavascriptInterface
        public String getDJICABFCInfo() {
            JSONObject jSONObject0 = new JSONObject();
            try {
                jSONObject0.put("status", 0);
                JSONObject jSONObject1 = new JSONObject();
                jSONObject1.put("mobile", RealNameCaacRegisterActivity.this.hip.verifyPhone);
                jSONObject1.put("os", "android");
                jSONObject1.put("app", "djigo");
                jSONObject1.put("version", RealNameCaacRegisterActivity.this.hiq.getAppVersion());
                jSONObject1.put("system_language", RealNameUtils.bA(RealNameCaacRegisterActivity.this));
                jSONObject1.put("uav_ident", RealNameCaacRegisterActivity.this.hip.uas);
                jSONObject1.put("uav_qrcode", RealNameCaacRegisterActivity.this.hip.qrCodeUrl);
                jSONObject1.put("uav_model", RealNameUtils.Kkkkkkkkkkkkkkkkkkkk(RealNameCaacRegisterActivity.this.hip.productType));
                jSONObject1.put("uav_number", RealNameCaacRegisterActivity.this.hip.comboSn);
                jSONObject0.put("data", jSONObject1);
            }
            catch(JSONException jSONException0) {
                jSONException0.printStackTrace();
            }
            String s = jSONObject0.toString();
            RealNameCaacRegisterActivity.this.showDialog("getDJICABFInfo res=" + s);
            return s;
        }

        public void onDJICABVerifyNotice(String s) {

            class com.dji.realname.ui.RealNameCaacRegisterActivity.JsBridgeHandler.1 implements DialogInterface.OnClickListener {
                final JsBridgeHandler his;

                com.dji.realname.ui.RealNameCaacRegisterActivity.JsBridgeHandler.1(JsBridgeHandler realNameCaacRegisterActivity$JsBridgeHandler0) {
                }

                @Override  // android.content.DialogInterface$OnClickListener
                public void onClick(DialogInterface dialogInterface0, int v) {
                }
            }

        }

        public void onDJISkip() {

            class com.dji.realname.ui.RealNameCaacRegisterActivity.JsBridgeHandler.2 implements DialogInterface.OnClickListener {
                final JsBridgeHandler his;

                com.dji.realname.ui.RealNameCaacRegisterActivity.JsBridgeHandler.2() {
                    JsBridgeHandler.this = realNameCaacRegisterActivity$JsBridgeHandler0;
                    super();
                }

                @Override  // android.content.DialogInterface$OnClickListener
                public void onClick(DialogInterface dialogInterface0, int v) {
                }
            }

        }
    }

    private final int STATUS_SUCCESS;
    View bOo;
    View bOp;
    WebView bOq;
    public static final String bOr;
    public static final String bOs;
    private final int hhQ;
    private final int hid;
    private final int hie;
    private final int hif;
    private final int hig;
    private final int hih;
    private final int hii;
    private final int hij;
    private final int hik;
    private final int hil;
    private final int him;
    private final int hin;
    private final int hio;
    private DJIVerifyPhoneModel hip;
    IRealNameInject hiq;
    ProgressBar mProgressBar;

    protected void IM() {
        WebSettings webSettings0 = this.bOq.getSettings();
        this.bOq.getSettings().setJavaScriptEnabled(true);
        this.bOq.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.bOq.getSettings().setDomStorageEnabled(true);
        this.bOq.getSettings().setBuiltInZoomControls(true);
        this.bOq.getSettings().setDisplayZoomControls(false);
        this.bOq.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.bOq.getSettings().setAllowFileAccess(true);
        webSettings0.setSupportMultipleWindows(false);
        this.bOq.getSettings().setAppCacheMaxSize(0x800000L);
        this.bOq.getSettings().setAppCacheEnabled(true);
        this.bOq.setVerticalScrollBarEnabled(false);
        this.bOq.getSettings().setUseWideViewPort(true);
        this.bOq.getSettings().setLoadWithOverviewMode(true);
        this.bOq.setWebViewClient(new WebViewClient() {
            final RealNameCaacRegisterActivity hir;

            @Override  // android.webkit.WebViewClient
            public void onPageFinished(WebView webView0, String s) {
            }

            @Override  // android.webkit.WebViewClient
            public void onPageStarted(WebView webView0, String s, Bitmap bitmap0) {
            }

            @Override  // android.webkit.WebViewClient
            public void onReceivedError(WebView webView0, int v, String s, String s1) {
            }

            @Override  // android.webkit.WebViewClient
            public void onReceivedError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceError webResourceError0) {
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
            }
        });
        this.bOq.setWebChromeClient(new WebChromeClient() {
            final RealNameCaacRegisterActivity hir;

            {
                RealNameCaacRegisterActivity.this = realNameCaacRegisterActivity0;
                super();
            }

            @Override  // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView0, int v) {
            }
        });
        this.bOq.addJavascriptInterface(new JsBridgeHandler(this, null), "ibg_js_manager");
        this.bOq.requestFocus(130);
        String s = this.bOq.getSettings().getUserAgentString();
        this.bOq.getSettings().setUserAgentString(s + " " + "DJI-App-pilot");
        if(Build.VERSION.SDK_INT >= 19 && (this.getApplicationInfo().flags & 2) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        this.Jn();
    }

    private void Jn() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameCaacRegisterActivity realNameCaacRegisterActivity0) {
        realNameCaacRegisterActivity0.bZK();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameCaacRegisterActivity realNameCaacRegisterActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameCaacRegisterActivity realNameCaacRegisterActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameCaacRegisterActivity realNameCaacRegisterActivity0, String s) {
        realNameCaacRegisterActivity0.oT(s);
    }

    private void bZJ() {
    }

    private void bZK() {
    }

    private void bZL() {
    }

    protected String eJ(int v) {
        return this.getResources().getString(v);
    }

    private void oT(String s) {
        Intent intent0 = new Intent();
        intent0.putExtra("Result", 2);
        intent0.putExtra("PhoneNumber", s);
        this.setResult(-1, intent0);
        this.finish();
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
        if(this.bOq.canGoBack()) {
            this.bOq.goBack();
            return;
        }
        this.finish();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    public void showDialog(String s) {

        class com.dji.realname.ui.RealNameCaacRegisterActivity.3 implements Runnable {
            final String bNx;
            final RealNameCaacRegisterActivity hir;

            com.dji.realname.ui.RealNameCaacRegisterActivity.3(RealNameCaacRegisterActivity realNameCaacRegisterActivity0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void updateView() {
    }
}

