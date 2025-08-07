package com.amap.api.maps;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class TextureMapFragment extends Fragment {
    private AMap a;
    private IMapFragmentDelegate b;

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate() {
    }

    public static TextureMapFragment newInstance() {
    }

    public static TextureMapFragment newInstance(AMapOptions aMapOptions0) {
    }

    @Override  // android.app.Fragment
    public void onAttach(Activity activity0) {
    }

    @Override  // android.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
    }

    @Override  // android.app.Fragment
    public void onDestroyView() {
    }

    @Override  // android.app.Fragment
    public void onInflate(Activity activity0, AttributeSet attributeSet0, Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onLowMemory() {
        super.onLowMemory();
        try {
            this.getMapFragmentDelegate().onLowMemory();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Fragment
    public void onPause() {
    }

    @Override  // android.app.Fragment
    public void onResume() {
    }

    @Override  // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void setArguments(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void setUserVisibleHint(boolean z) {
    }
}

