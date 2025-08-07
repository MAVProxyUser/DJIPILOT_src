package com.dji.industry.pilot.homepage.flightacademy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProviders;
import com.dji.industry.pilot.common.AppActivity;

public class FlightAcademyActivity extends AppActivity {
    public class AcademyWebViewClient extends WebViewClient {
        final FlightAcademyActivity eGD;

        @Override  // android.webkit.WebViewClient
        public void onPageFinished(WebView webView0, String s) {
        }

        @Override  // android.webkit.WebViewClient
        public void onReceivedError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceError webResourceError0) {
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
            return FlightAcademyActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity.this).Wwwwwwww(webResourceRequest0.getUrl()) ? true : super.shouldOverrideUrlLoading(webView0, webResourceRequest0);
        }

        @Override  // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        }
    }

    private WebView bOq;
    private ImageView eGA;
    private TextView eGB;
    private FlightAcademyViewModel eGC;
    private View eGz;
    private Button mRetryBtn;
    private Toolbar mToolbar;

    private void C(Boolean boolean0) {
    }

    private void E(View view0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0) {
    }

    static WebView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0) {
    }

    static Toolbar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0) {
        return flightAcademyActivity0.mToolbar;
    }

    static FlightAcademyViewModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAcademyActivity flightAcademyActivity0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JumpParamWrapper flightAcademyViewModel$JumpParamWrapper0) {
    }

    private void aSM() {
        this.eGC = (FlightAcademyViewModel)ViewModelProviders.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).Wwwwwwwwwwwwwwwww(FlightAcademyViewModel.class);
        this.eGC.aSS().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.FlightAcademyActivity.fGwxbP8esMN26mtqNsCwPfhkVy8(this));
        this.eGC.aSQ().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.FlightAcademyActivity.RNjAAITvSM-Vbc_PBTccgFEG_Mg(this));
        this.eGC.aSR().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new -..Lambda.FlightAcademyActivity.c62lbZrh59rPHYSXXS55rSlnemo(this));
    }

    private void aSN() {
    }

    private void aSO() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void iL(String s) {
        this.mToolbar.setVisibility(0);
        this.eGz.setVisibility(0);
        this.mRetryBtn.setVisibility(0);
        this.bOq.setVisibility(8);
        this.eGA.setImageResource(0x7F080252);  // drawable:faq_get_log_info_err
        this.eGB.setText(s);
    }

    private void iM(String s) {
    }

    private void initView() {
    }

    public static void lambda$RNjAAITvSM-Vbc_PBTccgFEG_Mg(FlightAcademyActivity flightAcademyActivity0, String s) {
    }

    public static void lambda$c62lbZrh59rPHYSXXS55rSlnemo(FlightAcademyActivity flightAcademyActivity0, Boolean boolean0) {
    }

    public static void lambda$fGwxbP8esMN26mtqNsCwPfhkVy8(FlightAcademyActivity flightAcademyActivity0, JumpParamWrapper flightAcademyViewModel$JumpParamWrapper0) {
    }

    public static void lambda$taGA2eRUkVFHpnXZZVdybOtkv5U(FlightAcademyActivity flightAcademyActivity0, View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }
}

