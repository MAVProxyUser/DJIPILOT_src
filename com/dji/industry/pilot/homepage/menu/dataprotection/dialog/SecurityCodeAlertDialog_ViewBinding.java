package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.view.View;

public class SecurityCodeAlertDialog_ViewBinding extends SecurityCodeDialog_ViewBinding {
    private SecurityCodeAlertDialog eIV;

    public SecurityCodeAlertDialog_ViewBinding(SecurityCodeAlertDialog securityCodeAlertDialog0) {
    }

    public SecurityCodeAlertDialog_ViewBinding(SecurityCodeAlertDialog securityCodeAlertDialog0, View view0) {
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog_ViewBinding
    public void unbind() {
        SecurityCodeAlertDialog securityCodeAlertDialog0 = this.eIV;
        if(securityCodeAlertDialog0 != null) {
            this.eIV = null;
            securityCodeAlertDialog0.mMessageView = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

