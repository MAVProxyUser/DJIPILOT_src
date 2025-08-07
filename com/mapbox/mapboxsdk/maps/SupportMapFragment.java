package com.mapbox.mapboxsdk.maps;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.List;

public class SupportMapFragment extends Fragment implements OnMapReadyCallback {
    private final List gUr;
    private MapboxMap gZy;
    private OnMapViewReadyCallback ihu;
    private MapView ihv;

    public static SupportMapFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMapOptions mapboxMapOptions0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.OnMapReadyCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyCallback onMapReadyCallback0) {
        MapboxMap mapboxMap0 = this.gZy;
        if(mapboxMap0 == null) {
            this.gUr.add(onMapReadyCallback0);
            return;
        }
        onMapReadyCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap0);
    }

    public static SupportMapFragment cvH() {
        return new SupportMapFragment();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        if((context0 instanceof OnMapViewReadyCallback)) {
            this.ihu = (OnMapViewReadyCallback)context0;
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onInflate(Context context0, AttributeSet attributeSet0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onLowMemory() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onPause() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.ihv.onResume();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
    }
}

