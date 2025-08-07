package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import android.view.View;
import butterknife.Unbinder;

public class RCDetailsFragment_ViewBinding implements Unbinder {
    private RCDetailsFragment enK;

    public RCDetailsFragment_ViewBinding(RCDetailsFragment rCDetailsFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RCDetailsFragment rCDetailsFragment0 = this.enK;
        if(rCDetailsFragment0 != null) {
            this.enK = null;
            rCDetailsFragment0.mMasterTv = null;
            rCDetailsFragment0.mSlaverTv = null;
            rCDetailsFragment0.mConnectTv = null;
            rCDetailsFragment0.mFrePointTv = null;
            rCDetailsFragment0.mRssiNumTv = null;
            rCDetailsFragment0.mSendSpTv = null;
            rCDetailsFragment0.mRecvSpTv = null;
            rCDetailsFragment0.mAuthCodeTv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

