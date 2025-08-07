package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.active.ActivateUtils;
import com.dji.active.R.id;
import com.dji.active.R.string;
import dji.publics.DJIObject.ActivateAction;
import java.util.Locale;

public class ActivateTermsOfUseView extends ActivateBaseView implements View.OnClickListener {
    private static final String TAG;
    private String bMA;
    private String bMB;
    private boolean bMC;
    private WebView bMh;
    private RelativeLayout bMi;
    private RelativeLayout bMj;
    private TextView bMk;
    private TextView bMl;
    private TextView bMm;
    private TextView bMn;
    private CheckBox bMo;
    private String bMp;
    private String bMq;
    private String bMr;
    private String bMs;
    private String bMt;
    private String bMu;
    private String bMv;
    private String bMw;
    private String bMx;
    private String bMy;
    private String bMz;

    public ActivateTermsOfUseView(Context context0) {
    }

    public ActivateTermsOfUseView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateTermsOfUseView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.bMh = null;
        this.bMp = "file:///android_asset/";
        this.bMq = this.bMp + "htmls/dji_usa_hardware_tos_2.0.html";
        this.bMr = this.bMp + "htmls/zh/active_product_terms.html";
        this.bMs = this.bMp + "htmls/en/active_product_terms.html";
        this.bMt = this.bMp + "htmls/ja/active_product_terms.html";
        this.bMu = this.bMp + "htmls/fr/active_product_terms.html";
        this.bMv = this.bMp + "htmls/privacy_policy.html";
        this.bMw = this.bMp + "htmls/zh/privacy_policy.html";
        this.bMx = this.bMp + "htmls/en/privacy_policy.html";
        this.bMy = this.bMp + "htmls/ja/privacy_policy.html";
        this.bMz = this.bMp + "htmls/fr/privacy_policy.html";
        this.bMA = this.bMp + "active/goggles_tou_en.html";
        this.bMB = this.bMp + "active/goggles_tou_cn.html";
        this.bMC = false;
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FJ() {
        return false;
    }

    private void IN() {
        if(ActivateUtils.Illllllllllllllll(this.getContext())) {
            ActivateUtils.log("term j");
            this.bMq = this.bMt;
            this.bMv = this.bMy;
            ActivateDataManager.getInstance().ay("1.0");
            ActivateDataManager.getInstance().ax("1.1");
        }
        else if(ActivateUtils.Illlllllllllllll(this.getContext())) {
            ActivateUtils.log("term c");
            String s = Locale.getDefault().getCountry();
            if(!"CN".equals(s) && !"TW".equals(s)) {
                ActivateUtils.log("term c e");
                this.bMq = this.bMs;
                this.bMv = this.bMx;
                ActivateDataManager.getInstance().ay("3.0");
                ActivateDataManager.getInstance().ax("1.1");
            }
            else {
                this.bMq = this.bMr;
                this.bMv = this.bMw;
                ActivateDataManager.getInstance().ay("1.1");
                ActivateDataManager.getInstance().ax("2.0");
            }
        }
        else {
            if(ActivateUtils.Illllllllllllll(this.getContext())) {
                ActivateUtils.log("term f");
                this.bMq = this.bMu;
                this.bMv = this.bMz;
            }
            else {
                ActivateUtils.log("term e");
                this.bMq = this.bMs;
                this.bMv = this.bMx;
            }
            ActivateDataManager.getInstance().ay("3.0");
            ActivateDataManager.getInstance().ax("1.1");
        }
        ActivateDataManager.getInstance().q(true);
        if(ActivateDataManager.getInstance().IA()) {
            ActivateUtils.log("term g");
            if(ActivateUtils.Illlllllllllllll(this.getContext())) {
                ActivateUtils.log("term g c");
                this.bMq = this.bMB;
                return;
            }
            ActivateUtils.log("term g c");
            this.bMq = this.bMA;
        }
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateTermsOfUseView activateTermsOfUseView0) {
    }

    static WebView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateTermsOfUseView activateTermsOfUseView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateTermsOfUseView activateTermsOfUseView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateTermsOfUseView activateTermsOfUseView0, boolean z) {
        activateTermsOfUseView0.bMC = z;
        return z;
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.active.ui.ActivateTermsOfUseView.1 extends WebViewClient {
            final ActivateTermsOfUseView bMD;

            com.dji.active.ui.ActivateTermsOfUseView.1(ActivateTermsOfUseView activateTermsOfUseView0) {
            }

            @Override  // android.webkit.WebViewClient
            public void onPageFinished(WebView webView0, String s) {
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
            }
        }


        class com.dji.active.ui.ActivateTermsOfUseView.2 implements CompoundButton.OnCheckedChangeListener {
            final ActivateTermsOfUseView bMD;

            com.dji.active.ui.ActivateTermsOfUseView.2(ActivateTermsOfUseView activateTermsOfUseView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        if(v == id.active_terms_of_use) {
            this.bMh.loadUrl(this.bMq);
            this.bMi.setVisibility(0);
            this.bMj.setVisibility(4);
            this.bMm.setText(string.active_terms_short);
            this.bMC = true;
            return;
        }
        if(v == id.active_privacy_policy) {
            this.bMh.loadUrl(this.bMv);
            this.bMi.setVisibility(4);
            this.bMj.setVisibility(0);
            this.bMm.setText(string.active_privacy_policy_short);
            this.bMC = true;
            return;
        }
        if(v == id.fly_unlimit_legal_agreement_agree && (this.bMo.isChecked())) {
            this.bJH.Ht();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent3MainThread(ActivateAction activateAction0) {
    }
}

