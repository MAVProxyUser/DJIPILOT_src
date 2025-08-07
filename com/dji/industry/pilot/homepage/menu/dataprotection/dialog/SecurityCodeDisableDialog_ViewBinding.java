package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.view.View;
import android.widget.TextView;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.EditText;

public class SecurityCodeDisableDialog_ViewBinding extends SecurityCodeDialog_ViewBinding {
    private SecurityCodeDisableDialog eJg;
    private View eJh;

    public SecurityCodeDisableDialog_ViewBinding(SecurityCodeDisableDialog securityCodeDisableDialog0) {
    }

    public SecurityCodeDisableDialog_ViewBinding(SecurityCodeDisableDialog securityCodeDisableDialog0, View view0) {
        super(securityCodeDisableDialog0, view0);
        this.eJg = securityCodeDisableDialog0;
        securityCodeDisableDialog0.mEditText = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0C46, "field \'mEditText\'", EditText.class);  // id:security_code_input
        securityCodeDisableDialog0.mErrorView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0390, "field \'mErrorView\'", TextView.class);  // id:error_tv
        View view1 = Utils.findRequiredView(view0, 0x7F0A045A, "method \'onClickForgetPassword\'");  // id:forget_password
        this.eJh = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(securityCodeDisableDialog0) {
            final SecurityCodeDisableDialog eJi;
            final SecurityCodeDisableDialog_ViewBinding eJj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog_ViewBinding
    public void unbind() {
    }
}

