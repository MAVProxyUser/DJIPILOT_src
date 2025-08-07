package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class DataProtectionTermsFragment_ViewBinding implements Unbinder {
    private DataProtectionTermsFragment eJH;
    private View eJI;

    public DataProtectionTermsFragment_ViewBinding(DataProtectionTermsFragment dataProtectionTermsFragment0, View view0) {
        this.eJH = dataProtectionTermsFragment0;
        dataProtectionTermsFragment0.mWebContainer = (FrameLayout)Utils.findRequiredViewAsType(view0, 0x7F0A1115, "field \'mWebContainer\'", FrameLayout.class);  // id:web_fragment
        View view1 = Utils.findRequiredView(view0, 0x7F0A09B5, "field \'mOpenButton\' and method \'onViewClick\'");  // id:open_security_code_btn
        dataProtectionTermsFragment0.mOpenButton = (Button)Utils.castView(view1, 0x7F0A09B5, "field \'mOpenButton\'", Button.class);  // id:open_security_code_btn
        this.eJI = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(dataProtectionTermsFragment0) {
            final DataProtectionTermsFragment eJJ;
            final DataProtectionTermsFragment_ViewBinding eJK;

            {
                DataProtectionTermsFragment_ViewBinding.this = dataProtectionTermsFragment_ViewBinding0;
                this.eJJ = dataProtectionTermsFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        DataProtectionTermsFragment dataProtectionTermsFragment0 = this.eJH;
        if(dataProtectionTermsFragment0 != null) {
            this.eJH = null;
            dataProtectionTermsFragment0.mWebContainer = null;
            dataProtectionTermsFragment0.mOpenButton = null;
            this.eJI.setOnClickListener(null);
            this.eJI = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

