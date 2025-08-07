package com.github.lzyzsd.jsbridge;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebView;
import java.util.List;
import java.util.Map;

public class BridgeWebView extends WebView implements WebViewJavascriptBridge {
    private final String TAG;
    public static final String hTX;
    Map hTY;
    Map hTZ;
    BridgeHandler hUa;
    private List hUb;
    private long uniqueId;

    public BridgeWebView(Context context0) {
    }

    public BridgeWebView(Context context0, AttributeSet attributeSet0) {
    }

    public BridgeWebView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CallBackFunction callBackFunction0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
        String s = String.format("javascript:WebViewJavascriptBridge._handleMessageFromNative(\'%s\');", message0.toJson().replaceAll("(\\\\)([^utrn])", "\\\\\\\\$1$2").replaceAll("(?<=[^\\\\])(\")", "\\\\\""));
        if(Thread.currentThread() == Looper.getMainLooper().getThread()) {
            this.loadUrl(s);
        }
    }

    @Override  // com.github.lzyzsd.jsbridge.WebViewJavascriptBridge
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CallBackFunction callBackFunction0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, s, callBackFunction0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CallBackFunction callBackFunction0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, callBackFunction0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BridgeWebView bridgeWebView0, Message message0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, CallBackFunction callBackFunction0) {
        Message message0 = new Message();
        if(!TextUtils.isEmpty(s1)) {
            message0.setData(s1);
        }
        if(callBackFunction0 != null) {
            Object[] arr_object = new Object[1];
            long v = this.uniqueId + 1L;
            this.uniqueId = v;
            arr_object[0] = v + "_" + SystemClock.currentThreadTimeMillis();
            String s2 = String.format("JAVA_CB_%s", arr_object);
            this.hTY.put(s2, callBackFunction0);
            message0.pC(s2);
        }
        if(!TextUtils.isEmpty(s)) {
            message0.pD(s);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, BridgeHandler bridgeHandler0) {
    }

    protected BridgeWebViewClient cns() {
    }

    void cnt() {

        class com.github.lzyzsd.jsbridge.BridgeWebView.1 implements CallBackFunction {
            final BridgeWebView hUc;

            com.github.lzyzsd.jsbridge.BridgeWebView.1() {
                BridgeWebView.this = bridgeWebView0;
                super();
            }

            @Override  // com.github.lzyzsd.jsbridge.CallBackFunction
            public void pz(String s) {

                class com.github.lzyzsd.jsbridge.BridgeWebView.1.1 implements CallBackFunction {
                    final String hUd;
                    final com.github.lzyzsd.jsbridge.BridgeWebView.1 hUe;

                    com.github.lzyzsd.jsbridge.BridgeWebView.1.1(com.github.lzyzsd.jsbridge.BridgeWebView.1 bridgeWebView$10, String s) {
                    }

                    @Override  // com.github.lzyzsd.jsbridge.CallBackFunction
                    public void pz(String s) {
                    }
                }


                class com.github.lzyzsd.jsbridge.BridgeWebView.1.2 implements CallBackFunction {
                    final com.github.lzyzsd.jsbridge.BridgeWebView.1 hUe;

                    com.github.lzyzsd.jsbridge.BridgeWebView.1.2() {
                        com.github.lzyzsd.jsbridge.BridgeWebView.1.this = bridgeWebView$10;
                        super();
                    }

                    @Override  // com.github.lzyzsd.jsbridge.CallBackFunction
                    public void pz(String s) {
                    }
                }

            }
        }

    }

    public List getStartupMessage() {
    }

    private void init() {
    }

    void py(String s) {
    }

    @Override  // com.github.lzyzsd.jsbridge.WebViewJavascriptBridge
    public void send(String s) {
    }

    public void setDefaultHandler(BridgeHandler bridgeHandler0) {
    }

    public void setStartupMessage(List list0) {
    }
}

