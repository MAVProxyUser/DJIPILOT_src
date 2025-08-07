package com.dji.industry.pilot.manualflight.camera.mfdemarcate;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MFDemarcateView_ViewBinding implements Unbinder {
    private MFDemarcateView eZp;
    private View eZq;
    private View eZr;

    public MFDemarcateView_ViewBinding(MFDemarcateView mFDemarcateView0) {
    }

    public MFDemarcateView_ViewBinding(MFDemarcateView mFDemarcateView0, View view0) {

        class com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateView_ViewBinding.1 extends DebouncingOnClickListener {
            final MFDemarcateView eZs;
            final MFDemarcateView_ViewBinding eZt;

            com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateView_ViewBinding.1(MFDemarcateView_ViewBinding mFDemarcateView_ViewBinding0, MFDemarcateView mFDemarcateView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eZs.onClick(view0);
            }
        }


        class com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateView_ViewBinding.2 extends DebouncingOnClickListener {
            final MFDemarcateView eZs;
            final MFDemarcateView_ViewBinding eZt;

            com.dji.industry.pilot.manualflight.camera.mfdemarcate.MFDemarcateView_ViewBinding.2(MFDemarcateView_ViewBinding mFDemarcateView_ViewBinding0, MFDemarcateView mFDemarcateView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MFDemarcateView mFDemarcateView0 = this.eZp;
        if(mFDemarcateView0 != null) {
            this.eZp = null;
            mFDemarcateView0.mTitle = null;
            mFDemarcateView0.mContent = null;
            mFDemarcateView0.mSureBtn = null;
            mFDemarcateView0.mCancelBtn = null;
            this.eZq.setOnClickListener(null);
            this.eZq = null;
            this.eZr.setOnClickListener(null);
            this.eZr = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

