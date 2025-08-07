package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.view.View;
import butterknife.Unbinder;

public class TakeOffCheckActivity_ViewBinding implements Unbinder {
    private TakeOffCheckActivity dxn;

    public TakeOffCheckActivity_ViewBinding(TakeOffCheckActivity takeOffCheckActivity0) {
        this(takeOffCheckActivity0, takeOffCheckActivity0.getWindow().getDecorView());
    }

    public TakeOffCheckActivity_ViewBinding(TakeOffCheckActivity takeOffCheckActivity0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        TakeOffCheckActivity takeOffCheckActivity0 = this.dxn;
        if(takeOffCheckActivity0 != null) {
            this.dxn = null;
            takeOffCheckActivity0.mTakeOffCheckView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

