package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.ActionMode;
import androidx.core.view.ViewPropertyAnimatorCompat;

public class ActionBarContextView extends AbsActionBarView {
    private static final String TAG;
    private View dK;
    private View jN;
    private TextView jO;
    private int jP;
    private int jQ;
    private boolean jR;
    private int jS;
    private CharSequence mSubtitle;
    private CharSequence mTitle;
    private LinearLayout mTitleLayout;
    private TextView mTitleView;

    public ActionBarContextView(Context context0) {
    }

    public ActionBarContextView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.actionModeStyle);
    }

    public ActionBarContextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public void Kkkkkkkkk(int v) {
    }

    public void Uuuuuuuuu() {
    }

    public void Uuuuuuuuuu() {
    }

    private void Uuuuuuuuuuu() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean Uuuuuuuuuuuu() {
        return super.Uuuuuuuuuuuu();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode actionMode0) {

        class androidx.appcompat.widget.ActionBarContextView.1 implements View.OnClickListener {
            final ActionMode jT;
            final ActionBarContextView jU;

            androidx.appcompat.widget.ActionBarContextView.1(ActionBarContextView actionBarContextView0, ActionMode actionMode0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public ViewPropertyAnimatorCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean canShowOverflowMenu() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public void dismissPopupMenus() {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public int getAnimatedVisibility() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public int getContentHeight() {
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    public CharSequence getTitle() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean hideOverflowMenu() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean isOverflowMenuShowPending() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean isOverflowMenuShowing() {
    }

    public boolean isTitleOptional() {
        return this.jR;
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean onHoverEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public void postShowOverflowMenu() {
        super.postShowOverflowMenu();
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int v) {
    }

    public void setCustomView(View view0) {
    }

    public void setSubtitle(CharSequence charSequence0) {
    }

    public void setTitle(CharSequence charSequence0) {
    }

    public void setTitleOptional(boolean z) {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public void setVisibility(int v) {
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
    }

    @Override  // androidx.appcompat.widget.AbsActionBarView
    public boolean showOverflowMenu() {
    }
}

