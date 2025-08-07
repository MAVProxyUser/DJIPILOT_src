package com.dji.industry.pilot.flighthub.center.fragment;

import android.content.Context;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.dji.industry.pilot.data.model.BaseJsModel;

public abstract class BaseFlightHubWebFragment extends BaseFlightHubFragment {
    public class BaseWebChromeClient extends WebChromeClient {
        final BaseFlightHubWebFragment exM;

        protected BaseWebChromeClient(BaseFlightHubWebFragment baseFlightHubWebFragment0) {
        }

        @Override  // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView0, int v) {
        }

        @Override  // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView0, String s) {
        }
    }

    public class BaseWebViewClient extends WebViewClient {
        final BaseFlightHubWebFragment exM;

        protected BaseWebViewClient(BaseFlightHubWebFragment baseFlightHubWebFragment0) {
        }

        @Override  // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView0, SslErrorHandler sslErrorHandler0, SslError sslError0) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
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
        private static final HTTP_REQUEST_TYPE[] exN;

        static {
            HTTP_REQUEST_TYPE.HTTP_GET = new HTTP_REQUEST_TYPE("HTTP_GET", 0);
            HTTP_REQUEST_TYPE.HTTP_POST = new HTTP_REQUEST_TYPE("HTTP_POST", 1);
            HTTP_REQUEST_TYPE.exN = new HTTP_REQUEST_TYPE[]{HTTP_REQUEST_TYPE.HTTP_GET, HTTP_REQUEST_TYPE.HTTP_POST};
        }

        private HTTP_REQUEST_TYPE(String s, int v) {
            super(s, v);
        }

        public static HTTP_REQUEST_TYPE valueOf(String s) {
        }

        public static HTTP_REQUEST_TYPE[] values() {
            return (HTTP_REQUEST_TYPE[])HTTP_REQUEST_TYPE.exN.clone();
        }
    }

    public interface OnFragmentInteractionListener {
        void Wwwwwwwwwwwww(Uri arg1);
    }

    public interface OnSetActivityTitleListener {
        void setActivityTitle(String arg1);
    }

    public class WebViewDownloadListener implements DownloadListener {
        final BaseFlightHubWebFragment exM;

        protected WebViewDownloadListener(BaseFlightHubWebFragment baseFlightHubWebFragment0) {
        }

        @Override  // android.webkit.DownloadListener
        public void onDownloadStart(String s, String s1, String s2, String s3, long v) {
        }
    }

    private String bOO;
    private String bOQ;
    protected WebView bOq;
    private HTTP_REQUEST_TYPE exI;
    private OnFragmentInteractionListener exJ;
    private OnSetActivityTitleListener exK;
    private BaseJsModel exL;
    private String mTitle;

    public BaseFlightHubWebFragment(String s, String s1) {
    }

    protected void IM() {
        this.bOq = (WebView)this.ceR.findViewById(0x7F0A0162);  // id:base_web_view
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
        this.exL = new BaseJsModel(this.getContext());
        this.bOq.addJavascriptInterface(this.exL, "FhJSModel");
    }

    public void Jn() {
    }

    public void Kkkkkkkkkkkkkk(String s, String s1) {
    }

    protected void Oooooooo(String s, String s1) {
        WebView webView0 = this.bOq;
        if(webView0 != null) {
            webView0.loadUrl("javascript:" + s + "(\"" + s1 + "\")");
        }
    }

    public void Wwwwwwwwwwwwww(Uri uri0) {
    }

    static OnSetActivityTitleListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseFlightHubWebFragment baseFlightHubWebFragment0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSetActivityTitleListener baseFlightHubWebFragment$OnSetActivityTitleListener0) {
    }

    public String aOM() {
        return this.bOO;
    }

    public OnSetActivityTitleListener aON() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public String getTitle() {
        return this.mTitle;
    }

    public void it(String s) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Context context0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.exJ = null;
        BaseJsModel baseJsModel0 = this.exL;
        if(baseJsModel0 != null) {
            baseJsModel0.onDestroy();
        }
    }

    public void setTitle(String s) {
    }
}

