package com.dji.industry.pilot.login.password;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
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
import io.reactivex.disposables.Disposable;

public class NewMobilePasswordActivity extends ThemedActivity implements TextWatcher, View {
    private Disposable csu;
    private String eOS;
    private String eOT;
    Presenter eOU;
    private String eOw;
    public static final String ePg;
    public static final String ePh;
    public static final String ePi;
    private String ePj;
    EditText mNewPsdAgainEdit;
    TextView mNewPsdAgainEditTips;
    Button mNewPsdConfirmPsdBtn;
    EditText mNewPsdEdit;
    TextView mNewPsdEditTips;
    ToggleButton mPsdAgainToggle;
    ToggleButton mPsdToggle;
    Toolbar mToolbar;

    private void EC() {
        this.mPsdToggle.setOnCheckedChangeListener(new -..Lambda.NewMobilePasswordActivity.sU78VFYV9aQf7LfixjDfZYfEvDA(this));
        this.mPsdAgainToggle.setOnCheckedChangeListener(new -..Lambda.NewMobilePasswordActivity.8FMlFAruUMjQiJDPMutpj0bMQcI(this));
    }

    private void Vm() {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.industry.pilot.login.password.ForgotPasswordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        if(z) {
            this.mNewPsdEdit.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            return;
        }
        this.mNewPsdEdit.setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, String s2) {
    }

    private void aD(android.view.View view0) {
        this.onBackPressed();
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
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    public static void lambda$8FMlFAruUMjQiJDPMutpj0bMQcI(NewMobilePasswordActivity newMobilePasswordActivity0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$8dkaySHFzGSnk261WHy--R4cxX0(NewMobilePasswordActivity newMobilePasswordActivity0, android.view.View view0) {
    }

    public static void lambda$sU78VFYV9aQf7LfixjDfZYfEvDA(NewMobilePasswordActivity newMobilePasswordActivity0, CompoundButton compoundButton0, boolean z) {
        newMobilePasswordActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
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

