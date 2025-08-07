package com.dji.industry.pilot.flightbase.map.adsb;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class AdsbListView_ViewBinding implements Unbinder {
    private AdsbListView dHu;
    private View dHv;

    public AdsbListView_ViewBinding(AdsbListView adsbListView0) {
    }

    public AdsbListView_ViewBinding(AdsbListView adsbListView0, View view0) {

        class com.dji.industry.pilot.flightbase.map.adsb.AdsbListView_ViewBinding.1 extends DebouncingOnClickListener {
            final AdsbListView dHw;
            final AdsbListView_ViewBinding dHx;

            com.dji.industry.pilot.flightbase.map.adsb.AdsbListView_ViewBinding.1(AdsbListView_ViewBinding adsbListView_ViewBinding0, AdsbListView adsbListView0) {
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

