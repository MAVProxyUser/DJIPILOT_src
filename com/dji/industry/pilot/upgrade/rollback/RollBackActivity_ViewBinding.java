package com.dji.industry.pilot.upgrade.rollback;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pilot.upgrade.rollback.widget.RollBackProgressBar;
import com.dji.industry.pilot.upgrade.rollback.widget.RollBackSpinner;

public class RollBackActivity_ViewBinding implements Unbinder {
    private RollBackActivity gwl;

    public RollBackActivity_ViewBinding(RollBackActivity rollBackActivity0) {
    }

    public RollBackActivity_ViewBinding(RollBackActivity rollBackActivity0, View view0) {
        this.gwl = rollBackActivity0;
        rollBackActivity0.mImgClose = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0B9A, "field \'mImgClose\'", ImageView.class);  // id:rollback_close_img
        rollBackActivity0.mTvAcVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B9D, "field \'mTvAcVersion\'", TextView.class);  // id:rollback_current_version_tv_ac
        rollBackActivity0.mTvGlVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BA0, "field \'mTvGlVersion\'", TextView.class);  // id:rollback_current_version_tv_gl
        rollBackActivity0.mTvBsVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B9E, "field \'mTvBsVersion\'", TextView.class);  // id:rollback_current_version_tv_bs
        rollBackActivity0.mTvProduct = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BB3, "field \'mTvProduct\'", TextView.class);  // id:rollback_product_tv
        rollBackActivity0.mTvCurVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B9C, "field \'mTvCurVersion\'", TextView.class);  // id:rollback_current_version_tv
        rollBackActivity0.mTvGetVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BA4, "field \'mTvGetVersionNone\'", TextView.class);  // id:rollback_get_version_none
        rollBackActivity0.mTvHighGetVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BA3, "field \'mTvHighGetVersionNone\'", TextView.class);  // id:rollback_get_high_version_none
        rollBackActivity0.mTvSelectVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BB7, "field \'mTvSelectVersion\'", TextView.class);  // id:rollback_select_version_tv
        rollBackActivity0.mSpVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0BBC, "field \'mSpVersions\'", RollBackSpinner.class);  // id:rollback_version_list_sp
        rollBackActivity0.mHighSpVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0BA6, "field \'mHighSpVersions\'", RollBackSpinner.class);  // id:rollback_high_version_list_sp
        rollBackActivity0.mReleaseNoteView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BB6, "field \'mReleaseNoteView\'", TextView.class);  // id:rollback_release_note
        rollBackActivity0.mUpgradeP4Layout = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0BBB, "field \'mUpgradeP4Layout\'", LinearLayout.class);  // id:rollback_upgrade_layout
        rollBackActivity0.mPgbRb = (RollBackProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0BB2, "field \'mPgbRb\'", RollBackProgressBar.class);  // id:rollback_pgb
        rollBackActivity0.mTvTip = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BB9, "field \'mTvTip\'", TextView.class);  // id:rollback_tip_tv
        rollBackActivity0.mTvOpt = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BB1, "field \'mTvOpt\'", TextView.class);  // id:rollback_opt_tv
        rollBackActivity0.mUpgradeRepeatLL = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A073D, "field \'mUpgradeRepeatLL\'", LinearLayout.class);  // id:ll_upgrade_auto_repeat
        rollBackActivity0.mHighVersionWrapper = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0BA7, "field \'mHighVersionWrapper\'", LinearLayout.class);  // id:rollback_high_version_wrapper
        rollBackActivity0.mAutoRepeatNote = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1036, "field \'mAutoRepeatNote\'", TextView.class);  // id:tv_up_auto_repeat_note
        rollBackActivity0.mRepeatEnableToggle = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A0EEC, "field \'mRepeatEnableToggle\'", ToggleButton.class);  // id:switch_upgrade_auto_repeat
        rollBackActivity0.mLowUpProgressBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0BA8, "field \'mLowUpProgressBar\'", ProgressBar.class);  // id:rollback_low_up_line
        rollBackActivity0.mHighUpProgressBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0BA5, "field \'mHighUpProgressBar\'", ProgressBar.class);  // id:rollback_high_up_line
        rollBackActivity0.mMcVersionLy = Utils.findRequiredView(view0, 0x7F0A0BB0, "field \'mMcVersionLy\'");  // id:rollback_mc_version_wrapper_ly
        rollBackActivity0.mTvMcSelectVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BAE, "field \'mTvMcSelectVersion\'", TextView.class);  // id:rollback_mc_select_version_tv
        rollBackActivity0.mSpMcVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0BAF, "field \'mSpMcVersions\'", RollBackSpinner.class);  // id:rollback_mc_version_list_sp
        rollBackActivity0.mTvMcVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BA9, "field \'mTvMcVersionNone\'", TextView.class);  // id:rollback_mc_get_version_none
        rollBackActivity0.mMcHighVersionLy = Utils.findRequiredView(view0, 0x7F0A0BAD, "field \'mMcHighVersionLy\'");  // id:rollback_mc_high_version_wrapper_ly
        rollBackActivity0.mTvMcHighSelectVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BAB, "field \'mTvMcHighSelectVersion\'", TextView.class);  // id:rollback_mc_high_select_version_tv
        rollBackActivity0.mSpMcHighVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0BAC, "field \'mSpMcHighVersions\'", RollBackSpinner.class);  // id:rollback_mc_high_version_list_sp
        rollBackActivity0.mTvMcHighVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0BAA, "field \'mTvMcHighVersionNone\'", TextView.class);  // id:rollback_mc_high_get_version_none
        rollBackActivity0.mBsVersionLy = Utils.findRequiredView(view0, 0x7F0A0B99, "field \'mBsVersionLy\'");  // id:rollback_bs_version_wrapper_ly
        rollBackActivity0.mTvBsSelectVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B97, "field \'mTvBsSelectVersion\'", TextView.class);  // id:rollback_bs_select_version_tv
        rollBackActivity0.mSpBsVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0B98, "field \'mSpBsVersions\'", RollBackSpinner.class);  // id:rollback_bs_version_list_sp
        rollBackActivity0.mTvBsVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B92, "field \'mTvBsVersionNone\'", TextView.class);  // id:rollback_bs_get_version_none
        rollBackActivity0.mBsHighVersionLy = Utils.findRequiredView(view0, 0x7F0A0B96, "field \'mBsHighVersionLy\'");  // id:rollback_bs_high_version_wrapper_ly
        rollBackActivity0.mTvBsHighSelectVersion = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B94, "field \'mTvBsHighSelectVersion\'", TextView.class);  // id:rollback_bs_high_select_version_tv
        rollBackActivity0.mSpBsHighVersions = (RollBackSpinner)Utils.findRequiredViewAsType(view0, 0x7F0A0B95, "field \'mSpBsHighVersions\'", RollBackSpinner.class);  // id:rollback_bs_high_version_list_sp
        rollBackActivity0.mTvBsHighVersionNone = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B93, "field \'mTvBsHighVersionNone\'", TextView.class);  // id:rollback_bs_high_get_version_none
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

