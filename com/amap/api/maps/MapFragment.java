package com.amap.api.maps;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class MapFragment extends Fragment {
    private AMap a;
    private IMapFragmentDelegate b;

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate() {
    }

    public static MapFragment newInstance() {
        return MapFragment.newInstance(new AMapOptions());
    }

    public static MapFragment newInstance(AMapOptions aMapOptions0) {
    }

    @Override  // android.app.Fragment
    public void onAttach(Activity activity0) {
    }

    @Override  // android.app.Fragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        try {
            this.getMapFragmentDelegate().onCreate(bundle0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void onDestroy() {
        try {
            this.getMapFragmentDelegate().onDestroy();
            this.a = null;
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        super.onDestroy();
    }

    @Override  // android.app.Fragment
    public void onDestroyView() {
        try {
            this.getMapFragmentDelegate().onDestroyView();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override  // android.app.Fragment
    public void onInflate(Activity activity0, AttributeSet attributeSet0, Bundle bundle0) {
        super.onInflate(activity0, attributeSet0, bundle0);
        try {
            this.getMapFragmentDelegate().onInflate(activity0, new AMapOptions(), bundle0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Fragment
    public void onLowMemory() {
    }

    @Override  // android.app.Fragment
    public void onPause() {
        super.onPause();
        try {
            this.getMapFragmentDelegate().onPause();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.app.Fragment
    public void onResume() {
    }

    @Override  // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.app.Fragment
    public void setArguments(Bundle bundle0) {
        super.setArguments(bundle0);
    }

    @Override  // android.app.Fragment
    public void setUserVisibleHint(boolean z) {
        if(z) {
            this.getMapFragmentDelegate().setVisibility(0);
            return;
        }
        this.getMapFragmentDelegate().setVisibility(8);
    }
}

