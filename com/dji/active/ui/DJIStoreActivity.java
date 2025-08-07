package com.dji.active.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;

public class DJIStoreActivity extends Activity implements View.OnClickListener {
    class JSBridgeHandler {
        final DJIStoreActivity bOt;

        private JSBridgeHandler(DJIStoreActivity dJIStoreActivity0) {
        }

        JSBridgeHandler(DJIStoreActivity dJIStoreActivity0, com.dji.active.ui.DJIStoreActivity.1 dJIStoreActivity$10) {
        }

        public String getCraftSn() {
        }

        @JavascriptInterface
        public String getGimbalSn() {
            return this.bOt.bOm;
        }

        public void onCareCheckoutFinish(int v) {
        }
    }

    IActiveInject bJK;
    public static final String bOi;
    public static final String bOj;
    public static final String bOk;
    String bOl;
    String bOm;
    String bOn;
    View bOo;
    View bOp;
    WebView bOq;
    public static final String bOr;
    public static final String bOs;
    ProgressBar mProgressBar;

    protected void IM() {

        class com.dji.active.ui.DJIStoreActivity.1 extends WebViewClient {
            final DJIStoreActivity bOt;

            com.dji.active.ui.DJIStoreActivity.1(DJIStoreActivity dJIStoreActivity0) {
            }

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
        }


        class com.dji.active.ui.DJIStoreActivity.2 extends WebChromeClient {
            final DJIStoreActivity bOt;

            com.dji.active.ui.DJIStoreActivity.2(DJIStoreActivity dJIStoreActivity0) {
            }

            @Override  // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView0, int v) {
            }
        }

    }

    private void Jn() {
        if(!ActivateUtils.Illlllllllllll(this)) {
            this.bOp.setVisibility(0);
            return;
        }
        this.bOp.setVisibility(8);
        if(Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.bOq, true);
        }
        else {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        this.bJK.Illllllllllll(this);
        this.bOq.loadUrl("https://m.dji.com/product/" + this.bOn);
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    protected void updateView() {
    }
}

