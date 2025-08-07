package com.dji.industry.pilot.login.signup;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.login.BaseLoginFragment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

public class SignUpByMobileInPadFragment extends BaseLoginFragment implements TextWatcher, View {
    private Disposable csu;
    private static final String eOR;
    private SignUpCallback ePt;
    Presenter ePu;
    TextView mSignUpAgreementTips;
    EditText mSignUpCaptchaEdit;
    TextView mSignUpCaptchaTips;
    Button mSignUpConfirmBtn;
    Button mSignUpGetCaptchaBtn;
    EditText mSignUpPasswordAgainEdit;
    EditText mSignUpPasswordEdit;
    EditText mSignUpPhoneEdit;
    ImageView mSignUpPhoneEditClear;
    TextView mSignUpPhoneEditTips;
    TextView mSignUpPsdAgainEditTips;
    ToggleButton mSignUpPsdAgainToggle;
    TextView mSignUpPsdEditTips;
    TextView mSignUpPsdNoticeTips;
    ToggleButton mSignUpPsdToggle;

    private void EC() {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        this.hideLoadingDialog();
        this.mSignUpConfirmBtn.setEnabled(true);
        if(z) {
            ToastBox.iT(0x7F111EB3);  // string:tip_account_register_success "Account registered successfully."
            this.onClickGotoLogin();
        }
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        if(!z) {
            return;
        }
        ToastBox.iT(0x7F111EB6);  // string:tip_sms_already_send "Verification code sent to your phone."
        this.mSignUpGetCaptchaBtn.setEnabled(false);
        this.csu = Observable.intervalRange(0L, 60L, 0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.eiu()).doOnTerminate(new Action() {
            final SignUpByMobileInPadFragment ePB;

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }).subscribe(new Consumer() {
            final SignUpByMobileInPadFragment ePB;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    public static SignUpByMobileInPadFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpCallback signUpCallback0) {
    }

    private void aXp() {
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

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.login.BaseLoginFragment
    public String getTitle() {
        return "DJI Account Registration";
    }

    public static void lambda$BXASyKkYXk14ROZghGmsV_35VCw(SignUpByMobileInPadFragment signUpByMobileInPadFragment0, CompoundButton compoundButton0, boolean z) {
        signUpByMobileInPadFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public static void lambda$rizFspNCw9avm9gBU3zKjsoMGZ0(SignUpByMobileInPadFragment signUpByMobileInPadFragment0, CompoundButton compoundButton0, boolean z) {
    }

    public void onClickConfirm() {
    }

    public void onClickGetCaptcha() {
    }

    public void onClickGotoLogin() {
    }

    public void onClockEditClearBtn() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        DaggerSignUpComponent.aXz().Illlllllllllllllllllllllllll(((AppActivity)this.getActivity()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SignUpModule(this)).aXA().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
        this.ePu.onStop();
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        super.onDestroyView();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

