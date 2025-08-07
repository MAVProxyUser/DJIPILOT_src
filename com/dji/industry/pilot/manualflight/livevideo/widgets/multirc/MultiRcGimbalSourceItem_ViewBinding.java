package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import android.view.View;
import butterknife.Unbinder;

public class MultiRcGimbalSourceItem_ViewBinding implements Unbinder {
    private MultiRcGimbalSourceItem flD;

    public MultiRcGimbalSourceItem_ViewBinding(MultiRcGimbalSourceItem multiRcGimbalSourceItem0) {
        this(multiRcGimbalSourceItem0, multiRcGimbalSourceItem0);
    }

    public MultiRcGimbalSourceItem_ViewBinding(MultiRcGimbalSourceItem multiRcGimbalSourceItem0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MultiRcGimbalSourceItem multiRcGimbalSourceItem0 = this.flD;
        if(multiRcGimbalSourceItem0 != null) {
            this.flD = null;
            multiRcGimbalSourceItem0.mSourceTitleIv = null;
            multiRcGimbalSourceItem0.mSourceCheckBox = null;
            multiRcGimbalSourceItem0.mSourceUsedIv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

