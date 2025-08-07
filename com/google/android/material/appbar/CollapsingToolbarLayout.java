package com.google.android.material.appbar;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewParent;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.CollapsingTextHelper;

public class CollapsingToolbarLayout extends FrameLayout {
    public static class LayoutParams extends FrameLayout.LayoutParams {
        public static final int COLLAPSE_MODE_OFF;
        public static final int COLLAPSE_MODE_PARALLAX;
        public static final int COLLAPSE_MODE_PIN;
        private static final float DEFAULT_PARALLAX_MULTIPLIER;
        int collapseMode;
        float parallaxMult;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(int v, int v1, int v2) {
            super(v, v1, v2);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
            super(viewGroup$MarginLayoutParams0);
            this.collapseMode = 0;
            this.parallaxMult = 0.5f;
        }

        public LayoutParams(FrameLayout.LayoutParams frameLayout$LayoutParams0) {
        }

        public int getCollapseMode() {
        }

        public float getParallaxMultiplier() {
        }

        public void setCollapseMode(int v) {
        }

        public void setParallaxMultiplier(float f) {
        }
    }

    class OffsetUpdateListener implements OnOffsetChangedListener {
        OffsetUpdateListener(CollapsingToolbarLayout collapsingToolbarLayout0) {
        }

        @Override  // com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        }
    }

    private static final int DEFAULT_SCRIM_ANIMATION_DURATION;
    final CollapsingTextHelper collapsingTextHelper;
    private boolean collapsingTitleEnabled;
    private Drawable contentScrim;
    int currentOffset;
    private boolean drawCollapsingTitle;
    private View dummyView;
    private int expandedMarginBottom;
    private int expandedMarginEnd;
    private int expandedMarginStart;
    private int expandedMarginTop;
    WindowInsetsCompat lastInsets;
    private OnOffsetChangedListener onOffsetChangedListener;
    private boolean refreshToolbar;
    private int scrimAlpha;
    private long scrimAnimationDuration;
    private ValueAnimator scrimAnimator;
    private int scrimVisibleHeightTrigger;
    private boolean scrimsAreShown;
    Drawable statusBarScrim;
    private final Rect tmpRect;
    private Toolbar toolbar;
    private View toolbarDirectChild;
    private int toolbarId;

    public CollapsingToolbarLayout(Context context0) {
    }

    public CollapsingToolbarLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public CollapsingToolbarLayout(Context context0, AttributeSet attributeSet0, int v) {

        class com.google.android.material.appbar.CollapsingToolbarLayout.1 implements OnApplyWindowInsetsListener {
            com.google.android.material.appbar.CollapsingToolbarLayout.1() {
                CollapsingToolbarLayout.this = collapsingToolbarLayout0;
                super();
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
            }
        }

    }

    private void animateScrim(int v) {

        class com.google.android.material.appbar.CollapsingToolbarLayout.2 implements ValueAnimator.AnimatorUpdateListener {
            com.google.android.material.appbar.CollapsingToolbarLayout.2(CollapsingToolbarLayout collapsingToolbarLayout0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                int v = (int)(((Integer)valueAnimator0.getAnimatedValue()));
                CollapsingToolbarLayout.this.setScrimAlpha(v);
            }
        }

    }

