package com.dji.industry.pilot.manualflight.camera;

import android.view.View;
import butterknife.Unbinder;

public class CenterTargetViewIr_ViewBinding implements Unbinder {
    private CenterTargetViewIr eXF;

    public CenterTargetViewIr_ViewBinding(CenterTargetViewIr centerTargetViewIr0) {
    }

    public CenterTargetViewIr_ViewBinding(CenterTargetViewIr centerTargetViewIr0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        CenterTargetViewIr centerTargetViewIr0 = this.eXF;
        if(centerTargetViewIr0 != null) {
            this.eXF = null;
            centerTargetViewIr0.mImgBg = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

