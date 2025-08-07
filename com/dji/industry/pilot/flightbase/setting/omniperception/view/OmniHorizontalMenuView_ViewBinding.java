package com.dji.industry.pilot.flightbase.setting.omniperception.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;

public class OmniHorizontalMenuView_ViewBinding implements Unbinder {
    private OmniHorizontalMenuView eel;

    public OmniHorizontalMenuView_ViewBinding(OmniHorizontalMenuView omniHorizontalMenuView0) {
    }

    public OmniHorizontalMenuView_ViewBinding(OmniHorizontalMenuView omniHorizontalMenuView0, View view0) {
        this.eel = omniHorizontalMenuView0;
        omniHorizontalMenuView0.mAvoidanceEnableCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0981, "field \'mAvoidanceEnableCell\'", SwitcherCell.class);  // id:omni_perception_avoidance_horizontal_switch_cell
        omniHorizontalMenuView0.mRadarEnableCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0985, "field \'mRadarEnableCell\'", SwitcherCell.class);  // id:omni_radar_avoidance_horizontal_switch_cell
        omniHorizontalMenuView0.mAvoidanceDistanceSeekBar = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0975, "field \'mAvoidanceDistanceSeekBar\'", AdjustableUnitSeekbarCell.class);  // id:omni_avoidance_horizontal_seek_bar
        omniHorizontalMenuView0.mRadarDistanceSeekBar = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0988, "field \'mRadarDistanceSeekBar\'", AdjustableUnitSeekbarCell.class);  // id:omni_radar_horizontal_seek_bar
        omniHorizontalMenuView0.mStatusIV = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0D79, "field \'mStatusIV\'", ImageView.class);  // id:setting_omni_horizontal_img
        omniHorizontalMenuView0.mTitleIV = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0980, "field \'mTitleIV\'", TextView.class);  // id:omni_horizontal_content
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

