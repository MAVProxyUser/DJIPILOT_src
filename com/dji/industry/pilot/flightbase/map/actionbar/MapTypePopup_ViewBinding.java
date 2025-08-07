package com.dji.industry.pilot.flightbase.map.actionbar;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class MapTypePopup_ViewBinding implements Unbinder {
    private MapTypePopup dGS;
    private View dGT;
    private View dGU;
    private View dGV;
    private View dGW;

    public MapTypePopup_ViewBinding(MapTypePopup mapTypePopup0, View view0) {
        this.dGS = mapTypePopup0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A08A6, "method \'onNormalTypeSelected\'");  // id:mission_map_type_normal_iv
        this.dGT = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(mapTypePopup0) {
            final MapTypePopup dGX;
            final MapTypePopup_ViewBinding dGY;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A08A7, "method \'onNormalTypeSelected\'");  // id:mission_map_type_normal_tv
        this.dGU = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(mapTypePopup0) {
            final MapTypePopup dGX;
            final MapTypePopup_ViewBinding dGY;

            {
                MapTypePopup_ViewBinding.this = mapTypePopup_ViewBinding0;
                this.dGX = mapTypePopup0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A08A8, "method \'onSatelliteTypeSelected\'");  // id:mission_map_type_satellite_iv
        this.dGV = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(mapTypePopup0) {
            final MapTypePopup dGX;
            final MapTypePopup_ViewBinding dGY;

            {
                MapTypePopup_ViewBinding.this = mapTypePopup_ViewBinding0;
                this.dGX = mapTypePopup0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dGX.onSatelliteTypeSelected();
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A08A9, "method \'onSatelliteTypeSelected\'");  // id:mission_map_type_satellite_tv
        this.dGW = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(mapTypePopup0) {
            final MapTypePopup dGX;
            final MapTypePopup_ViewBinding dGY;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        if(this.dGS != null) {
            this.dGS = null;
            this.dGT.setOnClickListener(null);
            this.dGT = null;
            this.dGU.setOnClickListener(null);
            this.dGU = null;
            this.dGV.setOnClickListener(null);
            this.dGV = null;
            this.dGW.setOnClickListener(null);
            this.dGW = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

