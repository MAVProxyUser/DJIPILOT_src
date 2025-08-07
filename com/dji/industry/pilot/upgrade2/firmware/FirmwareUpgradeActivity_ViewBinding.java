package com.dji.industry.pilot.upgrade2.firmware;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pilot.upgrade2.firmware.view.FirmwareUpgradeComponentView;
import com.google.android.material.appbar.AppBarLayout;

public class FirmwareUpgradeActivity_ViewBinding implements Unbinder {
    private FirmwareUpgradeActivity gBb;
    private View gBc;
    private View gBd;

    public FirmwareUpgradeActivity_ViewBinding(FirmwareUpgradeActivity firmwareUpgradeActivity0) {
    }

    public FirmwareUpgradeActivity_ViewBinding(FirmwareUpgradeActivity firmwareUpgradeActivity0, View view0) {
        this.gBb = firmwareUpgradeActivity0;
        firmwareUpgradeActivity0.mToolbar = (Toolbar)Utils.findRequiredViewAsType(view0, 0x7F0A0F91, "field \'mToolbar\'", Toolbar.class);  // id:toolbar
        firmwareUpgradeActivity0.mUpgradeProgressGroup = (Group)Utils.findRequiredViewAsType(view0, 0x7F0A1075, "field \'mUpgradeProgressGroup\'", Group.class);  // id:upgrade_progress_group
        firmwareUpgradeActivity0.mUpgradePrepareGroup = (Group)Utils.findRequiredViewAsType(view0, 0x7F0A106F, "field \'mUpgradePrepareGroup\'", Group.class);  // id:upgrade_prepare_group
        View view1 = Utils.findRequiredView(view0, 0x7F0A0E83, "field \'mStartUpgradeBtn\' and method \'onClickStartUpgrade\'");  // id:start_upgrade_btn
        firmwareUpgradeActivity0.mStartUpgradeBtn = (Button)Utils.castView(view1, 0x7F0A0E83, "field \'mStartUpgradeBtn\'", Button.class);  // id:start_upgrade_btn
        this.gBc = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(firmwareUpgradeActivity0) {
            final FirmwareUpgradeActivity gBe;
            final FirmwareUpgradeActivity_ViewBinding gBf;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        firmwareUpgradeActivity0.mProgressBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A1073, "field \'mProgressBar\'", ProgressBar.class);  // id:upgrade_progress_bar
        firmwareUpgradeActivity0.mPrepareTipsView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AAA, "field \'mPrepareTipsView\'", TextView.class);  // id:prepare_upgrade_tips
        firmwareUpgradeActivity0.mProgressingTipsView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1077, "field \'mProgressingTipsView\'", TextView.class);  // id:upgrade_progress_tips
        firmwareUpgradeActivity0.mUpgradeProgressStateView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1076, "field \'mUpgradeProgressStateView\'", TextView.class);  // id:upgrade_progress_state
        firmwareUpgradeActivity0.mUpgradePercentView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A106E, "field \'mUpgradePercentView\'", TextView.class);  // id:upgrade_percent
        firmwareUpgradeActivity0.mCheckingStateView = (FirmwareUpgradeCheckingStateView)Utils.findRequiredViewAsType(view0, 0x7F0A1069, "field \'mCheckingStateView\'", FirmwareUpgradeCheckingStateView.class);  // id:upgrade_finish_view
        firmwareUpgradeActivity0.mSingleComponentView = (FirmwareUpgradeComponentView)Utils.findRequiredViewAsType(view0, 0x7F0A0E38, "field \'mSingleComponentView\'", FirmwareUpgradeComponentView.class);  // id:single_component_view
        firmwareUpgradeActivity0.mMultiComponentView = (FirmwareUpgradeComponentView)Utils.findRequiredViewAsType(view0, 0x7F0A08C7, "field \'mMultiComponentView\'", FirmwareUpgradeComponentView.class);  // id:multi_component_view
        View view2 = Utils.findRequiredView(view0, 0x7F0A022A, "field \'mCancelDownloadBtn\' and method \'onClickCancelDownload\'");  // id:cancel_download
        firmwareUpgradeActivity0.mCancelDownloadBtn = (TextView)Utils.castView(view2, 0x7F0A022A, "field \'mCancelDownloadBtn\'", TextView.class);  // id:cancel_download
        this.gBd = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(firmwareUpgradeActivity0) {
            final FirmwareUpgradeActivity gBe;
            final FirmwareUpgradeActivity_ViewBinding gBf;

            {
                FirmwareUpgradeActivity_ViewBinding.this = firmwareUpgradeActivity_ViewBinding0;
                this.gBe = firmwareUpgradeActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gBe.onClickCancelDownload(view0);
            }
        });
        firmwareUpgradeActivity0.mVersionListRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A02C7, "field \'mVersionListRecyclerView\'", RecyclerView.class);  // id:component_version_recycler_view
        firmwareUpgradeActivity0.mUpgradeContainer = Utils.findRequiredView(view0, 0x7F0A105D, "field \'mUpgradeContainer\'");  // id:upgrade_container
        firmwareUpgradeActivity0.mVersionContainer = Utils.findRequiredView(view0, 0x7F0A10A6, "field \'mVersionContainer\'");  // id:version_container
        firmwareUpgradeActivity0.mAppBarLayout = (AppBarLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0145, "field \'mAppBarLayout\'", AppBarLayout.class);  // id:app_bar_layout
        firmwareUpgradeActivity0.mTutorialMaskView = Utils.findRequiredView(view0, 0x7F0A0FBB, "field \'mTutorialMaskView\'");  // id:tutorial_mask
        firmwareUpgradeActivity0.mAutoUpgradeTips = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1058, "field \'mAutoUpgradeTips\'", TextView.class);  // id:upgrade_auto_tips
        firmwareUpgradeActivity0.mAutoUpgradeWrapper = (NestedScrollView)Utils.findRequiredViewAsType(view0, 0x7F0A1059, "field \'mAutoUpgradeWrapper\'", NestedScrollView.class);  // id:upgrade_auto_tips_wrapper
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

