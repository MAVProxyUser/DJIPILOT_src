package com.dji.industry.pilot.homepage.menu.dataprotection.dialog;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SecurityCodeMessageDialog_ViewBinding implements Unbinder {
    private SecurityCodeMessageDialog eJl;

    public SecurityCodeMessageDialog_ViewBinding(SecurityCodeMessageDialog securityCodeMessageDialog0) {
    }

    public SecurityCodeMessageDialog_ViewBinding(SecurityCodeMessageDialog securityCodeMessageDialog0, View view0) {
        this.eJl = securityCodeMessageDialog0;
        securityCodeMessageDialog0.mImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A05B0, "field \'mImageView\'", ImageView.class);  // id:image_view
        securityCodeMessageDialog0.mMessageView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A084A, "field \'mMessageView\'", TextView.class);  // id:message
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

