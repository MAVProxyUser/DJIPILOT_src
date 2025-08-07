package com.dji.industry.pilot.login.password;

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
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.RegexUtils;
import com.dji.industry.pilot.playback.ThemedActivity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

public class ForgotMobilePasswordActivity extends ThemedActivity implements TextWatcher, View {
    private Disposable csu;
    private static final String eOR;
    private String eOS;
    private String eOT;
    Presenter eOU;
    EditText mForgotPsdCaptchaEdit;
    TextView mForgotPsdCaptchaEditTips;
    Button mForgotPsdGetCaptchaBtn;
    Button mForgotPsdNextBtn;
    EditText mForgotPsdPhoneEdit;
    ImageView mForgotPsdPhoneEditClear;
    TextView mForgotPsdPhoneEditTips;
    Toolbar mToolbar;

    private void Q(android.view.View view0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Vm() {
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setDisplayShowHomeEnabled(true);
            this.getSupportActionBar().setDisplayShowTitleEnabled(false);
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        this.mToolbar.setPopupTheme(this.bzv());
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.mToolbar.setNavigationOnClickListener(new -..Lambda.ForgotMobilePasswordActivity.Duc1xroMhlhnGNYMXiU_J-1ksfk(this));
        this.bxW();
        this.bxV();
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
        if(!z) {
            return;
        }
        ToastBox.iT(0x7F111EB6);  // string:tip_sms_already_send "Verification code sent to your phone."
        this.mForgotPsdGetCaptchaBtn.setEnabled(false);
        this.csu = Observable.intervalRange(0L, 60L, 0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.eiu()).doOnTerminate(new Action() {
            final ForgotMobilePasswordActivity eOV;

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }).subscribe(new Consumer() {
            final ForgotMobilePasswordActivity eOV;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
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

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    public static void lambda$Duc1xroMhlhnGNYMXiU_J-1ksfk(ForgotMobilePasswordActivity forgotMobilePasswordActivity0, android.view.View view0) {
    }

    public void onClickGetCaptcha() {
    }

    @OnClick({0x7F0A0463})  // id:fpsd_mobile_next
    public void onClickNextBtn() {
        AndUtil.Kkkkkkkkkkkkkkkkkkkk(this);
        String s = this.mForgotPsdPhoneEdit.getText().toString().trim();
        if(!RegexUtils.dN(s)) {
            this.mForgotPsdPhoneEditTips.setVisibility(0);
            return;
        }
        this.mForgotPsdPhoneEditTips.setVisibility(8);
        if(s.startsWith("+86")) {
            s = s.replace("+86", "");
        }
        String s1 = this.mForgotPsdCaptchaEdit.getText().toString().trim();
        if(TextUtils.isEmpty(s1)) {
            this.mForgotPsdCaptchaEditTips.setVisibility(0);
            return;
        }
        this.mForgotPsdCaptchaEditTips.setVisibility(8);
        this.showLoadingDialog();
        this.mForgotPsdNextBtn.setEnabled(false);
        this.eOS = s;
        this.eOT = s1;
        this.eOU.Wwwwwwww("+86", s, s1);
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

