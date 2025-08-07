package com.dji.industry.pilot.flightbase.map;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.tracking.pinpoint.PinPointService;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import java.util.Locale;

public class PointGPSInfoMarker {
    private DJIMap dAa;
    private DJIMarker dGO;
    private View dGP;

    public PointGPSInfoMarker(DJIMap dJIMap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, boolean z) {
        if(this.dGP == null) {
            this.dGP = LayoutInflater.from(Pandora.getContext()).inflate(0x7F0D0381, null);  // layout:view_track_point_map_info
            int v = (int)AndUtil.getDimension(0x7F0701FD);  // dimen:d_240_dp
            this.dGP.setMinimumWidth(v);
            this.dGP.setLayoutParams(new ViewGroup.LayoutParams(v, -2));
        }
        if(this.dGP.getParent() != null) {
            ((ViewGroup)this.dGP.getParent()).removeAllViews();
        }
        TextView textView0 = (TextView)this.dGP.findViewById(0x7F0A013E);  // id:altitude
        TextView textView1 = (TextView)this.dGP.findViewById(0x7F0A0747);  // id:location
        double f = dJILatLng0.altitude;
        if(z) {
            textView0.setText(String.format(Locale.getDefault(), "ALT:%.1fm / ASL:%.1fm", f, ((double)(f + ((double)PinPointService.getInstance().bDk())))));
        }
        else {
            textView0.setText(String.format(Locale.getDefault(), "ALT:%.1fm", f));
        }
        textView1.setText(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0.latitude, dJILatLng0.longitude, PreferencesUtil.getInt("pref_key_gps_format_pattern", 0)));
        FrameLayout frameLayout0 = new FrameLayout(Pandora.getContext());
        frameLayout0.addView(this.dGP);
        frameLayout0.destroyDrawingCache();
        frameLayout0.measure(0, 0);
        frameLayout0.layout(0, 0, frameLayout0.getMeasuredWidth(), frameLayout0.getMeasuredHeight());
        frameLayout0.setDrawingCacheEnabled(true);
        return DJIBitmapDescriptorFactory.Kkkkkkkkk(frameLayout0.getDrawingCache(true));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, boolean z) {
    }

    public void ayg() {
    }

    public void clear() {
    }

    public boolean isShowing() {
    }
}

