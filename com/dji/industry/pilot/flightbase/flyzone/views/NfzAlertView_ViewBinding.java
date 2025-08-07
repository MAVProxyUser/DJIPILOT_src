package com.dji.industry.pilot.flightbase.flyzone.views;

import android.view.View;
import butterknife.Unbinder;

public class NfzAlertView_ViewBinding implements Unbinder {
    private NfzAlertView dAG;

    public NfzAlertView_ViewBinding(NfzAlertView nfzAlertView0) {
    }

    public NfzAlertView_ViewBinding(NfzAlertView nfzAlertView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        NfzAlertView nfzAlertView0 = this.dAG;
        if(nfzAlertView0 != null) {
            this.dAG = null;
            nfzAlertView0.mAlertTitleTv = null;
            nfzAlertView0.mAlertContentTv = null;
            nfzAlertView0.mGotoDescTv = null;
            nfzAlertView0.mLeftBtn = null;
            nfzAlertView0.mRightBtn = null;
            nfzAlertView0.mIconView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

