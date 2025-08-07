package com.dji.active.util;

import android.content.Context;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.dji.active.R.id;
import dji.thirdparty.io.reactivex.disposables.CompositeDisposable;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action0;

public class WebViewFragment extends Fragment {
    public class BaseWebChromeClient extends WebChromeClient {
        final WebViewFragment bOV;

        protected BaseWebChromeClient(WebViewFragment webViewFragment0) {
        }

        @Override  // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView0, int v) {
        }

        @Override  // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView0, String s) {
        }
    }

    public class BaseWebViewClient extends WebViewClient {
        final WebViewFragment bOV;

        protected BaseWebViewClient(WebViewFragment webViewFragment0) {
        }

        @Override  // android.webkit.WebViewClient
        public void onPageFinished(WebView webView0, String s) {
        }

        @Override  // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView0, SslErrorHandler sslErrorHandler0, SslError sslError0) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
            webView0.loadUrl(webResourceRequest0.getUrl().toString());
            return true;
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HTTP_REQUEST_TYPE extends Enum {
        public static final enum HTTP_REQUEST_TYPE HTTP_GET;
        public static final enum HTTP_REQUEST_TYPE HTTP_POST;
        private static final HTTP_REQUEST_TYPE[] bOW;

        static {
        }

        private HTTP_REQUEST_TYPE(String s, int v) {
        }

        public static HTTP_REQUEST_TYPE valueOf(String s) {
        }

        public static HTTP_REQUEST_TYPE[] values() {
        }
    }

    public interface OnContentHeightListener {
        void O00000(float arg1);
    }

    public interface OnFragmentInteractionListener {
        void Wwwwwwwwwwwww(Uri arg1);
    }

    public interface OnSetActivityTitleListener {
        void setActivityTitle(String arg1);
    }

    public class WebViewDownloadListener implements DownloadListener {
        final WebViewFragment bOV;

        protected WebViewDownloadListener(WebViewFragment webViewFragment0) {
        }

        @Override  // android.webkit.DownloadListener
        public void onDownloadStart(String s, String s1, String s2, String s3, long v) {
        }
    }

    class WebViewResizer {
        final WebViewFragment bOV;

        private WebViewResizer(WebViewFragment webViewFragment0) {
        }

        WebViewResizer(WebViewFragment webViewFragment0, com.dji.active.util.WebViewFragment.1 webViewFragment$10) {
        }

        @JavascriptInterface
        public void processHeight(String s) {
            try {
                Float float0 = Float.valueOf(s);
                AndroidSchedulers.mainThread().createWorker().schedule(new Action0(float0) {
                    final Float bOX;
                    final WebViewResizer bOY;

                    @Override  // dji.thirdparty.rx.functions.Action0
                    public void call() {
                    }
                });
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
        }
    }

    private CompositeDisposable bIv;
    public static final String bOM;
    public static final String bON;
    private String bOO;
    protected View bOP;
    private String bOQ;
    private HTTP_REQUEST_TYPE bOR;
    private OnFragmentInteractionListener bOS;
    private OnSetActivityTitleListener bOT;
    private OnContentHeightListener bOU;
    protected WebView bOq;
    private String mTitle;

    protected void IM() {
        this.bOq = (WebView)this.bOP.findViewById(id.base_web_view);
        this.bOq.getSettings().setJavaScriptEnabled(true);
        this.bOq.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.bOq.getSettings().setDomStorageEnabled(true);
        this.bOq.getSettings().setBuiltInZoomControls(true);
        this.bOq.getSettings().setDisplayZoomControls(false);
        this.bOq.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.bOq.getSettings().setAllowFileAccess(true);
        this.bOq.getSettings().setAppCacheMaxSize(0x800000L);
        this.bOq.getSettings().setAppCacheEnabled(true);
        String s = this.getActivity().getDir("cache", 0).getPath();
        this.bOq.getSettings().setAppCachePath(s);
        this.bOq.setVerticalScrollBarEnabled(false);
        this.bOq.getSettings().setUseWideViewPort(true);
        this.bOq.getSettings().setLoadWithOverviewMode(true);
        this.bOq.setWebChromeClient(new BaseWebChromeClient(this));
        this.bOq.setWebViewClient(new BaseWebViewClient(this));
        this.bOq.setDownloadListener(new WebViewDownloadListener(this));
        if(Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        this.bOq.requestFocus(130);
        this.bOq.addJavascriptInterface(new WebViewResizer(this, null), "WebViewResizer");
    }

    private void Jn() {
    }

    public OnContentHeightListener Jt() {
        return this.bOU;
    }

    public void Kkkkkkkkkkkkkk(String s, String s1) {
    }

    public static WebViewFragment Kkkkkkkkkkkkkkk(String s, String s1) {
    }

    public void Wwwwwwwwwwwwww(Uri uri0) {
        OnFragmentInteractionListener webViewFragment$OnFragmentInteractionListener0 = this.bOS;
        if(webViewFragment$OnFragmentInteractionListener0 != null) {
            webViewFragment$OnFragmentInteractionListener0.Wwwwwwwwwwwww(uri0);
        }
    }

    static OnContentHeightListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewFragment webViewFragment0) {
    }

    static OnSetActivityTitleListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewFragment webViewFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewFragment webViewFragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnContentHeightListener webViewFragment$OnContentHeightListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSetActivityTitleListener webViewFragment$OnSetActivityTitleListener0) {
    }

    private String aE(String s) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Context context0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class com.dji.active.util.WebViewFragment.1 implements Action0 {
            final WebViewFragment bOV;

            com.dji.active.util.WebViewFragment.1(WebViewFragment webViewFragment0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
    }
}

