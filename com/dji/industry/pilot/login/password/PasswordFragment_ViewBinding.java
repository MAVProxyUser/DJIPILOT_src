package com.dji.industry.pilot.login.password;

import android.view.View;
import butterknife.Unbinder;

public class PasswordFragment_ViewBinding implements Unbinder {
    private PasswordFragment ePo;

    public PasswordFragment_ViewBinding(PasswordFragment passwordFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        PasswordFragment passwordFragment0 = this.ePo;
        if(passwordFragment0 != null) {
            this.ePo = null;
            passwordFragment0.mSignUpAgreement = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

