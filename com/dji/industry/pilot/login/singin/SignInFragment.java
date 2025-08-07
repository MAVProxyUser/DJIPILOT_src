package com.dji.industry.pilot.login.singin;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.OnClick;
import com.dji.industry.pilot.login.BaseLoginFragment;

public class SignInFragment extends BaseLoginFragment implements TextWatcher, View {
    public static final String TAG;
    Presenter eQf;
    private SignInCallback eQg;
    private boolean eQh;
    private String eQi;
    Button mForgetBtn;
    EditText mPasswordEdit;
    ToggleButton mPasswordEditToggle;
    EditText mPhoneOrEmailEdit;
    ImageView mPhoneOrEmailEditClear;
    TextView mSignInAgreement;
    Button mSignInBtn;
    EditText mVerifyCodeEdit;
    TextView mVerifyCodeEditTips;
    ImageView mVerifyCodeIv;
    android.view.View mVerifyCodeView;

    public SignInFragment() {
        this.eQh = false;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        if(z) {
            this.mPasswordEdit.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            return;
        }
        this.mPasswordEdit.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInCallback signInCallback0) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$View
    public void aXJ() {
    }

    public static SignInFragment aXK() {
    }

    private void aXL() {
        if(!TextUtils.isEmpty(this.mPhoneOrEmailEdit.getText())) {
            this.mPhoneOrEmailEdit.setHint("");
        }
        else if(TextUtils.isEmpty(this.mPhoneOrEmailEdit.getHint())) {
            this.mPhoneOrEmailEdit.setHint("Enter phone number or email address.");
        }
        if(!TextUtils.isEmpty(this.mPasswordEdit.getText())) {
            this.mPasswordEdit.setHint("");
            return;
        }
        if(TextUtils.isEmpty(this.mPasswordEdit.getHint())) {
            this.mPasswordEdit.setHint("Password");
        }
    }

    private void aXM() {
    }

    private void aXN() {
    }

    private void aXp() {
    }

    private void aXr() {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    private void clearListener() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.login.BaseLoginFragment
    public String getTitle() {
    }

    private void hd(boolean z) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$View
    public void he(boolean z) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$View
    public void hf(boolean z) {
    }

    private boolean jf(String s) {
    }

    private boolean jg(String s) {
    }

    public static void lambda$SVIXYEoNTJ4aySvUWNLSnZrxc7o(SignInFragment signInFragment0, CompoundButton compoundButton0, boolean z) {
    }

    public void onClickGetCaptcha() {
    }

    public void onClockEditClearBtn() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public void onForgetPasswordBtnClick() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    public void onSignInBtnClick() {
    }

    @OnClick({0x7F0A0E24})  // id:sign_up_btn
    public void onSignUpBtnClick() {
        SignInCallback signInCallback0 = this.eQg;
        if(signInCallback0 != null) {
            signInCallback0.Lllllllll(this.mPhoneOrEmailEdit.getText().toString(), this.mPasswordEdit.getText().toString());
        }
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

