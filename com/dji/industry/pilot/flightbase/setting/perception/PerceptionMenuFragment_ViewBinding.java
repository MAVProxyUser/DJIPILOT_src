package com.dji.industry.pilot.flightbase.setting.perception;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.view.VisionStateWidget;

public class PerceptionMenuFragment_ViewBinding implements Unbinder {
    private PerceptionMenuFragment ehD;
    private View ehE;

    public PerceptionMenuFragment_ViewBinding(PerceptionMenuFragment perceptionMenuFragment0, View view0) {
        this.ehD = perceptionMenuFragment0;
        perceptionMenuFragment0.mAvoidanceSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D45, "field \'mAvoidanceSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_view_avoidance
        perceptionMenuFragment0.mPrecisionLandingSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D3C, "field \'mPrecisionLandingSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_precision_landing
        perceptionMenuFragment0.mRadarSwitcherCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D3E, "field \'mRadarSwitcherCell\'", SwitcherCell.class);  // id:setting_menu_perception_radar
        perceptionMenuFragment0.mRadarDescView = Utils.findRequiredView(view0, 0x7F0A0D3F, "field \'mRadarDescView\'");  // id:setting_menu_perception_radar_desc
        perceptionMenuFragment0.mDownwardsSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D30, "field \'mDownwardsSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_downwards
        perceptionMenuFragment0.mLandProtectSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D31, "field \'mLandProtectSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_land_protect
        perceptionMenuFragment0.mUpwardsSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D42, "field \'mUpwardsSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_upwards_avoidance
        perceptionMenuFragment0.mUpwardsDesc = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0D43, "field \'mUpwardsDesc\'", TextView.class);  // id:setting_menu_perception_upwards_desc
        perceptionMenuFragment0.mUpwardsDescLayout = Utils.findRequiredView(view0, 0x7F0A0D44, "field \'mUpwardsDescLayout\'");  // id:setting_menu_perception_upwards_layout
        perceptionMenuFragment0.mPrecisionLandingDesc = Utils.findRequiredView(view0, 0x7F0A0D3D, "field \'mPrecisionLandingDesc\'");  // id:setting_menu_perception_precision_landing_desc
        perceptionMenuFragment0.mLandProtectDesc = Utils.findRequiredView(view0, 0x7F0A0D32, "field \'mLandProtectDesc\'");  // id:setting_menu_perception_land_protect_desc
        perceptionMenuFragment0.mAvoidanceSpeed = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0D2D, "field \'mAvoidanceSpeed\'", TextView.class);  // id:setting_menu_perception_avoidance_speed_tv
        perceptionMenuFragment0.mAvoidanceAngle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0D2E, "field \'mAvoidanceAngle\'", TextView.class);  // id:setting_menu_perception_avoidance_vision
        View view1 = Utils.findRequiredView(view0, 0x7F0A0D40, "field \'mPerceptionStateCell\' and method \'onClickEvent\'");  // id:setting_menu_perception_state
        perceptionMenuFragment0.mPerceptionStateCell = (VisionStateWidget)Utils.castView(view1, 0x7F0A0D40, "field \'mPerceptionStateCell\'", VisionStateWidget.class);  // id:setting_menu_perception_state
        this.ehE = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(perceptionMenuFragment0) {
            final PerceptionMenuFragment ehF;
            final PerceptionMenuFragment_ViewBinding ehG;

            {
                PerceptionMenuFragment_ViewBinding.this = perceptionMenuFragment_ViewBinding0;
                this.ehF = perceptionMenuFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        perceptionMenuFragment0.mBackHomeAvoidSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D2F, "field \'mBackHomeAvoidSwitchCell\'", SwitcherCell.class);  // id:setting_menu_perception_backhome_avoid
        perceptionMenuFragment0.mPrecisionLandingView = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0AA8, "field \'mPrecisionLandingView\'", LinearLayout.class);  // id:precision_landing_view
        perceptionMenuFragment0.mAvoidanceSpeedImg = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0D34, "field \'mAvoidanceSpeedImg\'", ImageView.class);  // id:setting_menu_perception_pic_1
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

