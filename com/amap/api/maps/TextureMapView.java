package com.amap.api.maps;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class TextureMapView extends FrameLayout {
    private IMapFragmentDelegate a;
    private AMap b;
    private int c;

    public TextureMapView(Context context0) {
    }

    public TextureMapView(Context context0, AttributeSet attributeSet0) {
    }

    public TextureMapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public TextureMapView(Context context0, AMapOptions aMapOptions0) {
    }

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate() {
    }

    public final void onCreate(Bundle bundle0) {
    }

    public final void onDestroy() {
        try {
            this.getMapFragmentDelegate().onDestroy();
            this.b = null;
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void onLowMemory() {
    }

    public final void onPause() {
    }

    public final void onResume() {
    }

    public final void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

