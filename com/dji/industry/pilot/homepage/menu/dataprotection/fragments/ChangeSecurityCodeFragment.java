package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.EditText.OnRightDrawableClickListener;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class ChangeSecurityCodeFragment extends BaseSecurityCodeFragment implements OnRightDrawableClickListener, KeyView {
    private KeyPresenter drg;
    private DJIKey eJn;
    private DJIKey eJt;
    TextView mAccountTv;
    View mAccountWrapper;
    AppCompatButton mCancelBtn;
    AppCompatButton mChangeSecurityCodeBtn;
    private CompositeDisposable mCompositeDisposable;
    AppCompatTextView mErrorTv;
    EditText mNewSecurityCodeAgainEditText;
    EditText mNewSecurityCodeEditText;
    EditText mOldSecurityCodeEditText;
    AppCompatTextView mOldSecurityCodeErrorTv;
    EditText mUsernameEditText;
    AppCompatTextView mUsernameErrorTv;
    private TextWatcher rx;

    private void J(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private void Sssssssss(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.EditText$OnRightDrawableClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, Drawable drawable0) {
    }

    private void aB(View view0) {
    }

    private void aTr() {
    }

    private void aTs() {
    }

    protected void asD() {
    }

    private void clearError() {
        this.mUsernameErrorTv.setVisibility(8);
        this.mErrorTv.setVisibility(8);
        this.mOldSecurityCodeErrorTv.setVisibility(8);
        this.mUsernameEditText.setErrorState(false);
        this.mOldSecurityCodeEditText.setErrorState(false);
        this.mNewSecurityCodeEditText.setErrorState(false);
        this.mNewSecurityCodeAgainEditText.setErrorState(false);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$0qsUho7UIQ_gLsD18lcKGiMZzbM(ChangeSecurityCodeFragment changeSecurityCodeFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$COBQQQLLZd8ke2vZ1hvKQIz3ucs(ChangeSecurityCodeFragment changeSecurityCodeFragment0, Throwable throwable0) {
    }

    public static void lambda$bzrAvU_2GG8I7m9RNOl8P4rMF1E(ChangeSecurityCodeFragment changeSecurityCodeFragment0, View view0) {
        changeSecurityCodeFragment0.aB(view0);
    }

    public static void lambda$fsTVWfX3YXtG3JpQcQSTFT1H1Vw(ChangeSecurityCodeFragment changeSecurityCodeFragment0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public void onDestroyView() {
    }

    @OnClick({0x7F0A0242, 0x7F0A0226})  // id:change_security_code_btn
    public void onViewClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0226: {  // id:cancel
                if(this.getFragmentManager() != null) {
                    this.getFragmentManager().popBackStackImmediate();
                }
                return;
            }
            case 0x7F0A0242: {  // id:change_security_code_btn
                this.aTr();
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.homepage.menu.dataprotection.fragments.ChangeSecurityCodeFragment.1 implements TextWatcher {
        final ChangeSecurityCodeFragment eJu;

        com.dji.industry.pilot.homepage.menu.dataprotection.fragments.ChangeSecurityCodeFragment.1() {
            ChangeSecurityCodeFragment.this = changeSecurityCodeFragment0;
            super();
        }

        @Override  // android.text.TextWatcher
        public void afterTextChanged(Editable editable0) {
        }

        @Override  // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }

        @Override  // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        }
    }

}

