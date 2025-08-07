package com.dji.mapkit.core.maps;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.mapkit.core.MapkitOptions;
import java.util.List;

public class DJIMapFragment extends Fragment implements OnDJIMapReadyCallback {
    private DJIMapView gUp;
    private DJIMap gUq;
    private List gUr;

    private MapkitOptions Wwwww(Bundle bundle0) {
    }

    public static DJIMapFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapkitOptions mapkitOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
    }

    @Override  // android.app.Fragment
    public void onDestroyView() {
    }

    @Override  // android.app.Fragment
    public void onLowMemory() {
    }

    @Override  // android.app.Fragment
    public void onPause() {
        super.onPause();
        this.gUp.onPause();
    }

    @Override  // android.app.Fragment
    public void onResume() {
    }

    @Override  // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        this.gUp.onSaveInstanceState(bundle0);
    }

    @Override  // android.app.Fragment
    public void onStart() {
    }

    @Override  // android.app.Fragment
    public void onStop() {
    }

    @Override  // android.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        this.gUp.onCreate(bundle0);
        this.gUp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }
}

