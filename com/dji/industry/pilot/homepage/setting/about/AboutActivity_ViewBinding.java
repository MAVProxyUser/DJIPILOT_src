package com.dji.industry.pilot.homepage.setting.about;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class AboutActivity_ViewBinding implements Unbinder {
    private AboutActivity eKJ;

    public AboutActivity_ViewBinding(AboutActivity aboutActivity0) {
    }

    public AboutActivity_ViewBinding(AboutActivity aboutActivity0, View view0) {
        this.eKJ = aboutActivity0;
        aboutActivity0.mToolbar = (Toolbar)Utils.findRequiredViewAsType(view0, 0x7F0A057E, "field \'mToolbar\'", Toolbar.class);  // id:home_setting_about_toolbar
        aboutActivity0.mTitleTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0582, "field \'mTitleTv\'", TextView.class);  // id:home_setting_toolbar_title
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        AboutActivity aboutActivity0 = this.eKJ;
        if(aboutActivity0 != null) {
            this.eKJ = null;
            aboutActivity0.mToolbar = null;
            aboutActivity0.mTitleTv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

