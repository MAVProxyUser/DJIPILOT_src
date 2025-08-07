package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class RtkTypeSwitchWidget_ViewBinding implements Unbinder {
    private RtkTypeSwitchWidget ewp;
    private View ewq;
    private View ewr;
    private View ews;
    private View ewt;

    public RtkTypeSwitchWidget_ViewBinding(RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
    }

    public RtkTypeSwitchWidget_ViewBinding(RtkTypeSwitchWidget rtkTypeSwitchWidget0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.1 extends DebouncingOnClickListener {
            final RtkTypeSwitchWidget ewu;
            final RtkTypeSwitchWidget_ViewBinding ewv;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.1(RtkTypeSwitchWidget_ViewBinding rtkTypeSwitchWidget_ViewBinding0, RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.2 extends DebouncingOnClickListener {
            final RtkTypeSwitchWidget ewu;
            final RtkTypeSwitchWidget_ViewBinding ewv;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.2(RtkTypeSwitchWidget_ViewBinding rtkTypeSwitchWidget_ViewBinding0, RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.3 extends DebouncingOnClickListener {
            final RtkTypeSwitchWidget ewu;
            final RtkTypeSwitchWidget_ViewBinding ewv;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.3(RtkTypeSwitchWidget_ViewBinding rtkTypeSwitchWidget_ViewBinding0, RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.4 extends DebouncingOnClickListener {
            final RtkTypeSwitchWidget ewu;
            final RtkTypeSwitchWidget_ViewBinding ewv;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget_ViewBinding.4(RtkTypeSwitchWidget_ViewBinding rtkTypeSwitchWidget_ViewBinding0, RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.ewu.setRcSn();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RtkTypeSwitchWidget rtkTypeSwitchWidget0 = this.ewp;
        if(rtkTypeSwitchWidget0 != null) {
            this.ewp = null;
            rtkTypeSwitchWidget0.mRTKTypeSpinnerCell = null;
            rtkTypeSwitchWidget0.mCustomDetailView = null;
            rtkTypeSwitchWidget0.mNRTKActiveTimeTv = null;
            rtkTypeSwitchWidget0.mNRTKBuyBtn = null;
            rtkTypeSwitchWidget0.mRtkCoordinateSpinner = null;
            rtkTypeSwitchWidget0.mRtkSetInfoBtn = null;
            rtkTypeSwitchWidget0.mNtripHost = null;
            rtkTypeSwitchWidget0.mNtripPort = null;
            rtkTypeSwitchWidget0.mNtripUser = null;
            rtkTypeSwitchWidget0.mNtripPwd = null;
            rtkTypeSwitchWidget0.mNtripMountPoint = null;
            rtkTypeSwitchWidget0.mDpsStartBtn = null;
            rtkTypeSwitchWidget0.mRcSnView = null;
            rtkTypeSwitchWidget0.mRcSn = null;
            rtkTypeSwitchWidget0.mRcSnSetBtn = null;
            this.ewq.setOnClickListener(null);
            this.ewq = null;
            this.ewr.setOnClickListener(null);
            this.ewr = null;
            this.ews.setOnClickListener(null);
            this.ews = null;
            this.ewt.setOnClickListener(null);
            this.ewt = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

