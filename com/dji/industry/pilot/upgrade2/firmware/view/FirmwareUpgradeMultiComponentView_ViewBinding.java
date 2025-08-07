package com.dji.industry.pilot.upgrade2.firmware.view;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class FirmwareUpgradeMultiComponentView_ViewBinding implements Unbinder {
    private FirmwareUpgradeMultiComponentView gBL;

    public FirmwareUpgradeMultiComponentView_ViewBinding(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0) {
    }

    public FirmwareUpgradeMultiComponentView_ViewBinding(FirmwareUpgradeMultiComponentView firmwareUpgradeMultiComponentView0, View view0) {
        this.gBL = firmwareUpgradeMultiComponentView0;
        firmwareUpgradeMultiComponentView0.mRootView = (ConstraintLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0BBD, "field \'mRootView\'", ConstraintLayout.class);  // id:root
        firmwareUpgradeMultiComponentView0.mTipsTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A08D7, "field \'mTipsTv\'", TextView.class);  // id:multi_text_tip_tv
        firmwareUpgradeMultiComponentView0.mRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A08D6, "field \'mRecyclerView\'", RecyclerView.class);  // id:multi_recycler_view
        firmwareUpgradeMultiComponentView0.mVersionTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A10A7, "field \'mVersionTv\'", TextView.class);  // id:version_info
        firmwareUpgradeMultiComponentView0.mReleaseNoteTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B5F, "field \'mReleaseNoteTv\'", TextView.class);  // id:release_note
        firmwareUpgradeMultiComponentView0.mVersionSizeTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A10A9, "field \'mVersionSizeTv\'", TextView.class);  // id:version_size
        firmwareUpgradeMultiComponentView0.mVersionTitleTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A10AA, "field \'mVersionTitleTv\'", TextView.class);  // id:version_title
        firmwareUpgradeMultiComponentView0.mReleaseNoteScrollView = (NestedScrollView)Utils.findRequiredViewAsType(view0, 0x7F0A0B61, "field \'mReleaseNoteScrollView\'", NestedScrollView.class);  // id:release_note_scrollview
        firmwareUpgradeMultiComponentView0.mArrow = Utils.findRequiredView(view0, 0x7F0A0148, "field \'mArrow\'");  // id:arrow
        firmwareUpgradeMultiComponentView0.mFirmwareUpgradeReleaseNoteRetryView = (FirmwareUpgradeReleaseNoteRetryView)Utils.findRequiredViewAsType(view0, 0x7F0A0B60, "field \'mFirmwareUpgradeReleaseNoteRetryView\'", FirmwareUpgradeReleaseNoteRetryView.class);  // id:release_note_retry_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

