package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;

public class DualLight245DisplaySwitchView_ViewBinding implements Unbinder {
    private DualLight245DisplaySwitchView gHh;

    public DualLight245DisplaySwitchView_ViewBinding(DualLight245DisplaySwitchView dualLight245DisplaySwitchView0) {
    }

    public DualLight245DisplaySwitchView_ViewBinding(DualLight245DisplaySwitchView dualLight245DisplaySwitchView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        DualLight245DisplaySwitchView dualLight245DisplaySwitchView0 = this.gHh;
        if(dualLight245DisplaySwitchView0 != null) {
            this.gHh = null;
            dualLight245DisplaySwitchView0.mMsxOtherSwitcher = null;
            dualLight245DisplaySwitchView0.mVisibleIrSwitcher = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

