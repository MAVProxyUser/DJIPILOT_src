package com.amap.api.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class TextureSupportMapFragment extends Fragment {
    private AMap a;
    private IMapFragmentDelegate b;

    private IMapFragmentDelegate a() {
    }

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate(Context context0) {
    }

    public static TextureSupportMapFragment newInstance() {
    }

    public static TextureSupportMapFragment newInstance(AMapOptions aMapOptions0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onAttach(Activity activity0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        try {
            this.a().onDestroy();
            this.a = null;
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        super.onDestroy();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onInflate(Activity activity0, AttributeSet attributeSet0, Bundle bundle0) {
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
        try {
            this.a().onResume();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
    }
}

