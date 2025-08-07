package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class AeLockWidget_ViewBinding implements Unbinder {
    private AeLockWidget fcA;
    private View fcB;

    public AeLockWidget_ViewBinding(AeLockWidget aeLockWidget0) {
        this(aeLockWidget0, aeLockWidget0);
    }

    public AeLockWidget_ViewBinding(AeLockWidget aeLockWidget0, View view0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.AeLockWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final AeLockWidget fcC;
            final AeLockWidget_ViewBinding fcD;

            com.dji.industry.pilot.manualflight.livevideo.widgets.AeLockWidget_ViewBinding.1(AeLockWidget aeLockWidget0) {
                AeLockWidget_ViewBinding.this = aeLockWidget_ViewBinding0;
                this.fcC = aeLockWidget0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

