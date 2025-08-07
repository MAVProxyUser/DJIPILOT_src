package com.dji.industry.pandora.uikit.systemui;

import android.app.Activity;

class SystemUiHelperImplKK extends SystemUiHelperImplJB {
    SystemUiHelperImplKK(Activity activity0, int v, int v1, OnVisibilityChangeListener systemUiHelper$OnVisibilityChangeListener0) {
        super(activity0, v, v1, systemUiHelper$OnVisibilityChangeListener0);
    }

    @Override  // com.dji.industry.pandora.uikit.systemui.SystemUiHelperImplJB
    protected int SL() {
        int v = super.SL();
        if(this.cmN == 3) {
            return (this.mFlags & 2) == 0 ? v | 0x800 : v | 0x1000;
        }
        return v;
    }
}

