package com.dji.industry.pilot.manualflight.livevideo.widgets.multirc;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MultiRcGimbalSourceChangeView_ViewBinding implements Unbinder {
    private MultiRcGimbalSourceChangeView flx;
    private View fly;
    private View flz;

    public MultiRcGimbalSourceChangeView_ViewBinding(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
    }

    public MultiRcGimbalSourceChangeView_ViewBinding(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0, View view0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView_ViewBinding.1 extends DebouncingOnClickListener {
            final MultiRcGimbalSourceChangeView flA;
            final MultiRcGimbalSourceChangeView_ViewBinding flB;

            com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView_ViewBinding.1(MultiRcGimbalSourceChangeView_ViewBinding multiRcGimbalSourceChangeView_ViewBinding0, MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.flA.onClick(view0);
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView_ViewBinding.2 extends DebouncingOnClickListener {
            final MultiRcGimbalSourceChangeView flA;
            final MultiRcGimbalSourceChangeView_ViewBinding flB;

            com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView_ViewBinding.2(MultiRcGimbalSourceChangeView_ViewBinding multiRcGimbalSourceChangeView_ViewBinding0, MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0 = this.flx;
        if(multiRcGimbalSourceChangeView0 != null) {
            this.flx = null;
            multiRcGimbalSourceChangeView0.mSource1 = null;
            multiRcGimbalSourceChangeView0.mSource2 = null;
            multiRcGimbalSourceChangeView0.mSource3 = null;
            multiRcGimbalSourceChangeView0.mSource4 = null;
            multiRcGimbalSourceChangeView0.mErrorNoticeTv = null;
            multiRcGimbalSourceChangeView0.mErrorText = null;
            this.fly.setOnClickListener(null);
            this.fly = null;
            this.flz.setOnClickListener(null);
            this.flz = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

