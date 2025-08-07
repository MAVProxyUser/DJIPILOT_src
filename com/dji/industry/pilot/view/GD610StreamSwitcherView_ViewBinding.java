package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;

public class GD610StreamSwitcherView_ViewBinding implements Unbinder {
    private GD610StreamSwitcherView gHQ;

    public GD610StreamSwitcherView_ViewBinding(GD610StreamSwitcherView gD610StreamSwitcherView0) {
        this(gD610StreamSwitcherView0, gD610StreamSwitcherView0);
    }

    public GD610StreamSwitcherView_ViewBinding(GD610StreamSwitcherView gD610StreamSwitcherView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        GD610StreamSwitcherView gD610StreamSwitcherView0 = this.gHQ;
        if(gD610StreamSwitcherView0 != null) {
            this.gHQ = null;
            gD610StreamSwitcherView0.mMultiView = null;
            gD610StreamSwitcherView0.mIrVisibleSwitcher = null;
            gD610StreamSwitcherView0.mZoomWideSwitcher = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

