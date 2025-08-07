package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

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
import com.dji.industry.pandora.uikit.widget.EditText.OnRightDrawableClickListener;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.homepage.menu.dataprotection.views.DeviceInfoView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class SetLocalSecurityCodeFragment extends BaseSecurityCodeFragment implements OnRightDrawableClickListener, KeyView {
    private KeyPresenter drg;
    private DJIKey eJT;
    private DJIKey eJo;
    TextView mAccountTv;
    View mAccountWrapper;
    private CompositeDisposable mCompositeDisposable;
    AppCompatButton mConfirmBtn;
    DeviceInfoView mDeviceInfoView;
    AppCompatTextView mErrorTv;
    EditText mSecurityCodeAgainEditText;
    EditText mSecurityCodeEditText;
    EditText mUsernameEditText;
    AppCompatTextView mUsernameErrorTv;
    private TextWatcher rx;

    private void K(Boolean boolean0) throws Exception {
    }

    private void Ssssssss(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.EditText$OnRightDrawableClickListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, Drawable drawable0) {
    }

    private void aB(View view0) {
    }

    private void aTz() {
    }

    protected void asD() {
    }

    private void clearError() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$OhBVP97_akdmcUVeDF4fu3WcGjg(SetLocalSecurityCodeFragment setLocalSecurityCodeFragment0, View view0) {
    }

    public static void lambda$SeExYfrBH00okEbuSk5n7VKZYQ0(SetLocalSecurityCodeFragment setLocalSecurityCodeFragment0, Throwable throwable0) {
        setLocalSecurityCodeFragment0.Ssssssss(throwable0);
    }

    public static void lambda$VekGIQJli9WkT8Zo-OV5pbTfggk(SetLocalSecurityCodeFragment setLocalSecurityCodeFragment0, Boolean boolean0) {
    }

    public void onClickView(View view0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public void onDestroyView() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDestroyView();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.homepage.menu.dataprotection.fragments.SetLocalSecurityCodeFragment.1 implements TextWatcher {
        final SetLocalSecurityCodeFragment eJU;

        com.dji.industry.pilot.homepage.menu.dataprotection.fragments.SetLocalSecurityCodeFragment.1(SetLocalSecurityCodeFragment setLocalSecurityCodeFragment0) {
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

