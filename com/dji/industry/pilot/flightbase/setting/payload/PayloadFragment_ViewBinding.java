package com.dji.industry.pilot.flightbase.setting.payload;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class PayloadFragment_ViewBinding implements Unbinder {
    private PayloadFragment egS;
    private View egT;

    public PayloadFragment_ViewBinding(PayloadFragment payloadFragment0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.payload.PayloadFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final PayloadFragment egU;
            final PayloadFragment_ViewBinding egV;

            com.dji.industry.pilot.flightbase.setting.payload.PayloadFragment_ViewBinding.1(PayloadFragment_ViewBinding payloadFragment_ViewBinding0, PayloadFragment payloadFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.egU.sendDataToPayload();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

