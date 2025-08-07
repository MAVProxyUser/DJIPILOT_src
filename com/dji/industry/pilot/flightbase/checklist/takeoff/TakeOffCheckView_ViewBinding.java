package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class TakeOffCheckView_ViewBinding implements Unbinder {
    private TakeOffCheckView dxw;

    public TakeOffCheckView_ViewBinding(TakeOffCheckView takeOffCheckView0) {
    }

    public TakeOffCheckView_ViewBinding(TakeOffCheckView takeOffCheckView0, View view0) {
        this.dxw = takeOffCheckView0;
        takeOffCheckView0.mTakeOffCheckViewPager = (ViewPager)Utils.findRequiredViewAsType(view0, 0x7F0A0F12, "field \'mTakeOffCheckViewPager\'", ViewPager.class);  // id:take_off_check_vp
        takeOffCheckView0.mTakeOffBottomLayout = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0F0D, "field \'mTakeOffBottomLayout\'", LinearLayout.class);  // id:take_off_check_bottom_ll
        takeOffCheckView0.mSkipTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0F10, "field \'mSkipTv\'", TextView.class);  // id:take_off_check_skip
        takeOffCheckView0.mFinishTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0F0F, "field \'mFinishTv\'", TextView.class);  // id:take_off_check_finish
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

