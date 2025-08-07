package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.view.View;
import android.widget.TextView;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.EditText;

public class SecurityCodeVerifyDialog_ViewBinding extends SecurityCodeDialog_ViewBinding {
    private View eJh;
    private SecurityCodeVerifyDialog eJq;

    public SecurityCodeVerifyDialog_ViewBinding(SecurityCodeVerifyDialog securityCodeVerifyDialog0) {
    }

    public SecurityCodeVerifyDialog_ViewBinding(SecurityCodeVerifyDialog securityCodeVerifyDialog0, View view0) {
        super(securityCodeVerifyDialog0, view0);
        this.eJq = securityCodeVerifyDialog0;
        securityCodeVerifyDialog0.mSnView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0E46, "field \'mSnView\'", TextView.class);  // id:sn_tv
        securityCodeVerifyDialog0.mUsernameView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1083, "field \'mUsernameView\'", TextView.class);  // id:user_tv
        securityCodeVerifyDialog0.mEditText = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0C46, "field \'mEditText\'", EditText.class);  // id:security_code_input
        securityCodeVerifyDialog0.mErrorView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0390, "field \'mErrorView\'", TextView.class);  // id:error_tv
        View view1 = Utils.findRequiredView(view0, 0x7F0A045A, "method \'onClickForgetPassword\'");  // id:forget_password
        this.eJh = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(securityCodeVerifyDialog0) {
            final SecurityCodeVerifyDialog eJr;
            final SecurityCodeVerifyDialog_ViewBinding eJs;

            {
                SecurityCodeVerifyDialog_ViewBinding.this = securityCodeVerifyDialog_ViewBinding0;
                this.eJr = securityCodeVerifyDialog0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // com.dji.industry.pilot.homepage.menu.dataprotection.dialog.SecurityCodeDialog_ViewBinding
    public void unbind() {
    }
}

