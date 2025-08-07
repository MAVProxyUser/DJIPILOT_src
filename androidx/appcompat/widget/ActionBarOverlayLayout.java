package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window.Callback;
import android.widget.OverScroller;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;

public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent {
    public interface ActionBarVisibilityCallback {
        void Illllllllll();

        void Illlllllllll();

        void Illlllllllllll();

        void Illlllllllllllll();

        void Wwwwwwwwwwwwwwwwwwwwww(boolean arg1);

        void onWindowVisibilityChanged(int arg1);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }
    }

    static final int[] Kkkkkkkk;
    private static final String TAG;
    private DecorToolbar cb;
    private boolean dx;
    private int jV;
    private int jW;
    private ContentFrameLayout jX;
    ActionBarContainer jY;
    private Drawable jZ;
    private boolean ka;
    private boolean kb;
    private boolean kc;
    boolean kd;
    private int kf;
    private int kg;
    private final Rect kh;
    private final Rect kj;
    private final Rect kk;
    private final Rect kl;
    private final Rect km;
    private final Rect kn;
    private final Rect ko;
    private ActionBarVisibilityCallback kp;
    private static final int kq;
    private OverScroller kr;
    ViewPropertyAnimator kt;
    final AnimatorListenerAdapter ku;
    private final Runnable kv;
    private final Runnable kx;
    private final NestedScrollingParentHelper ky;

    static {
        ActionBarOverlayLayout.Kkkkkkkk = new int[]{attr.actionBarSize, 0x1010059};
    }

    public ActionBarOverlayLayout(Context context0) {
    }

    public ActionBarOverlayLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean Illllllll() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean Illlllllll() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Kkkkkkkk() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Kkkkkkkk(int v) {
    }

    private void Uu() {
    }

    private void Uuu() {
    }

    private void Uuuu() {
    }

    void Uuuuu() {
    }

    void Uuuuuu() {
    }

    protected LayoutParams Uuuuuuu() {
    }

    public boolean Uuuuuuuu() {
        return this.kb;
    }

    private DecorToolbar Wwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        if((view0 instanceof DecorToolbar)) {
            return (DecorToolbar)view0;
        }
        if((view0 instanceof Toolbar)) {
            return ((Toolbar)view0).getWrapper();
        }
        throw new IllegalStateException("Can\'t make a decor toolbar out of " + view0.getClass().getSimpleName());
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseArray sparseArray0) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0, Callback menuPresenter$Callback0) {
        this.Uuuuuu();
        this.cb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menu0, menuPresenter$Callback0);
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void Xxxxxxxxxx() {
    }

    private void Xxxxxxxxxxx() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean canShowOverflowMenu() {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof LayoutParams;
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected boolean fitSystemWindows(Rect rect0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new LayoutParams(viewGroup$LayoutParams0);
    }

    public int getActionBarHideOffset() {
        return this.jY == null ? 0 : -((int)this.jY.getTranslationY());
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public CharSequence getTitle() {
        this.Uuuuuu();
        return this.cb.getTitle();
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean hideOverflowMenu() {
    }

    private void init(Context context0) {
        TypedArray typedArray0 = this.getContext().getTheme().obtainStyledAttributes(ActionBarOverlayLayout.Kkkkkkkk);
        this.jV = typedArray0.getDimensionPixelSize(0, 0);
        this.jZ = typedArray0.getDrawable(1);
        this.setWillNotDraw(this.jZ == null);
        typedArray0.recycle();
        this.ka = false;
        this.kr = new OverScroller(context0);
    }

    public boolean isHideOnContentScrollEnabled() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean isOverflowMenuShowPending() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean isOverflowMenuShowing() {
    }

    @Override  // android.view.View
    protected void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        int v6;
        this.Uuuuuu();
        this.measureChildWithMargins(this.jY, v, 0, v1, 0);
        LayoutParams actionBarOverlayLayout$LayoutParams0 = (LayoutParams)this.jY.getLayoutParams();
        int v2 = Math.max(0, this.jY.getMeasuredWidth() + actionBarOverlayLayout$LayoutParams0.leftMargin + actionBarOverlayLayout$LayoutParams0.rightMargin);
        int v3 = Math.max(0, this.jY.getMeasuredHeight() + actionBarOverlayLayout$LayoutParams0.topMargin + actionBarOverlayLayout$LayoutParams0.bottomMargin);
        int v4 = View.combineMeasuredStates(0, this.jY.getMeasuredState());
        int v5 = (ViewCompat.Illllllllllllllllll(this) & 0x100) == 0 ? 0 : 1;
        if(v5 == 0) {
            v6 = this.jY.getVisibility() == 8 ? 0 : this.jY.getMeasuredHeight();
        }
        else {
            v6 = this.jV;
            if((this.kc) && this.jY.getTabContainer() != null) {
                v6 += this.jV;
            }
        }
        this.kk.set(this.kh);
        this.kn.set(this.kl);
        if(!this.kb && v5 == 0) {
            this.kk.top += v6;
            this.kk.bottom = this.kk.bottom;
        }
        else {
            this.kn.top += v6;
            this.kn.bottom = this.kn.bottom;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jX, this.kk, true, true, true, true);
        if(!this.ko.equals(this.kn)) {
            this.ko.set(this.kn);
            this.jX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kn);
        }
        this.measureChildWithMargins(this.jX, v, 0, v1, 0);
        LayoutParams actionBarOverlayLayout$LayoutParams1 = (LayoutParams)this.jX.getLayoutParams();
        int v7 = Math.max(v2, this.jX.getMeasuredWidth() + actionBarOverlayLayout$LayoutParams1.leftMargin + actionBarOverlayLayout$LayoutParams1.rightMargin);
        int v8 = Math.max(v3, this.jX.getMeasuredHeight() + actionBarOverlayLayout$LayoutParams1.topMargin + actionBarOverlayLayout$LayoutParams1.bottomMargin);
        int v9 = View.combineMeasuredStates(v4, this.jX.getMeasuredState());
        int v10 = v7 + (this.getPaddingLeft() + this.getPaddingRight());
        int v11 = Math.max(v8 + (this.getPaddingTop() + this.getPaddingBottom()), this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(View.resolveSizeAndState(Math.max(v10, this.getSuggestedMinimumWidth()), v, v9), View.resolveSizeAndState(v11, v1, v9 << 16));
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if((this.dx) && (z)) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1)) {
                this.Xxxxxxxxxxx();
            }
            else {
                this.Uu();
            }
            this.kd = true;
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view0, float f, float f1) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view0, View view1, int v) {
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view0, View view1, int v) {
        return (v & 2) == 0 || this.jY.getVisibility() != 0 ? false : this.dx;
    }

    @Override  // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view0) {
    }

    @Override  // android.view.View
    public void onWindowSystemUiVisibilityChanged(int v) {
    }

    @Override  // android.view.View
    protected void onWindowVisibilityChanged(int v) {
    }

    public void setActionBarHideOffset(int v) {
    }

    public void setActionBarVisibilityCallback(ActionBarVisibilityCallback actionBarOverlayLayout$ActionBarVisibilityCallback0) {
    }

    public void setHasNonEmbeddedTabs(boolean z) {
    }

    public void setHideOnContentScrollEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setIcon(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setIcon(Drawable drawable0) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setLogo(int v) {
    }

    public void setOverlayMode(boolean z) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setUiOptions(int v) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback window$Callback0) {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence0) {
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
    }

    @Override  // androidx.appcompat.widget.DecorContentParent
    public boolean showOverflowMenu() {
    }

    class androidx.appcompat.widget.ActionBarOverlayLayout.1 extends AnimatorListenerAdapter {
        final ActionBarOverlayLayout kz;

        androidx.appcompat.widget.ActionBarOverlayLayout.1(ActionBarOverlayLayout actionBarOverlayLayout0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationCancel(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }
    }


    class androidx.appcompat.widget.ActionBarOverlayLayout.2 implements Runnable {
        final ActionBarOverlayLayout kz;

        androidx.appcompat.widget.ActionBarOverlayLayout.2(ActionBarOverlayLayout actionBarOverlayLayout0) {
        }

        @Override
        public void run() {
        }
    }


    class androidx.appcompat.widget.ActionBarOverlayLayout.3 implements Runnable {
        final ActionBarOverlayLayout kz;

        androidx.appcompat.widget.ActionBarOverlayLayout.3(ActionBarOverlayLayout actionBarOverlayLayout0) {
        }

        @Override
        public void run() {
        }
    }

}

