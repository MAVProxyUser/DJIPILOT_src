package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;

public class RcStickModeView_ViewBinding implements Unbinder {
    private RcStickModeView enD;

    public RcStickModeView_ViewBinding(RcStickModeView rcStickModeView0) {
    }

    public RcStickModeView_ViewBinding(RcStickModeView rcStickModeView0, View view0) {
        this.enD = rcStickModeView0;
        rcStickModeView0.mLeftStickVerticalView = (RcModeItemListView)Utils.findRequiredViewAsType(view0, 0x7F0A067C, "field \'mLeftStickVerticalView\'", RcModeItemListView.class);  // id:left_stick_forwards
        rcStickModeView0.mLeftStickHorizontalView = (RcModeItemListView)Utils.findRequiredViewAsType(view0, 0x7F0A067D, "field \'mLeftStickHorizontalView\'", RcModeItemListView.class);  // id:left_stick_leftwards
        rcStickModeView0.mRightStickVerticalView = (RcModeItemListView)Utils.findRequiredViewAsType(view0, 0x7F0A0B88, "field \'mRightStickVerticalView\'", RcModeItemListView.class);  // id:right_stick_forwards
        rcStickModeView0.mRightStickHorizontalView = (RcModeItemListView)Utils.findRequiredViewAsType(view0, 0x7F0A0B89, "field \'mRightStickHorizontalView\'", RcModeItemListView.class);  // id:right_stick_leftwards
        rcStickModeView0.mMappingRectangle = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0AA9, "field \'mMappingRectangle\'", LinearLayout.class);  // id:predefined_rc_mode_board
        rcStickModeView0.mRcTabModeWidget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0C6E, "field \'mRcTabModeWidget\'", TabModeWidget.class);  // id:setting_menu_aircraft_rc_mode
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

