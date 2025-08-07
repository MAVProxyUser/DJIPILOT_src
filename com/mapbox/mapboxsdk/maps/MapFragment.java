package com.mapbox.mapboxsdk.maps;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mapbox.mapboxsdk.utils.MapFragmentUtils;
import java.util.List;

public final class MapFragment extends Fragment implements OnMapReadyCallback {
    public interface OnMapViewReadyCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView arg1);
    }

    private final List gUr;
    private MapboxMap gZy;
    private OnMapViewReadyCallback ihu;
    private MapView ihv;

    public static MapFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
        MapFragment mapFragment0 = new MapFragment();
        mapFragment0.setArguments(MapFragmentUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMapOptions0));
        return mapFragment0;
    }

    @Override  // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyCallback onMapReadyCallback0) {
    }

    public static MapFragment ctN() {
    }

    @Override  // android.app.Fragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        if((context0 instanceof OnMapViewReadyCallback)) {
            this.ihu = (OnMapViewReadyCallback)context0;
        }
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.gUr.clear();
    }

    @Override  // android.app.Fragment
    public void onDestroyView() {
    }

    @Override  // android.app.Fragment
    public void onInflate(Context context0, AttributeSet attributeSet0, Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onLowMemory() {
    }

    @Override  // android.app.Fragment
    public void onPause() {
    }

    @Override  // android.app.Fragment
    public void onResume() {
        super.onResume();
        this.ihv.onResume();
    }

    @Override  // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        if(this.ihv != null && !this.ihv.isDestroyed()) {
            this.ihv.onSaveInstanceState(bundle0);
        }
    }

    @Override  // android.app.Fragment
    public void onStart() {
    }

    @Override  // android.app.Fragment
    public void onStop() {
    }

    @Override  // android.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
    }
}

