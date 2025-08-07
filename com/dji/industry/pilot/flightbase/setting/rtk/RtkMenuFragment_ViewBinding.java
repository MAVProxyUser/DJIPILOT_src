package com.dji.industry.pilot.flightbase.setting.rtk;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class RtkMenuFragment_ViewBinding implements Unbinder {
    private RtkMenuFragment eqJ;
    private View eqK;
    private View eqL;

    public RtkMenuFragment_ViewBinding(RtkMenuFragment rtkMenuFragment0, View view0) {
        this.eqJ = rtkMenuFragment0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A0111, "method \'onRTKClick\'");  // id:advanced_setting
        this.eqK = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(rtkMenuFragment0) {
            final RtkMenuFragment eqM;
            final RtkMenuFragment_ViewBinding eqN;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0BD7, "method \'onRTKClick\'");  // id:rtk_connect_status
        this.eqL = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(rtkMenuFragment0) {
            final RtkMenuFragment eqM;
            final RtkMenuFragment_ViewBinding eqN;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

