package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class DataProtectionFragment extends BaseSecurityCodeFragment implements KeyView {
    private KeyPresenter drg;
    private DJIKey eJo;
    private CompositeDisposable mCompositeDisposable;

    public boolean aTt() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0128;  // layout:fragment_data_protection
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.fragments.BaseSecurityCodeFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

