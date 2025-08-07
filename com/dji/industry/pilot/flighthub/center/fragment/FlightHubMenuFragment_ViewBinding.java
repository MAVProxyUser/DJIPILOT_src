package com.dji.industry.pilot.flighthub.center.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class FlightHubMenuFragment_ViewBinding implements Unbinder {
    private FlightHubMenuFragment exQ;
    private View exR;
    private View exS;
    private View exT;

    public FlightHubMenuFragment_ViewBinding(FlightHubMenuFragment flightHubMenuFragment0, View view0) {

        class com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final FlightHubMenuFragment exU;
            final FlightHubMenuFragment_ViewBinding exV;

            com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.1(FlightHubMenuFragment_ViewBinding flightHubMenuFragment_ViewBinding0, FlightHubMenuFragment flightHubMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final FlightHubMenuFragment exU;
            final FlightHubMenuFragment_ViewBinding exV;

            com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.2(FlightHubMenuFragment_ViewBinding flightHubMenuFragment_ViewBinding0, FlightHubMenuFragment flightHubMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final FlightHubMenuFragment exU;
            final FlightHubMenuFragment_ViewBinding exV;

            com.dji.industry.pilot.flighthub.center.fragment.FlightHubMenuFragment_ViewBinding.3(FlightHubMenuFragment_ViewBinding flightHubMenuFragment_ViewBinding0, FlightHubMenuFragment flightHubMenuFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FlightHubMenuFragment flightHubMenuFragment0 = this.exQ;
        if(flightHubMenuFragment0 != null) {
            this.exQ = null;
            flightHubMenuFragment0.mFhSettingItem = null;
            flightHubMenuFragment0.mTeamManagerItem = null;
            flightHubMenuFragment0.mHelperItem = null;
            this.exR.setOnClickListener(null);
            this.exR = null;
            this.exS.setOnClickListener(null);
            this.exS = null;
            this.exT.setOnClickListener(null);
            this.exT = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

