package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardConfigView;
import com.mikepenz.iconics.view.IconicsImageView;

public class OnBoardConfigFragment_ViewBinding implements Unbinder {
    private OnBoardConfigFragment efq;
    private View efr;
    private View efs;
    private View eft;

    public OnBoardConfigFragment_ViewBinding(OnBoardConfigFragment onBoardConfigFragment0, View view0) {
        this.efq = onBoardConfigFragment0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A02C8, "field \'mLoadConfigButton\' and method \'btnOnClick\'");  // id:config_onboard_load_config
        onBoardConfigFragment0.mLoadConfigButton = (Button)Utils.castView(view1, 0x7F0A02C8, "field \'mLoadConfigButton\'", Button.class);  // id:config_onboard_load_config
        this.efr = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(onBoardConfigFragment0) {
            final OnBoardConfigFragment efu;
            final OnBoardConfigFragment_ViewBinding efv;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.efu.btnOnClick(view0);
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A02C9, "field \'mSaveConfigButton\' and method \'btnOnClick\'");  // id:config_onboard_save_config
        onBoardConfigFragment0.mSaveConfigButton = (Button)Utils.castView(view2, 0x7F0A02C9, "field \'mSaveConfigButton\'", Button.class);  // id:config_onboard_save_config
        this.efs = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(onBoardConfigFragment0) {
            final OnBoardConfigFragment efu;
            final OnBoardConfigFragment_ViewBinding efv;

            {
                OnBoardConfigFragment_ViewBinding.this = onBoardConfigFragment_ViewBinding0;
                this.efu = onBoardConfigFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        onBoardConfigFragment0.mConfigContentView = (OnBoardConfigView)Utils.findRequiredViewAsType(view0, 0x7F0A098C, "field \'mConfigContentView\'", OnBoardConfigView.class);  // id:onboard_config_info_content
        View view3 = Utils.findRequiredView(view0, 0x7F0A09B2, "field \'mHelpImageView\' and method \'btnOnClick\'");  // id:onboard_top_help_img
        onBoardConfigFragment0.mHelpImageView = (IconicsImageView)Utils.castView(view3, 0x7F0A09B2, "field \'mHelpImageView\'", IconicsImageView.class);  // id:onboard_top_help_img
        this.eft = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(onBoardConfigFragment0) {
            final OnBoardConfigFragment efu;
            final OnBoardConfigFragment_ViewBinding efv;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        onBoardConfigFragment0.mConfigSwitch = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0990, "field \'mConfigSwitch\'", SwitcherCell.class);  // id:onboard_config_switch
        onBoardConfigFragment0.mConfigSwitch420 = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0991, "field \'mConfigSwitch420\'", SwitcherCell.class);  // id:onboard_config_switch_420
        onBoardConfigFragment0.mConfigOsdkSwitch = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A098E, "field \'mConfigOsdkSwitch\'", SwitcherCell.class);  // id:onboard_config_osdk_switch
        onBoardConfigFragment0.mConfigPpsSwitch = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A098F, "field \'mConfigPpsSwitch\'", SwitcherCell.class);  // id:onboard_config_pps_switch
        onBoardConfigFragment0.mConfigVisibleSwitch = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0992, "field \'mConfigVisibleSwitch\'", SwitcherCell.class);  // id:onboard_config_visible_switch
        onBoardConfigFragment0.mConfigLayout = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A098D, "field \'mConfigLayout\'", LinearLayout.class);  // id:onboard_config_info_content_layout
        onBoardConfigFragment0.mPowerConfigLayout = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A09B3, "field \'mPowerConfigLayout\'", LinearLayout.class);  // id:onboard_top_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

