package dji.ui.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ViewAnimator;

public class DULParentChildrenViewAnimator extends ViewAnimator {
    public interface RootViewCallback {
        void wj(boolean arg1);
    }

    private Animation muN;
    private Animation muO;
    private Animation muP;
    private Animation muQ;
    private RootViewCallback muR;

    public DULParentChildrenViewAnimator(Context context0) {
    }

    public DULParentChildrenViewAnimator(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.View
    protected void onVisibilityChanged(View view0, int v) {
    }

    @Override  // android.widget.ViewAnimator
    public void setDisplayedChild(int v) {
    }

    public void setRootViewCallback(RootViewCallback dULParentChildrenViewAnimator$RootViewCallback0) {
    }
}

