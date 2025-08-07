package com.dji.industry.pilot.login.singin;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class SignInFragment_ViewBinding implements Unbinder {
    private SignInFragment eQj;
    private View eQk;
    private View eQl;
    private View eQm;
    private View eQn;
    private View eQo;

    public SignInFragment_ViewBinding(SignInFragment signInFragment0, View view0) {
        this.eQj = signInFragment0;
        signInFragment0.mPhoneOrEmailEdit = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0E18, "field \'mPhoneOrEmailEdit\'", EditText.class);  // id:sign_in_account
        signInFragment0.mPasswordEdit = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0E1D, "field \'mPasswordEdit\'", EditText.class);  // id:sign_in_password
        View view1 = Utils.findRequiredView(view0, 0x7F0A0E1B, "field \'mForgetBtn\' and method \'onForgetPasswordBtnClick\'");  // id:sign_in_forget_password
        signInFragment0.mForgetBtn = (Button)Utils.castView(view1, 0x7F0A0E1B, "field \'mForgetBtn\'", Button.class);  // id:sign_in_forget_password
        this.eQk = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(signInFragment0) {
            final SignInFragment eQp;
            final SignInFragment_ViewBinding eQq;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0E1A, "field \'mSignInBtn\' and method \'onSignInBtnClick\'");  // id:sign_in_btn
        signInFragment0.mSignInBtn = (Button)Utils.castView(view2, 0x7F0A0E1A, "field \'mSignInBtn\'", Button.class);  // id:sign_in_btn
        this.eQl = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(signInFragment0) {
            final SignInFragment eQp;
            final SignInFragment_ViewBinding eQq;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eQp.onSignInBtnClick();
            }
        });
        signInFragment0.mSignInAgreement = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0E1C, "field \'mSignInAgreement\'", TextView.class);  // id:sign_in_login_tips
        signInFragment0.mVerifyCodeView = Utils.findRequiredView(view0, 0x7F0A0E1F, "field \'mVerifyCodeView\'");  // id:sign_in_verify_code
        View view3 = Utils.findRequiredView(view0, 0x7F0A0E20, "field \'mVerifyCodeIv\' and method \'onClickGetCaptcha\'");  // id:sign_in_verify_code_btn
        signInFragment0.mVerifyCodeIv = (ImageView)Utils.castView(view3, 0x7F0A0E20, "field \'mVerifyCodeIv\'", ImageView.class);  // id:sign_in_verify_code_btn
        this.eQm = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(signInFragment0) {
            final SignInFragment eQp;
            final SignInFragment_ViewBinding eQq;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        signInFragment0.mVerifyCodeEdit = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0E21, "field \'mVerifyCodeEdit\'", EditText.class);  // id:sign_in_verify_code_edit
        signInFragment0.mVerifyCodeEditTips = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0E22, "field \'mVerifyCodeEditTips\'", TextView.class);  // id:sign_in_verify_code_edit_tips
        View view4 = Utils.findRequiredView(view0, 0x7F0A0E19, "field \'mPhoneOrEmailEditClear\' and method \'onClockEditClearBtn\'");  // id:sign_in_account_edit_clear
        signInFragment0.mPhoneOrEmailEditClear = (ImageView)Utils.castView(view4, 0x7F0A0E19, "field \'mPhoneOrEmailEditClear\'", ImageView.class);  // id:sign_in_account_edit_clear
        this.eQn = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(signInFragment0) {
            final SignInFragment eQp;
            final SignInFragment_ViewBinding eQq;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        signInFragment0.mPasswordEditToggle = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A0E1E, "field \'mPasswordEditToggle\'", ToggleButton.class);  // id:sign_in_password_toggle
        View view5 = Utils.findRequiredView(view0, 0x7F0A0E24, "method \'onSignUpBtnClick\'");  // id:sign_up_btn
        this.eQo = view5;
        view5.setOnClickListener(new DebouncingOnClickListener(signInFragment0) {
            final SignInFragment eQp;
            final SignInFragment_ViewBinding eQq;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

