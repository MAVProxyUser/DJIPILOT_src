package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.view.View;
import android.widget.GridLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SelfDischargeItemGroup_ViewBinding implements Unbinder {
    private SelfDischargeItemGroup dPe;

    public SelfDischargeItemGroup_ViewBinding(SelfDischargeItemGroup selfDischargeItemGroup0) {
    }

    public SelfDischargeItemGroup_ViewBinding(SelfDischargeItemGroup selfDischargeItemGroup0, View view0) {
        this.dPe = selfDischargeItemGroup0;
        selfDischargeItemGroup0.mGridLayout = (GridLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0E5C, "field \'mGridLayout\'", GridLayout.class);  // id:spinners_container
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

