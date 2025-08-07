package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.view.View;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pilot.homepage.menu.dataprotection.views.SecurityCodeSwitchCell;

public class DataProtectionSettingFragment_ViewBinding implements Unbinder {
    private DataProtectionSettingFragment eJC;
    private View eJD;

    public DataProtectionSettingFragment_ViewBinding(DataProtectionSettingFragment dataProtectionSettingFragment0, View view0) {
        this.eJC = dataProtectionSettingFragment0;
        dataProtectionSettingFragment0.mOpenSecurityCodeSwitch = (SecurityCodeSwitchCell)Utils.findRequiredViewAsType(view0, 0x7F0A09B6, "field \'mOpenSecurityCodeSwitch\'", SecurityCodeSwitchCell.class);  // id:open_security_code_switch
        dataProtectionSettingFragment0.mExpandCollapseIv = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A039D, "field \'mExpandCollapseIv\'", ImageView.class);  // id:expand_collapse_iv
        View view1 = Utils.findRequiredView(view0, 0x7F0A0241, "method \'onViewClick\'");  // id:change_password_cell
        this.eJD = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(dataProtectionSettingFragment0) {
            final DataProtectionSettingFragment eJE;
            final DataProtectionSettingFragment_ViewBinding eJF;

            {
                DataProtectionSettingFragment_ViewBinding.this = dataProtectionSettingFragment_ViewBinding0;
                this.eJE = dataProtectionSettingFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

