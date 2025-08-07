package com.dji.industry.pilot.flightbase.flyzone.views;

import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class NfzConfirmView_ViewBinding implements Unbinder {
    private NfzConfirmView dAO;
    private View dAP;
    private View dAQ;
    private View dAR;
    private View dAS;
    private View dAT;
    private View dAU;

    public NfzConfirmView_ViewBinding(NfzConfirmView nfzConfirmView0) {
    }

    public NfzConfirmView_ViewBinding(NfzConfirmView nfzConfirmView0, View view0) {

        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.1 extends DebouncingOnClickListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.1(NfzConfirmView_ViewBinding nfzConfirmView_ViewBinding0, NfzConfirmView nfzConfirmView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.2 extends DebouncingOnClickListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.2(NfzConfirmView nfzConfirmView0) {
                NfzConfirmView_ViewBinding.this = nfzConfirmView_ViewBinding0;
                this.dAV = nfzConfirmView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.3 implements CompoundButton.OnCheckedChangeListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.3(NfzConfirmView_ViewBinding nfzConfirmView_ViewBinding0, NfzConfirmView nfzConfirmView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.4 implements CompoundButton.OnCheckedChangeListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.4(NfzConfirmView_ViewBinding nfzConfirmView_ViewBinding0, NfzConfirmView nfzConfirmView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.5 implements CompoundButton.OnCheckedChangeListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.5(NfzConfirmView nfzConfirmView0) {
                NfzConfirmView_ViewBinding.this = nfzConfirmView_ViewBinding0;
                this.dAV = nfzConfirmView0;
                super();
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.6 extends DebouncingOnClickListener {
            final NfzConfirmView dAV;
            final NfzConfirmView_ViewBinding dAW;

            com.dji.industry.pilot.flightbase.flyzone.views.NfzConfirmView_ViewBinding.6(NfzConfirmView nfzConfirmView0) {
                NfzConfirmView_ViewBinding.this = nfzConfirmView_ViewBinding0;
                this.dAV = nfzConfirmView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dAV.onCancel(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