    @Override  // android.widget.FrameLayout
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        this.ensureToolbar();
        if(this.toolbar == null) {
            Drawable drawable0 = this.contentScrim;
            if(drawable0 != null && this.scrimAlpha > 0) {
                drawable0.mutate().setAlpha(this.scrimAlpha);
                this.contentScrim.draw(canvas0);
            }
        }
        if((this.collapsingTitleEnabled) && (this.drawCollapsingTitle)) {
            this.collapsingTextHelper.draw(canvas0);
        }
        if(this.statusBarScrim != null && this.scrimAlpha > 0) {
            int v = this.lastInsets == null ? 0 : this.lastInsets.getSystemWindowInsetTop();
            if(v > 0) {
                this.statusBarScrim.setBounds(0, -this.currentOffset, this.getWidth(), v - this.currentOffset);
                this.statusBarScrim.mutate().setAlpha(this.scrimAlpha);
                this.statusBarScrim.draw(canvas0);
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas0, View view0, long v) {
        if(this.contentScrim != null && this.scrimAlpha > 0 && (this.isToolbarChild(view0))) {
            this.contentScrim.mutate().setAlpha(this.scrimAlpha);
            this.contentScrim.draw(canvas0);
            return (super.drawChild(canvas0, view0, v)) || (true);
        }
        return super.drawChild(canvas0, view0, v);
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    private void ensureToolbar() {
    }

    private View findDirectChild(View view0) {
    }

    @Override  // android.widget.FrameLayout
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.widget.FrameLayout
    protected FrameLayout.LayoutParams generateDefaultLayoutParams() {
    }

    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    protected FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new LayoutParams(viewGroup$LayoutParams0);
    }

    public int getCollapsedTitleGravity() {
        return this.collapsingTextHelper.getCollapsedTextGravity();
    }

    public Typeface getCollapsedTitleTypeface() {
    }

    public Drawable getContentScrim() {
    }

    public int getExpandedTitleGravity() {
    }

    public int getExpandedTitleMarginBottom() {
    }

    public int getExpandedTitleMarginEnd() {
        return this.expandedMarginEnd;
    }

    public int getExpandedTitleMarginStart() {
    }

    public int getExpandedTitleMarginTop() {
        return this.expandedMarginTop;
    }

    public Typeface getExpandedTitleTypeface() {
    }

    private static int getHeightWithMargins(View view0) {
    }

    final int getMaxOffsetForPinChild(View view0) {
    }

    int getScrimAlpha() {
    }

    public long getScrimAnimationDuration() {
    }

    public int getScrimVisibleHeightTrigger() {
    }

    public Drawable getStatusBarScrim() {
        return this.statusBarScrim;
    }

    public CharSequence getTitle() {
        return this.collapsingTitleEnabled ? this.collapsingTextHelper.getText() : null;
    }

    static ViewOffsetHelper getViewOffsetHelper(View view0) {
    }

    public boolean isTitleEnabled() {
    }

    private boolean isToolbarChild(View view0) {
        View view1 = this.toolbarDirectChild;
        return view1 != null && view1 != this ? view0 == view1 : view0 == this.toolbar;
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        ViewParent viewParent0 = this.getParent();
        OnOffsetChangedListener appBarLayout$OnOffsetChangedListener0 = this.onOffsetChangedListener;
        if(appBarLayout$OnOffsetChangedListener0 != null && ((viewParent0 instanceof AppBarLayout))) {
            ((AppBarLayout)viewParent0).removeOnOffsetChangedListener(appBarLayout$OnOffsetChangedListener0);
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat windowInsetsCompat0) {
    }

    public void setCollapsedTitleGravity(int v) {
    }

    public void setCollapsedTitleTextAppearance(int v) {
    }

    public void setCollapsedTitleTextColor(int v) {
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList0) {
    }

    public void setCollapsedTitleTypeface(Typeface typeface0) {
    }

    public void setContentScrim(Drawable drawable0) {
    }

    public void setContentScrimColor(int v) {
    }

    public void setContentScrimResource(int v) {
    }

    public void setExpandedTitleColor(int v) {
    }

    public void setExpandedTitleGravity(int v) {
    }

    public void setExpandedTitleMargin(int v, int v1, int v2, int v3) {
    }

    public void setExpandedTitleMarginBottom(int v) {
    }

    public void setExpandedTitleMarginEnd(int v) {
    }

    public void setExpandedTitleMarginStart(int v) {
    }

    public void setExpandedTitleMarginTop(int v) {
    }

    public void setExpandedTitleTextAppearance(int v) {
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList0) {
    }

    public void setExpandedTitleTypeface(Typeface typeface0) {
    }

    void setScrimAlpha(int v) {
    }

    public void setScrimAnimationDuration(long v) {
    }

    public void setScrimVisibleHeightTrigger(int v) {
    }

    public void setScrimsShown(boolean z) {
        this.setScrimsShown(z, (ViewCompat.Illll(this)) && !this.isInEditMode());
    }

    public void setScrimsShown(boolean z, boolean z1) {
    }

    public void setStatusBarScrim(Drawable drawable0) {
    }

    public void setStatusBarScrimColor(int v) {
    }

    public void setStatusBarScrimResource(int v) {
    }

    public void setTitle(CharSequence charSequence0) {
    }

    public void setTitleEnabled(boolean z) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }

    private void updateContentDescriptionFromTitle() {
    }

    private void updateDummyView() {
    }

    final void updateScrimVisibility() {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }
}

