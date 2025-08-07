package com.dji.industry.pilot.flightbase.map.actionbar;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class PilotMapActionBar_ViewBinding implements Unbinder {
    private PilotMapActionBar dHa;
    private View dHb;
    private View dHc;
    private View dHd;
    private View dHe;

    public PilotMapActionBar_ViewBinding(PilotMapActionBar pilotMapActionBar0) {
    }

    public PilotMapActionBar_ViewBinding(PilotMapActionBar pilotMapActionBar0, View view0) {
        this.dHa = pilotMapActionBar0;
        pilotMapActionBar0.mCompassIcon = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A02C4, "field \'mCompassIcon\'", ImageView.class);  // id:compass_lock_icon
        pilotMapActionBar0.mMapTypeBtn = (BlockEventButton)Utils.findRequiredViewAsType(view0, 0x7F0A0EEB, "field \'mMapTypeBtn\'", BlockEventButton.class);  // id:switch_type_btn
        View view1 = Utils.findRequiredView(view0, 0x7F0A0450, "field \'mFlyZoneLayerBtn\' and method \'onButtonClick\'");  // id:fly_zone_layer_btn
        pilotMapActionBar0.mFlyZoneLayerBtn = (ImageButton)Utils.castView(view1, 0x7F0A0450, "field \'mFlyZoneLayerBtn\'", ImageButton.class);  // id:fly_zone_layer_btn
        this.dHb = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(pilotMapActionBar0) {
            final PilotMapActionBar dHf;
            final PilotMapActionBar_ViewBinding dHg;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dHf.onButtonClick(view0);
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A027C, "method \'onButtonClick\'");  // id:clear_trace_btn
        this.dHc = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(pilotMapActionBar0) {
            final PilotMapActionBar dHf;
            final PilotMapActionBar_ViewBinding dHg;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A023C, "method \'onButtonClick\'");  // id:center_btn
        this.dHd = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(pilotMapActionBar0) {
            final PilotMapActionBar dHf;
            final PilotMapActionBar_ViewBinding dHg;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A02C2, "method \'onButtonClick\'");  // id:compass_lock_btn
        this.dHe = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(pilotMapActionBar0) {
            final PilotMapActionBar dHf;
            final PilotMapActionBar_ViewBinding dHg;

            {
                PilotMapActionBar_ViewBinding.this = pilotMapActionBar_ViewBinding0;
                this.dHf = pilotMapActionBar0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

