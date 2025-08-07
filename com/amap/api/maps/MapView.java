package com.amap.api.maps;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class MapView extends FrameLayout {
    private IMapFragmentDelegate a;
    private AMap b;
    private int c;

    public MapView(Context context0) {
        super(context0);
        this.c = 0;
        this.getMapFragmentDelegate().setContext(context0);
    }

    public MapView(Context context0, AttributeSet attributeSet0) {
    }

    public MapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MapView(Context context0, AMapOptions aMapOptions0) {
    }

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate() {
    }

    public final void onCreate(Bundle bundle0) {
        try {
            this.addView(this.getMapFragmentDelegate().onCreateView(null, null, bundle0), new ViewGroup.LayoutParams(-1, -1));
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void onDestroy() {
    }

    public final void onLowMemory() {
    }

    public final void onPause() {
    }

    public final void onResume() {
    }

    public final void onSaveInstanceState(Bundle bundle0) {
        try {
            this.getMapFragmentDelegate().onSaveInstanceState(bundle0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // android.view.View
    public void setLayerType(int v, Paint paint0) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

