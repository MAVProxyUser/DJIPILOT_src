package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class LocalForgetSecurityCodeFragment_ViewBinding implements Unbinder {
    private LocalForgetSecurityCodeFragment eJP;
    private View eJQ;

    public LocalForgetSecurityCodeFragment_ViewBinding(LocalForgetSecurityCodeFragment localForgetSecurityCodeFragment0, View view0) {

        class com.dji.industry.pilot.homepage.menu.dataprotection.fragments.LocalForgetSecurityCodeFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final LocalForgetSecurityCodeFragment eJR;
            final LocalForgetSecurityCodeFragment_ViewBinding eJS;

            com.dji.industry.pilot.homepage.menu.dataprotection.fragments.LocalForgetSecurityCodeFragment_ViewBinding.1(LocalForgetSecurityCodeFragment_ViewBinding localForgetSecurityCodeFragment_ViewBinding0, LocalForgetSecurityCodeFragment localForgetSecurityCodeFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eJR.onClickFormatEEMC();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

