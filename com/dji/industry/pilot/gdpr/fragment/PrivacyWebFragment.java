package com.dji.industry.pilot.gdpr.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.view.web.CommonWebFragment.BaseWebViewClient;
import com.dji.industry.pilot.view.web.CommonWebFragment;

public class PrivacyWebFragment extends CommonWebFragment {
    class AuthWebClient extends BaseWebViewClient {
        final PrivacyWebFragment eEb;

        private AuthWebClient(PrivacyWebFragment privacyWebFragment0) {
        }

        AuthWebClient(PrivacyWebFragment privacyWebFragment0, com.dji.industry.pilot.gdpr.fragment.PrivacyWebFragment.1 privacyWebFragment$10) {
        }

        @Override  // com.dji.industry.pilot.view.web.CommonWebFragment$BaseWebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        }
    }

    public interface WebViewInitCallback {
        void initCompleted();
    }

    private WebViewInitCallback eEa;

    private void Kkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.getActivity().finish();
    }

    public static PrivacyWebFragment Ooooooo(String s, String s1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebViewInitCallback privacyWebFragment$WebViewInitCallback0) {
        this.eEa = privacyWebFragment$WebViewInitCallback0;
    }

    @Override  // com.dji.industry.pilot.view.web.CommonWebFragment
    public void aRh() {
        this.bOq.setWebViewClient(new AuthWebClient(this, null));
    }

    public void iy(String s) {
    }

    private boolean iz(String s) {
    }

    public static void lambda$n6A-nk0RMsh7yNx1vMg-80kWN1M(PrivacyWebFragment privacyWebFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pilot.view.web.CommonWebFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.view.web.CommonWebFragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
    }

    class com.dji.industry.pilot.gdpr.fragment.PrivacyWebFragment.1 {
    }

}

