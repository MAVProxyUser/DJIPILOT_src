package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class SecurityCodeDialog_ViewBinding implements Unbinder {
    private SecurityCodeDialog eIY;
    private View eIZ;
    private View eJa;

    public SecurityCodeDialog_ViewBinding(SecurityCodeDialog securityCodeDialog0) {
    }

    public SecurityCodeDialog_ViewBinding(SecurityCodeDialog securityCodeDialog0, View view0) {
        this.eIY = securityCodeDialog0;
        securityCodeDialog0.mTitleView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0344, "field \'mTitleView\'", TextView.class);  // id:dialog_title
        View view1 = Utils.findRequiredView(view0, 0x7F0A0339, "field \'mNegativeBtn\' and method \'onNegativeBtnClick\'");  // id:dialog_button_negative_btn
        securityCodeDialog0.mNegativeBtn = (TextView)Utils.castView(view1, 0x7F0A0339, "field \'mNegativeBtn\'", TextView.class);  // id:dialog_button_negative_btn
        this.eIZ = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(securityCodeDialog0) {
            final SecurityCodeDialog eJb;
            final SecurityCodeDialog_ViewBinding eJc;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A033A, "field \'mPositiveBtn\' and method \'onPositiveBtnClick\'");  // id:dialog_button_positive_btn
        securityCodeDialog0.mPositiveBtn = (TextView)Utils.castView(view2, 0x7F0A033A, "field \'mPositiveBtn\'", TextView.class);  // id:dialog_button_positive_btn
        this.eJa = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(securityCodeDialog0) {
            final SecurityCodeDialog eJb;
            final SecurityCodeDialog_ViewBinding eJc;

            {
                SecurityCodeDialog_ViewBinding.this = securityCodeDialog_ViewBinding0;
                this.eJb = securityCodeDialog0;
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

