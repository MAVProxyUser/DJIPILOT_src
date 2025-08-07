package com.dji.industry.pilot.gdpr.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class PrivacyAuthItemView_ViewBinding implements Unbinder {
    private PrivacyAuthItemView eEu;

    public PrivacyAuthItemView_ViewBinding(PrivacyAuthItemView privacyAuthItemView0) {
    }

    public PrivacyAuthItemView_ViewBinding(PrivacyAuthItemView privacyAuthItemView0, View view0) {
        this.eEu = privacyAuthItemView0;
        privacyAuthItemView0.mArrowImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A10C2, "field \'mArrowImageView\'", ImageView.class);  // id:view_auth_arrow_img
        privacyAuthItemView0.mTitleTextView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A10C6, "field \'mTitleTextView\'", TextView.class);  // id:view_auth_head_title_tv
        privacyAuthItemView0.mContentTextView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A10C3, "field \'mContentTextView\'", TextView.class);  // id:view_auth_content_tv
        privacyAuthItemView0.mDescImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A10C5, "field \'mDescImageView\'", ImageView.class);  // id:view_auth_desc_img
        privacyAuthItemView0.mDescIconImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A10C4, "field \'mDescIconImageView\'", ImageView.class);  // id:view_auth_desc_icon_img
        privacyAuthItemView0.mAuthSwitch = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A10C7, "field \'mAuthSwitch\'", ToggleButton.class);  // id:view_auth_sw
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

