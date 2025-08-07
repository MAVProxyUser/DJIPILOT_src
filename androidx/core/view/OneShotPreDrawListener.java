package androidx.core.view;

import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;

public final class OneShotPreDrawListener implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    private ViewTreeObserver XY;
    private final Runnable XZ;
    private final View mView;

    private OneShotPreDrawListener(View view0, Runnable runnable0) {
    }

    public static OneShotPreDrawListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Runnable runnable0) {
        if(view0 != null) {
            if(runnable0 != null) {
                OneShotPreDrawListener oneShotPreDrawListener0 = new OneShotPreDrawListener(view0, runnable0);
                view0.getViewTreeObserver().addOnPreDrawListener(oneShotPreDrawListener0);
                view0.addOnAttachStateChangeListener(oneShotPreDrawListener0);
                return oneShotPreDrawListener0;
            }
            throw new NullPointerException("runnable == null");
        }
        throw new NullPointerException("view == null");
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
        this.removeListener();
    }

    public void removeListener() {
    }
}

