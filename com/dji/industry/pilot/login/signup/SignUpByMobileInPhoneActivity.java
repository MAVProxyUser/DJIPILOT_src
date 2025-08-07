package com.dji.industry.pilot.login.signup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.Navigator;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

public class SignUpByMobileInPhoneActivity extends ThemedActivity implements TextWatcher, View {
    private Disposable csu;
    private static final String eOR;
    private String eOS;
    private String eOT;
    private static final String eOv;
    public static final int ePH;
    Presenter ePu;
    EditText mSignUpCaptchaEdit;
    TextView mSignUpCaptchaEditTips;
    Button mSignUpGetCaptchaBtn;
    EditText mSignUpPhoneEdit;
    ImageView mSignUpPhoneEditClear;
    TextView mSignUpPhoneEditTips;
    Button mSignUpVerifyBtn;
    Toolbar mToolbar;

    private void Vm() {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        this.hideLoadingDialog();
        this.mSignUpVerifyBtn.setEnabled(true);
        if(z) {
            Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "+86", this.eOS, this.eOT);
            return;
        }
        if(!TextUtils.isEmpty(s)) {
            this.mSignUpCaptchaEditTips.setText(s);
            this.mSignUpCaptchaEditTips.setVisibility(0);
        }
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {

        class com.dji.industry.pilot.login.signup.SignUpByMobileInPhoneActivity.1 implements Consumer {
            final SignUpByMobileInPhoneActivity ePI;

            com.dji.industry.pilot.login.signup.SignUpByMobileInPhoneActivity.1(SignUpByMobileInPhoneActivity signUpByMobileInPhoneActivity0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Long)object0));
            }
        }


        class com.dji.industry.pilot.login.signup.SignUpByMobileInPhoneActivity.2 implements Action {
            final SignUpByMobileInPhoneActivity ePI;

            com.dji.industry.pilot.login.signup.SignUpByMobileInPhoneActivity.2(SignUpByMobileInPhoneActivity signUpByMobileInPhoneActivity0) {
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
                if(this.ePI.mSignUpGetCaptchaBtn != null) {
                    this.ePI.mSignUpGetCaptchaBtn.setText(0x7F1117A9);  // string:request_captcha_again "Request Again"
                    this.ePI.mSignUpGetCaptchaBtn.setEnabled(true);
                }
            }
        }

    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    private void aXp() {
        this.mSignUpPhoneEdit.addTextChangedListener(this);
        this.mSignUpCaptchaEdit.addTextChangedListener(this);
    }

    public String aXq() {
    }

    private void aXr() {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    public void onClick(android.view.View view0) {
    }

    public void onClickGetCaptcha() {
    }

    public void onClickVerifyBtn() {
    }

    public void onClockEditClearBtn() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

