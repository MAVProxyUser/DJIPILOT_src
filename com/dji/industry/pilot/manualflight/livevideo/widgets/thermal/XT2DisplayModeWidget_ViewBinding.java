package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class XT2DisplayModeWidget_ViewBinding implements Unbinder {
    private XT2DisplayModeWidget ftw;

    public XT2DisplayModeWidget_ViewBinding(XT2DisplayModeWidget xT2DisplayModeWidget0) {
    }

    public XT2DisplayModeWidget_ViewBinding(XT2DisplayModeWidget xT2DisplayModeWidget0, View view0) {
        this.ftw = xT2DisplayModeWidget0;
        xT2DisplayModeWidget0.mXt2DisplayModeWrapper = (CardView)Utils.findRequiredViewAsType(view0, 0x7F0A1165, "field \'mXt2DisplayModeWrapper\'", CardView.class);  // id:xt2_left_bar_display_mode_wrapper
        xT2DisplayModeWidget0.mCurrentDisplayModeTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1164, "field \'mCurrentDisplayModeTv\'", TextView.class);  // id:xt2_left_bar_current_display_mode
        xT2DisplayModeWidget0.mActiveBtn = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A1163, "field \'mActiveBtn\'", ImageView.class);  // id:xt2_display_mode_active_btn
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

