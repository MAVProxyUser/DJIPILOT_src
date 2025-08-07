package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class XT2MsxOffsetWidget_ViewBinding implements Unbinder {
    private XT2MsxOffsetWidget fui;
    private View fuj;
    private View fuk;

    public XT2MsxOffsetWidget_ViewBinding(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
    }

    public XT2MsxOffsetWidget_ViewBinding(XT2MsxOffsetWidget xT2MsxOffsetWidget0, View view0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final XT2MsxOffsetWidget ful;
            final XT2MsxOffsetWidget_ViewBinding fum;

            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget_ViewBinding.1(XT2MsxOffsetWidget_ViewBinding xT2MsxOffsetWidget_ViewBinding0, XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget_ViewBinding.2 extends DebouncingOnClickListener {
            final XT2MsxOffsetWidget ful;
            final XT2MsxOffsetWidget_ViewBinding fum;

            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxOffsetWidget_ViewBinding.2(XT2MsxOffsetWidget xT2MsxOffsetWidget0) {
                XT2MsxOffsetWidget_ViewBinding.this = xT2MsxOffsetWidget_ViewBinding0;
                this.ful = xT2MsxOffsetWidget0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.ful.onClickReset(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

