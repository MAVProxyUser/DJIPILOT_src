package com.dji.industry.pilot.flightbase.setting.rtk.connection;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class RtkConnectStatusFragment_ViewBinding implements Unbinder {
    private View etA;
    private View etB;
    private RtkConnectStatusFragment etz;

    public RtkConnectStatusFragment_ViewBinding(RtkConnectStatusFragment rtkConnectStatusFragment0, View view0) {

        class com.dji.industry.pilot.flightbase.setting.rtk.connection.RtkConnectStatusFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final RtkConnectStatusFragment etC;
            final RtkConnectStatusFragment_ViewBinding etD;

            com.dji.industry.pilot.flightbase.setting.rtk.connection.RtkConnectStatusFragment_ViewBinding.1(RtkConnectStatusFragment_ViewBinding rtkConnectStatusFragment_ViewBinding0, RtkConnectStatusFragment rtkConnectStatusFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.etC.onClick(view0);
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.connection.RtkConnectStatusFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final RtkConnectStatusFragment etC;
            final RtkConnectStatusFragment_ViewBinding etD;

            com.dji.industry.pilot.flightbase.setting.rtk.connection.RtkConnectStatusFragment_ViewBinding.2(RtkConnectStatusFragment_ViewBinding rtkConnectStatusFragment_ViewBinding0, RtkConnectStatusFragment rtkConnectStatusFragment0) {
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

