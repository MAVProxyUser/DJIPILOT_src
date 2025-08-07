package androidx.fragment.app;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;

class OneShotPreDrawListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    private ViewTreeObserver XY;
    private final Runnable XZ;
    private final View mView;

    private OneShotPreDrawListener(View view0, Runnable runnable0) {
        this.mView = view0;
        this.XY = view0.getViewTreeObserver();
        this.XZ = runnable0;
    }

    public static OneShotPreDrawListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Runnable runnable0) {
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        this.removeListener();
        this.XZ.run();
        return true;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
    }

    public void removeListener() {
    }
}

