package com.mapbox.mapboxsdk.maps.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnCompassAnimationListener;

public final class CompassView extends ImageView implements Runnable {
    private boolean bcy;
    public static final long ilS;
    public static final long ilT;
    private static final long ilU;
    private boolean ilV;
    private ViewPropertyAnimatorCompat ilW;
    private OnCompassAnimationListener ilX;
    private float rotation;

    public CompassView(Context context0) {
    }

    public CompassView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.rotation = 0.0f;
        this.ilV = true;
        this.bcy = false;
        this.initialize(context0);
    }

    public CompassView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Illllllllll(double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompassAnimationListener mapboxMap$OnCompassAnimationListener0) {
    }

    public void cwM() {
    }

    public boolean cwN() {
    }

    public boolean cwO() {
    }

    private void cwP() {
    }

    public Drawable getCompassImage() {
    }

    private void initialize(Context context0) {
    }

    public boolean isHidden() {
    }

    public void oo(boolean z) {
    }

    public void op(boolean z) {
    }

    @Override
    public void run() {

        class com.mapbox.mapboxsdk.maps.widgets.CompassView.1 extends ViewPropertyAnimatorListenerAdapter {
            final CompassView ilY;

            com.mapbox.mapboxsdk.maps.widgets.CompassView.1(CompassView compassView0) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }

    }

    public void setCompassImage(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if((z) && !this.isHidden()) {
            this.cwM();
            this.setAlpha(1.0f);
            this.setVisibility(0);
            this.Illllllllll(((double)this.rotation));
            return;
        }
        this.cwM();
        this.setAlpha(0.0f);
        this.setVisibility(4);
    }
}

