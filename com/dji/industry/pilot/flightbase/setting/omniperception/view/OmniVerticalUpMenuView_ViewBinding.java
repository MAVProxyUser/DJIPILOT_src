package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;

public class OmniVerticalUpMenuView_ViewBinding implements Unbinder {
    private OmniVerticalUpMenuView eeB;

    public OmniVerticalUpMenuView_ViewBinding(OmniVerticalUpMenuView omniVerticalUpMenuView0) {
    }

    public OmniVerticalUpMenuView_ViewBinding(OmniVerticalUpMenuView omniVerticalUpMenuView0, View view0) {
        this.eeB = omniVerticalUpMenuView0;
        omniVerticalUpMenuView0.mAvoidanceEnableCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0982, "field \'mAvoidanceEnableCell\'", SwitcherCell.class);  // id:omni_perception_avoidance_vertical_switch_cell
        omniVerticalUpMenuView0.mRadarEnableCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0986, "field \'mRadarEnableCell\'", SwitcherCell.class);  // id:omni_radar_avoidance_vertical_switch_cell
        omniVerticalUpMenuView0.mUpAvoidDistanceSeekBar = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0977, "field \'mUpAvoidDistanceSeekBar\'", AdjustableUnitSeekbarCell.class);  // id:omni_avoidance_up_seek_bar
        omniVerticalUpMenuView0.mUpRadarDistanceSeekBar = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0989, "field \'mUpRadarDistanceSeekBar\'", AdjustableUnitSeekbarCell.class);  // id:omni_radar_up_seek_bar
        omniVerticalUpMenuView0.mStatusIV = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0D7B, "field \'mStatusIV\'", ImageView.class);  // id:setting_omni_vertical_img
        omniVerticalUpMenuView0.mTitleIV = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A098A, "field \'mTitleIV\'", TextView.class);  // id:omni_vertical_content
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

