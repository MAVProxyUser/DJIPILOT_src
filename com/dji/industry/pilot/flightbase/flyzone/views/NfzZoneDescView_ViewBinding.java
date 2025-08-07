package com.dji.industry.pilot.flightbase.flyzone.views;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class NfzZoneDescView_ViewBinding implements Unbinder {
    private NfzZoneDescView dBf;
    private View dBg;

    public NfzZoneDescView_ViewBinding(NfzZoneDescView nfzZoneDescView0) {
    }

    public NfzZoneDescView_ViewBinding(NfzZoneDescView nfzZoneDescView0, View view0) {
        this.dBf = nfzZoneDescView0;
        nfzZoneDescView0.mZoneIco = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A03FF, "field \'mZoneIco\'", ImageView.class);  // id:flight_forbid_desc_zone_ico
        nfzZoneDescView0.mZoneTitle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0400, "field \'mZoneTitle\'", TextView.class);  // id:flight_forbid_desc_zone_title
        nfzZoneDescView0.mZoneDesc = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A03FE, "field \'mZoneDesc\'", TextView.class);  // id:flight_forbid_desc_tv
        View view1 = Utils.findRequiredView(view0, 0x7F0A03FD, "method \'goBack\'");  // id:flight_forbid_desc_ok
        this.dBg = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(nfzZoneDescView0) {
            final NfzZoneDescView dBh;
            final NfzZoneDescView_ViewBinding dBi;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

