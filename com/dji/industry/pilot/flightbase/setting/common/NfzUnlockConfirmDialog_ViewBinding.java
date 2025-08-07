package com.dji.industry.pilot.flightbase.setting.common;

import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class NfzUnlockConfirmDialog_ViewBinding implements Unbinder {
    private View dAP;
    private View dAQ;
    private View dAR;
    private View dAS;
    private View dAT;
    private View dAU;
    private NfzUnlockConfirmDialog dRd;

    public NfzUnlockConfirmDialog_ViewBinding(NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
        this(nfzUnlockConfirmDialog0, nfzUnlockConfirmDialog0.getWindow().getDecorView());
    }

    public NfzUnlockConfirmDialog_ViewBinding(NfzUnlockConfirmDialog nfzUnlockConfirmDialog0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.1(NfzUnlockConfirmDialog_ViewBinding nfzUnlockConfirmDialog_ViewBinding0, NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.2(NfzUnlockConfirmDialog_ViewBinding nfzUnlockConfirmDialog_ViewBinding0, NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dRe.showTerms();
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.3 implements CompoundButton.OnCheckedChangeListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.3(NfzUnlockConfirmDialog_ViewBinding nfzUnlockConfirmDialog_ViewBinding0, NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.4 implements CompoundButton.OnCheckedChangeListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.4(NfzUnlockConfirmDialog_ViewBinding nfzUnlockConfirmDialog_ViewBinding0, NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.5 implements CompoundButton.OnCheckedChangeListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.5(NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
                NfzUnlockConfirmDialog_ViewBinding.this = nfzUnlockConfirmDialog_ViewBinding0;
                this.dRe = nfzUnlockConfirmDialog0;
                super();
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.6 extends DebouncingOnClickListener {
            final NfzUnlockConfirmDialog dRe;
            final NfzUnlockConfirmDialog_ViewBinding dRf;

            com.dji.industry.pilot.flightbase.setting.common.NfzUnlockConfirmDialog_ViewBinding.6(NfzUnlockConfirmDialog_ViewBinding nfzUnlockConfirmDialog_ViewBinding0, NfzUnlockConfirmDialog nfzUnlockConfirmDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dRe.onClickCancel();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

