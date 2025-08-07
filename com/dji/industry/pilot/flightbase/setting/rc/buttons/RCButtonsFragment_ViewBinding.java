package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSpinnerCell;

public class RCButtonsFragment_ViewBinding implements Unbinder {
    private RCButtonsFragment ekg;
    private View ekh;

    public RCButtonsFragment_ViewBinding(RCButtonsFragment rCButtonsFragment0, View view0) {
        this.ekg = rCButtonsFragment0;
        rCButtonsFragment0.userSelectSpinner = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D60, "field \'userSelectSpinner\'", SpinnerCell.class);  // id:setting_menu_rc_user_spinner
        rCButtonsFragment0.resetBtn = (Button)Utils.findRequiredViewAsType(view0, 0x7F0A0D49, "field \'resetBtn\'", Button.class);  // id:setting_menu_rc_5d_reset
        rCButtonsFragment0.mC1Spinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AEC, "field \'mC1Spinner\'", TabSpinnerCell.class);  // id:rc_c1_spinner
        rCButtonsFragment0.mC2Spinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AED, "field \'mC2Spinner\'", TabSpinnerCell.class);  // id:rc_c2_spinner
        rCButtonsFragment0.m5dUpSpinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AEA, "field \'m5dUpSpinner\'", TabSpinnerCell.class);  // id:rc_5d_up_spinner
        rCButtonsFragment0.m5dDownSpinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AE7, "field \'m5dDownSpinner\'", TabSpinnerCell.class);  // id:rc_5d_down_spinner
        rCButtonsFragment0.m5dLeftSpinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AE8, "field \'m5dLeftSpinner\'", TabSpinnerCell.class);  // id:rc_5d_left_spinner
        rCButtonsFragment0.m5dRightSpinner = (TabSpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0AE9, "field \'m5dRightSpinner\'", TabSpinnerCell.class);  // id:rc_5d_right_spinner
        rCButtonsFragment0.listView = (ListView)Utils.findRequiredViewAsType(view0, 0x7F0A0B28, "field \'listView\'", ListView.class);  // id:rc_setting_combination_listview
        View view1 = Utils.findRequiredView(view0, 0x7F0A0B27, "field \'addbtn\' and method \'onClick\'");  // id:rc_setting_combination_add_btn
        rCButtonsFragment0.addbtn = (TextView)Utils.castView(view1, 0x7F0A0B27, "field \'addbtn\'", TextView.class);  // id:rc_setting_combination_add_btn
        this.ekh = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(rCButtonsFragment0) {
            final RCButtonsFragment eki;
            final RCButtonsFragment_ViewBinding ekj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RCButtonsFragment rCButtonsFragment0 = this.ekg;
        if(rCButtonsFragment0 != null) {
            this.ekg = null;
            rCButtonsFragment0.userSelectSpinner = null;
            rCButtonsFragment0.resetBtn = null;
            rCButtonsFragment0.mC1Spinner = null;
            rCButtonsFragment0.mC2Spinner = null;
            rCButtonsFragment0.m5dUpSpinner = null;
            rCButtonsFragment0.m5dDownSpinner = null;
            rCButtonsFragment0.m5dLeftSpinner = null;
            rCButtonsFragment0.m5dRightSpinner = null;
            rCButtonsFragment0.listView = null;
            rCButtonsFragment0.addbtn = null;
            this.ekh.setOnClickListener(null);
            this.ekh = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

