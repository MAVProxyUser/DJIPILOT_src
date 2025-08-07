package com.dji.industry.pilot.login.signup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.login.BaseLoginFragment;

public class SignUpByEmailFragment extends BaseLoginFragment implements TextWatcher, View {
    private SignUpCallback ePt;
    Presenter ePu;
    EditText mSignUpCaptchaEdit;
    Button mSignUpConfirmBtn;
    EditText mSignUpEmailEdit;
    EditText mSignUpPasswordAgainEdit;
    EditText mSignUpPasswordEdit;
    ImageView mSignUpVerifyCodeBtn;

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        this.hideLoadingDialog();
        this.mSignUpConfirmBtn.setEnabled(true);
        if(z) {
            ToastBox.iT(0x7F111EB3);  // string:tip_account_register_success "Account registered successfully."
            this.onClickGotoLogin();
            return;
        }
        this.onClickGetCaptcha();
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    public static SignUpByEmailFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpCallback signUpCallback0) {
    }

    private void aXB() {
        this.mSignUpEmailEdit.removeTextChangedListener(this);
        this.mSignUpPasswordEdit.removeTextChangedListener(this);
        this.mSignUpPasswordAgainEdit.removeTextChangedListener(this);
        this.mSignUpCaptchaEdit.removeTextChangedListener(this);
    }

    private void aXp() {
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.login.BaseLoginFragment
    public String getTitle() {
    }

    public void onClickConfirm() {
    }

    public void onClickGetCaptcha() {
    }

    @OnClick({0x7F0A0E2A})  // id:sign_up_goto_login_btn
    public void onClickGotoLogin() {
        SignUpCallback signUpCallback0 = this.ePt;
        if(signUpCallback0 != null) {
            signUpCallback0.Llllllll(this.mSignUpEmailEdit.getText().toString(), this.mSignUpPasswordEdit.getText().toString());
        }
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

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

