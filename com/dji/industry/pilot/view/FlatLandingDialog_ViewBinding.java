package com.dji.industry.pilot.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class FlatLandingDialog_ViewBinding implements Unbinder {
    private FlatLandingDialog gHA;

    public FlatLandingDialog_ViewBinding(FlatLandingDialog flatLandingDialog0) {
    }

    public FlatLandingDialog_ViewBinding(FlatLandingDialog flatLandingDialog0, View view0) {
        this.gHA = flatLandingDialog0;
        flatLandingDialog0.mContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0357, "field \'mContentTv\'", TextView.class);  // id:dl_flat_landing_content
        flatLandingDialog0.mTitleImg = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A035B, "field \'mTitleImg\'", ImageView.class);  // id:dl_flat_landing_title_img
        flatLandingDialog0.mTitleTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A035A, "field \'mTitleTv\'", TextView.class);  // id:dl_flat_landing_title
        flatLandingDialog0.mLeftBtn = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0358, "field \'mLeftBtn\'", TextView.class);  // id:dl_flat_landing_left_btn
        flatLandingDialog0.mRightBtn = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0359, "field \'mRightBtn\'", TextView.class);  // id:dl_flat_landing_right_btn
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FlatLandingDialog flatLandingDialog0 = this.gHA;
        if(flatLandingDialog0 != null) {
            this.gHA = null;
            flatLandingDialog0.mContentTv = null;
            flatLandingDialog0.mTitleImg = null;
            flatLandingDialog0.mTitleTv = null;
            flatLandingDialog0.mLeftBtn = null;
            flatLandingDialog0.mRightBtn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

