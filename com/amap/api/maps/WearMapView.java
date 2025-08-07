package com.amap.api.maps;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.amap.api.mapcore.util.t;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

public class WearMapView extends ViewGroup {
    public interface OnDismissCallback {
        void onDismiss();

        void onNotifySwipe();
    }

    private final String a;
    private IMapFragmentDelegate b;
    private AMap c;
    private View d;
    private SwipeDismissView e;
    private static int f;
    private static int g;
    private int h;

    static {
    }

    public WearMapView(Context context0) {
    }

    public WearMapView(Context context0, AttributeSet attributeSet0) {
    }

    public WearMapView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.a = WearMapView.class.getSimpleName();
        this.h = 0;
        this.h = attributeSet0.getAttributeIntValue(0x10100DC, 0);
        this.getMapFragmentDelegate().setContext(context0);
        this.getMapFragmentDelegate().setVisibility(this.h);
        this.a(context0);
        this.b(context0);
    }

    public WearMapView(Context context0, AMapOptions aMapOptions0) {
    }

    private void a(Context context0) {
        WindowManager windowManager0 = (WindowManager)context0.getSystemService("window");
        if(windowManager0 != null) {
            Display display0 = windowManager0.getDefaultDisplay();
            Point point0 = new Point();
            if(display0 != null) {
                display0.getSize(point0);
            }
            WearMapView.f = point0.x;
            WearMapView.g = point0.y;
        }
    }

    private void a(View view0) {
    }

    private void b(Context context0) {
        this.e = new SwipeDismissView(context0, this);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(((int)(context0.getResources().getDisplayMetrics().density * 30.0f + 0.5f)), WearMapView.g);
        this.e.setBackgroundColor(0);
        this.setBackgroundColor(0);
        this.addView(this.e, viewGroup$LayoutParams0);
    }

    public AMap getMap() {
    }

    protected IMapFragmentDelegate getMapFragmentDelegate() {
        if(this.b == null) {
            this.b = new t(1);
        }
        return this.b;
    }

    public final void onCreate(Bundle bundle0) {
        try {
            this.d = this.getMapFragmentDelegate().onCreateView(null, null, bundle0);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-1, -1);
            this.addView(this.d, 0, viewGroup$LayoutParams0);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void onDestroy() {
    }

    public void onDismiss() {
    }

    public void onEnterAmbient(Bundle bundle0) {
    }

    public void onExitAmbient() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public final void onLowMemory() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public final void onPause() {
    }

    public final void onResume() {
        try {
            this.getMapFragmentDelegate().onResume();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public final void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.view.View
    public void setLayerType(int v, Paint paint0) {
    }

    public void setOnDismissCallbackListener(OnDismissCallback wearMapView$OnDismissCallback0) {
        SwipeDismissView swipeDismissView0 = this.e;
        if(swipeDismissView0 != null) {
            swipeDismissView0.setCallback(wearMapView$OnDismissCallback0);
        }
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

