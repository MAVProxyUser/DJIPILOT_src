package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;
import com.dji.active.R.id;
import com.dji.active.R.layout;
import com.dji.active.R.string;
import dji.publics.DJIObject.ActivateAction;

public class ActivateIndustryTermOfUseView extends ActivateBaseView implements View.OnClickListener {
    public static class MyWebView extends WebView {
        public interface OnTopOrBottomListener {
            void IQ();

            void IR();
        }

        private OnTopOrBottomListener bLk;

        public MyWebView(Context context0) {
            super(context0);
        }

        public MyWebView(Context context0, AttributeSet attributeSet0) {
        }

        public MyWebView(Context context0, AttributeSet attributeSet0, int v) {
        }

        public OnTopOrBottomListener getOnTopOrBottomListener() {
        }

        @Override  // android.webkit.WebView
        protected void onOverScrolled(int v, int v1, boolean z, boolean z1) {
        }

        public void setOnTopOrBottomListener(OnTopOrBottomListener activateIndustryTermOfUseView$MyWebView$OnTopOrBottomListener0) {
            this.bLk = activateIndustryTermOfUseView$MyWebView$OnTopOrBottomListener0;
        }
    }

    private MyWebView bLd;
    private final String bLe;
    private final String bLf;
    private final String bLg;
    private final String bLh;
    private String bLi;
    private Button mNextButton;
    private TextView mTitleView;

    public ActivateIndustryTermOfUseView(Context context0) {
    }

    public ActivateIndustryTermOfUseView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateIndustryTermOfUseView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.bLe = "file:///android_asset/htmls/zh/active_product_terms3.0.html";
        this.bLf = "file:///android_asset/htmls/en/active_product_terms3.0.html";
        this.bLg = "file:///android_asset/htmls/jp/active_product_terms3.0.html";
        this.bLh = "file:///android_asset/htmls/fr/active_product_terms3.0.html";
        this.bLi = "file:///android_asset/htmls/en/active_product_terms3.0.html";
        ActivateIndustryTermOfUseView.inflate(context0, layout.activate_industry_term_of_use_layout, this);
        this.bLd = (MyWebView)this.findViewById(id.web_view);
        this.mNextButton = (Button)this.findViewById(id.btn_activate_statement_continue);
        this.mTitleView = (TextView)this.findViewById(id.activate_statement_product_name);
        this.mTitleView.setText(string.active_terms);
        this.IN();
    }

    private void IN() {

        class com.dji.active.ui.ActivateIndustryTermOfUseView.1 extends WebViewClient {
            final ActivateIndustryTermOfUseView bLj;

            com.dji.active.ui.ActivateIndustryTermOfUseView.1() {
                ActivateIndustryTermOfUseView.this = activateIndustryTermOfUseView0;
                super();
            }

            @Override  // android.webkit.WebViewClient
            public void onPageFinished(WebView webView0, String s) {
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
                webView0.loadUrl(s);
                return true;
            }
        }


        class com.dji.active.ui.ActivateIndustryTermOfUseView.2 implements OnTopOrBottomListener {
            final ActivateIndustryTermOfUseView bLj;

            com.dji.active.ui.ActivateIndustryTermOfUseView.2(ActivateIndustryTermOfUseView activateIndustryTermOfUseView0) {
            }

            @Override  // com.dji.active.ui.ActivateIndustryTermOfUseView$MyWebView$OnTopOrBottomListener
            public void IQ() {
            }

            @Override  // com.dji.active.ui.ActivateIndustryTermOfUseView$MyWebView$OnTopOrBottomListener
            public void IR() {
                if(ActivateIndustryTermOfUseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLj).getUrl().contains(ActivateIndustryTermOfUseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLj))) {
                    ActivateIndustryTermOfUseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLj).setEnabled(true);
                    ActivateIndustryTermOfUseView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLj).setText(string.active_terms_readandagree);
                }
            }
        }

    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryTermOfUseView activateIndustryTermOfUseView0) {
        return activateIndustryTermOfUseView0.mNextButton;
    }

    static MyWebView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryTermOfUseView activateIndustryTermOfUseView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryTermOfUseView activateIndustryTermOfUseView0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent3MainThread(ActivateAction activateAction0) {
    }
}

