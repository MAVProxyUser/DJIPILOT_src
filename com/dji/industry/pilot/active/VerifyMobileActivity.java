package com.dji.industry.pilot.active;

import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.widget.Toolbar;
import butterknife.OnClick;
import com.dji.industry.pilot.playback.ThemedActivity;

public class VerifyMobileActivity extends ThemedActivity implements View {
    Toolbar mToolbar;
    Button mVerifyCaptchaBtn;
    EditText mVerifyCaptchaEdit;
    Button mVerifyConfirm;
    EditText mVerifyPhoneEdit;

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void O0000000(String s, String s1) {
    }

    private void Uk() {

        class com.dji.industry.pilot.active.VerifyMobileActivity.1 implements View.OnClickListener {
            final VerifyMobileActivity ctm;

            com.dji.industry.pilot.active.VerifyMobileActivity.1(VerifyMobileActivity verifyMobileActivity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
                this.ctm.finish();
            }
        }

    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void Wwwwwwwwwwwwww(int v, String s) {
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$View
    public void aA(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @OnClick({0x7F0A10A1})  // id:verify_captcha_btn
    public void onVerifyCaptchaBtnClicked() {
    }

    public void onVerifyConfirmClicked() {
    }
}

