package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {
    private final ViewGroupOverlay aPM;

    ViewGroupOverlayApi18(ViewGroup viewGroup0) {
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void add(Drawable drawable0) {
        this.aPM.add(drawable0);
    }

    @Override  // androidx.transition.ViewGroupOverlayImpl
    public void add(View view0) {
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void clear() {
        this.aPM.clear();
    }

    @Override  // androidx.transition.ViewOverlayImpl
    public void remove(Drawable drawable0) {
    }

    @Override  // androidx.transition.ViewGroupOverlayImpl
    public void remove(View view0) {
    }
}

