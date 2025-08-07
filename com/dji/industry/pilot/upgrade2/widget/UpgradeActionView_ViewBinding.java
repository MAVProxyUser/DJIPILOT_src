package com.dji.industry.pilot.upgrade2.widget;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class UpgradeActionView_ViewBinding implements Unbinder {
    private UpgradeActionView gCI;

    public UpgradeActionView_ViewBinding(UpgradeActionView upgradeActionView0) {
    }

    public UpgradeActionView_ViewBinding(UpgradeActionView upgradeActionView0, View view0) {
        this.gCI = upgradeActionView0;
        upgradeActionView0.mUpgradeProgressGroup = (Group)Utils.findRequiredViewAsType(view0, 0x7F0A1075, "field \'mUpgradeProgressGroup\'", Group.class);  // id:upgrade_progress_group
        upgradeActionView0.mStartUpgradeBtn = (Button)Utils.findRequiredViewAsType(view0, 0x7F0A0E83, "field \'mStartUpgradeBtn\'", Button.class);  // id:start_upgrade_btn
        upgradeActionView0.mProgressBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A1073, "field \'mProgressBar\'", ProgressBar.class);  // id:upgrade_progress_bar
        upgradeActionView0.mUpgradeProgressStateView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1076, "field \'mUpgradeProgressStateView\'", TextView.class);  // id:upgrade_progress_state
        upgradeActionView0.mUpgradePercentView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A106E, "field \'mUpgradePercentView\'", TextView.class);  // id:upgrade_percent
        upgradeActionView0.mCancelDownloadBtn = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A022A, "field \'mCancelDownloadBtn\'", TextView.class);  // id:cancel_download
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        UpgradeActionView upgradeActionView0 = this.gCI;
        if(upgradeActionView0 != null) {
            this.gCI = null;
            upgradeActionView0.mUpgradeProgressGroup = null;
            upgradeActionView0.mStartUpgradeBtn = null;
            upgradeActionView0.mProgressBar = null;
            upgradeActionView0.mUpgradeProgressStateView = null;
            upgradeActionView0.mUpgradePercentView = null;
            upgradeActionView0.mCancelDownloadBtn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

