package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;

public class P4RIndexChangeAlertView_ViewBinding implements Unbinder {
    private P4RIndexChangeAlertView gIN;

    public P4RIndexChangeAlertView_ViewBinding(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    public P4RIndexChangeAlertView_ViewBinding(P4RIndexChangeAlertView p4RIndexChangeAlertView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        P4RIndexChangeAlertView p4RIndexChangeAlertView0 = this.gIN;
        if(p4RIndexChangeAlertView0 != null) {
            this.gIN = null;
            p4RIndexChangeAlertView0.mIndex0 = null;
            p4RIndexChangeAlertView0.mIndex1 = null;
            p4RIndexChangeAlertView0.mIndex2 = null;
            p4RIndexChangeAlertView0.mIndex3 = null;
            p4RIndexChangeAlertView0.mIndex4 = null;
            p4RIndexChangeAlertView0.mIndex5 = null;
            p4RIndexChangeAlertView0.mIndex6 = null;
            p4RIndexChangeAlertView0.mIndex7 = null;
            p4RIndexChangeAlertView0.mIndex8 = null;
            p4RIndexChangeAlertView0.mIndex9 = null;
            p4RIndexChangeAlertView0.mIndexChangeAlertCancel = null;
            p4RIndexChangeAlertView0.mIndexChangeAlertLink = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

