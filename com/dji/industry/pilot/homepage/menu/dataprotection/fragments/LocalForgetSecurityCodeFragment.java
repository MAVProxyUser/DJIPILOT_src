package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import dji.common.flightcontroller.accesslocker.FormattingState;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class LocalForgetSecurityCodeFragment extends BaseSecurityCodeFragment implements KeyView {
    private KeyPresenter drg;
    private DJIKey eJL;
    private DJIKey eJM;
    private FormattingState eJN;
    private FormattingState eJO;
    private CompositeDisposable mCompositeDisposable;
    private CommonLoadingDialog mLoadingDialog;

    private static void Illlllllllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkk(DialogInterface dialogInterface0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecurityCodeDialog securityCodeDialog0) {
    }

    private void aTx() {
    }

    private void aTy() {
    }

    protected void asD() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void hideLoadingDialog() {
    }

    private boolean isShowLoadingDialog() {
        return this.mLoadingDialog != null && (this.mLoadingDialog.isShowing());
    }

    public static boolean lambda$2qIfSLJX-pPE4zf3CrNcdEPh7p4(LocalForgetSecurityCodeFragment localForgetSecurityCodeFragment0, SecurityCodeDialog securityCodeDialog0) {
    }

    public static void lambda$7ALHx0GWfa7LzrZZcs1Cix5cDGo(LocalForgetSecurityCodeFragment localForgetSecurityCodeFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$GZ48IIxUdcR0mv2pkrI_aV6GbVk(Boolean boolean0) {
    }

    public static void lambda$ievbRFfmQQw3Yvm7DlvvKKZWfGQ(Throwable throwable0) {
        LocalForgetSecurityCodeFragment.Illlllllllllllllllllllllllll(throwable0);
    }

    public void onClickFormatEEMC() {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.mCompositeDisposable = new CompositeDisposable();
        this.asD();
        return view0;
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public void onDestroyView() {
    }

    private void showLoadingDialog() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

