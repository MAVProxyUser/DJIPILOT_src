package com.dji.industry.pilot.view;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class GPSInfoDialog_ViewBinding implements Unbinder {
    private View fzV;
    private GPSInfoDialog gHR;
    private View gHS;

    public GPSInfoDialog_ViewBinding(GPSInfoDialog gPSInfoDialog0) {
    }

    public GPSInfoDialog_ViewBinding(GPSInfoDialog gPSInfoDialog0, View view0) {

        class com.dji.industry.pilot.view.GPSInfoDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final GPSInfoDialog gHT;
            final GPSInfoDialog_ViewBinding gHU;

            com.dji.industry.pilot.view.GPSInfoDialog_ViewBinding.1(GPSInfoDialog_ViewBinding gPSInfoDialog_ViewBinding0, GPSInfoDialog gPSInfoDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.view.GPSInfoDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final GPSInfoDialog gHT;
            final GPSInfoDialog_ViewBinding gHU;

            com.dji.industry.pilot.view.GPSInfoDialog_ViewBinding.2(GPSInfoDialog_ViewBinding gPSInfoDialog_ViewBinding0, GPSInfoDialog gPSInfoDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gHT.onCopyBtnClick();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

