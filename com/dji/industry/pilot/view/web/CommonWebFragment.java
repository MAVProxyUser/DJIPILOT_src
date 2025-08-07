package com.dji.industry.pilot.view.web;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.dji.industry.pandora.uikit.BaseFragment;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class CommonWebFragment extends BaseFragment {
    public class BaseWebChromeClient extends WebChromeClient {
        final CommonWebFragment gLR;

        protected BaseWebChromeClient(CommonWebFragment commonWebFragment0) {
        }

        @Override  // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView0, int v) {
            super.onProgressChanged(webView0, v);
        }

        @Override  // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView0, String s) {
        }
    }

    public class BaseWebViewClient extends WebViewClient {
        final CommonWebFragment gLR;

        protected BaseWebViewClient(CommonWebFragment commonWebFragment0) {
        }

        @Override  // android.webkit.WebViewClient
        public void onPageFinished(WebView webView0, String s) {
        }

        @Override  // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView0, SslErrorHandler sslErrorHandler0, SslError sslError0) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
            String s = webResourceRequest0.getUrl().toString();
            if(CommonWebFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gLR, s)) {
                return true;
            }
            webView0.loadUrl(webResourceRequest0.getUrl().toString());
            return true;
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
            if(CommonWebFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gLR, s)) {
                return true;
            }
            webView0.loadUrl(s);
            return true;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class HTTP_REQUEST_TYPE extends Enum {
        public static final enum HTTP_REQUEST_TYPE HTTP_GET;
        public static final enum HTTP_REQUEST_TYPE HTTP_POST;
        private static final HTTP_REQUEST_TYPE[] gLS;

        static {
        }

        private HTTP_REQUEST_TYPE(String s, int v) {
            super(s, v);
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
        final CommonWebFragment gLR;

        protected WebViewDownloadListener(CommonWebFragment commonWebFragment0) {
        }

        @Override  // android.webkit.DownloadListener
        public void onDownloadStart(String s, String s1, String s2, String s3, long v) {
            Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(s));
            this.gLR.startActivity(intent0);
        }
    }

    class WebViewResizer {
        final CommonWebFragment gLR;

        private WebViewResizer(CommonWebFragment commonWebFragment0) {
        }

        WebViewResizer(CommonWebFragment commonWebFragment0, com.dji.industry.pilot.view.web.CommonWebFragment.1 commonWebFragment$10) {
        }

        private void Kkk(Float float0) {
        }

        public static void lambda$AccI8qoSfKb4TbeOTWdbJ1AuPLk(WebViewResizer commonWebFragment$WebViewResizer0, Float float0) {
        }

        public void processHeight(String s) {
        }
    }

    public static final String bOM;
    public static final String bON;
    private String bOO;
    protected View bOP;
    private String bOQ;
    protected WebView bOq;
    public static final String gLJ;
    public static final String gLK;
    public static final String gLL;
    private boolean gLM;
    private HTTP_REQUEST_TYPE gLN;
    private OnFragmentInteractionListener gLO;
    private OnSetActivityTitleListener gLP;
    private OnContentHeightListener gLQ;
    private CompositeDisposable mCompositeDisposable;
    private String mTitle;

    private void Jn() {
    }

    private void Kkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
    }

    public void Kkkkkkkkkkkkkk(String s, String s1) {
    }

    public static CommonWebFragment Uuuuuu(String s, String s1) {
    }

    public void Wwwwwwwwwwwwww(Uri uri0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
    }

    static OnContentHeightListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonWebFragment commonWebFragment0) {
        return commonWebFragment0.gLQ;
    }

    static OnSetActivityTitleListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonWebFragment commonWebFragment0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonWebFragment commonWebFragment0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnContentHeightListener commonWebFragment$OnContentHeightListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSetActivityTitleListener commonWebFragment$OnSetActivityTitleListener0) {
    }

    protected void aRh() {
    }

    private void bQr() {
    }

    private Single bQs() {
    }

    public OnSetActivityTitleListener bQt() {
    }

    public OnContentHeightListener bQu() {
        return this.gLQ;
    }

    private void cO(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$9xvUePoJ3AdfG2moi_-9YVqZSFo(CommonWebFragment commonWebFragment0, Object object0) {
    }

    public static SingleSource lambda$FyjRiHOoOf2uT3Q7ihObRvG7pxk(CommonWebFragment commonWebFragment0, String s) {
    }

    public static void lambda$V_Hhwqo4inmbiM5P79kRlSsv32w(CommonWebFragment commonWebFragment0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$_yta6zW9RBJpa6b27yfvbS7SpPk(CommonWebFragment commonWebFragment0, String s, SingleEmitter singleEmitter0) {
    }

    private boolean mA(String s) {
    }

    private SingleSource mB(String s) throws Exception {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.CommonWebFragment._yta6zW9RBJpa6b27yfvbS7SpPk(this, s)).Wwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
    }

    protected void my(String s) {
    }

    public void mz(String s) {
        this.bOO = s;
        this.Jn();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        if((context0 instanceof OnFragmentInteractionListener)) {
            this.gLO = (OnFragmentInteractionListener)context0;
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public void onDestroyView() {
        this.mCompositeDisposable.dispose();
        super.onDestroyView();
        this.bQr();
        this.bOP = null;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.gLO = null;
    }

    class com.dji.industry.pilot.view.web.CommonWebFragment.1 {
    }

}

