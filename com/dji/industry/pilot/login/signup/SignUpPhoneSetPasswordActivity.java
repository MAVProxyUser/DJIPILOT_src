package com.dji.industry.pilot.login.signup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.Toolbar;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.UrlUtils;
import io.reactivex.disposables.Disposable;

public class SignUpPhoneSetPasswordActivity extends ThemedActivity implements TextWatcher, View {
    private Disposable csu;
    private String eOS;
    private String eOT;
    private String eOw;
    public static final String ePg;
    public static final String ePh;
    public static final String ePi;
    private String ePj;
    Presenter ePu;
    TextView mPasswordSureNoticeTv;
    ToggleButton mPsdAgainToggle;
    ToggleButton mPsdToggle;
    Button mSignUpConfirmPsdBtn;
    EditText mSignUpPsdAgainEdit;
    TextView mSignUpPsdAgainEditTips;
    EditText mSignUpPsdEdit;
    TextView mSignUpPsdEditTips;
    Toolbar mToolbar;

    private void EC() {
        this.mPasswordSureNoticeTv.setText(Html.fromHtml("By signing up, you agree to the <a href=\'file:///android_asset/htmls/en/terms_of_use.html\' style=\'text-decoration:none; color:#0000FF\'>User Agreement</a> and <a href=\'file:///android_asset/htmls/en/privacy_policy.html\' style=\'text-decoration:none; color:#0000FF\'>Privacy Policy</a>."));
        UrlUtils.Wwwwwwwwwwwwwwwww(this.mPasswordSureNoticeTv);
        this.mPsdToggle.setOnCheckedChangeListener(new -..Lambda.SignUpPhoneSetPasswordActivity.EwY_Gi5Z7FOC_YpQTBoILdLoLps(this));
        this.mPsdAgainToggle.setOnCheckedChangeListener(new -..Lambda.SignUpPhoneSetPasswordActivity.eMGXZAbAq3oA3We5-xTQKX_Ijt8(this));
    }

    private void Vm() {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        if(z) {
            this.mSignUpPsdEdit.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            return;
        }
        this.mSignUpPsdEdit.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
    }

    private void aD(android.view.View view0) {
    }

    private void aKl() {
    }

    private void aXp() {
    }

    private void aXr() {
    }

    private void aXx() {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    private void aqe() {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0070;  // layout:activity_sign_up_phone_set_password
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
        return true;
    }

    public static void lambda$35iBCikeCPvcBPyDi1_t4VwTWbo(SignUpPhoneSetPasswordActivity signUpPhoneSetPasswordActivity0, android.view.View view0) {
    }

    public static void lambda$EwY_Gi5Z7FOC_YpQTBoILdLoLps(SignUpPhoneSetPasswordActivity signUpPhoneSetPasswordActivity0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$eMGXZAbAq3oA3We5-xTQKX_Ijt8(SignUpPhoneSetPasswordActivity signUpPhoneSetPasswordActivity0, CompoundButton compoundButton0, boolean z) {
    }

    public void onClickConfirmPasswordBtn() {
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

