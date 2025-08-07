package com.github.lzyzsd.jsbridge;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class BridgeWebViewClient extends WebViewClient {
    private BridgeWebView hUf;

    public BridgeWebViewClient(BridgeWebView bridgeWebView0) {
        this.hUf = bridgeWebView0;
    }

    @Override  // android.webkit.WebViewClient
    public void onPageFinished(WebView webView0, String s) {
    }

    @Override  // android.webkit.WebViewClient
    public void onPageStarted(WebView webView0, String s, Bitmap bitmap0) {
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedError(WebView webView0, int v, String s, String s1) {
        super.onReceivedError(webView0, v, s, s1);
    }

    @Override  // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
    }
}

