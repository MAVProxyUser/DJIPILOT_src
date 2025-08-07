package com.dji.industry.pilot.homepage.menu.dataprotection.views;

import android.view.View;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SecurityCodeSwitchCell_ViewBinding implements Unbinder {
    private SecurityCodeSwitchCell eKa;

    public SecurityCodeSwitchCell_ViewBinding(SecurityCodeSwitchCell securityCodeSwitchCell0) {
        this(securityCodeSwitchCell0, securityCodeSwitchCell0);
    }

    public SecurityCodeSwitchCell_ViewBinding(SecurityCodeSwitchCell securityCodeSwitchCell0, View view0) {
        this.eKa = securityCodeSwitchCell0;
        securityCodeSwitchCell0.mToggleButton = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A0F90, "field \'mToggleButton\'", ToggleButton.class);  // id:toggle_switcher
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        SecurityCodeSwitchCell securityCodeSwitchCell0 = this.eKa;
        if(securityCodeSwitchCell0 != null) {
            this.eKa = null;
            securityCodeSwitchCell0.mToggleButton = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

