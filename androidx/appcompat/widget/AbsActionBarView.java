package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.styleable;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

abstract class AbsActionBarView extends ViewGroup {
    public class VisibilityAnimListener implements ViewPropertyAnimatorListener {
        final AbsActionBarView jB;
        private boolean jC;
        int jD;

        protected VisibilityAnimListener(AbsActionBarView absActionBarView0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.core.view.ViewPropertyAnimatorListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        public VisibilityAnimListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat0, int v) {
        }
    }

    protected ViewPropertyAnimatorCompat jA;
    private static final int jw;
    protected final VisibilityAnimListener jx;
    protected ActionMenuPresenter jy;
    protected int jz;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    protected ActionMenuView mMenuView;
    protected final Context mPopupContext;

    AbsActionBarView(Context context0) {
    }

    AbsActionBarView(Context context0, AttributeSet attributeSet0) {
    }

    AbsActionBarView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Kkkkkkkkk(int v) {
    }

    public boolean Uuuuuuuuuuuu() {
        return this.jy != null && (this.jy.Uuuuuuuuuuuu());
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbsActionBarView absActionBarView0, int v) {
        absActionBarView0.super.setVisibility(v);
    }

    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    protected static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbsActionBarView absActionBarView0, int v) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, boolean z) {
        int v3 = view0.getMeasuredWidth();
        int v4 = view0.getMeasuredHeight();
        int v5 = v1 + (v2 - v4) / 2;
        if(z) {
            view0.layout(v - v3, v5, v, v4 + v5);
            return z ? -v3 : v3;
        }
        view0.layout(v, v5, v + v3, v4 + v5);
        return z ? -v3 : v3;
    }

    public boolean canShowOverflowMenu() {
        return (this.Uuuuuuuuuuuu()) && this.getVisibility() == 0;
    }

    public void dismissPopupMenus() {
    }

    public int getAnimatedVisibility() {
    }

    public int getContentHeight() {
    }

    public boolean hideOverflowMenu() {
        return this.jy == null ? false : this.jy.hideOverflowMenu();
    }

    public boolean isOverflowMenuShowPending() {
    }

    public boolean isOverflowMenuShowing() {
        return this.jy == null ? false : this.jy.isOverflowMenuShowing();
    }

    @Override  // android.view.View
    protected void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(null, styleable.ActionBar, attr.actionBarStyle, 0);
        this.setContentHeight(typedArray0.getLayoutDimension(styleable.ActionBar_height, 0));
        typedArray0.recycle();
        ActionMenuPresenter actionMenuPresenter0 = this.jy;
        if(actionMenuPresenter0 != null) {
            actionMenuPresenter0.onConfigurationChanged(configuration0);
        }
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void postShowOverflowMenu() {

        class androidx.appcompat.widget.AbsActionBarView.1 implements Runnable {
            final AbsActionBarView jB;

            androidx.appcompat.widget.AbsActionBarView.1(AbsActionBarView absActionBarView0) {
            }

            @Override
            public void run() {
                this.jB.showOverflowMenu();
            }
        }

    }

    public void setContentHeight(int v) {
        this.jz = v;
        this.requestLayout();
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    public boolean showOverflowMenu() {
        return this.jy == null ? false : this.jy.showOverflowMenu();
    }
}

