package com.google.android.material.tabs;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build.VERSION;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout.LayoutParams;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools.Pool;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public class TabLayout extends HorizontalScrollView {
    class AdapterChangeListener implements OnAdapterChangeListener {
        private boolean autoRefresh;

        AdapterChangeListener(TabLayout tabLayout0) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager0, PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
            if(TabLayout.this.viewPager == viewPager0) {
                TabLayout.this.setPagerAdapter(pagerAdapter1, this.autoRefresh);
            }
        }

        void setAutoRefresh(boolean z) {
        }
    }

    public interface BaseOnTabSelectedListener {
        void onTabReselected(Tab arg1);

        void onTabSelected(Tab arg1);

        void onTabUnselected(Tab arg1);
    }

    public @interface Mode {
    }

    public interface OnTabSelectedListener extends BaseOnTabSelectedListener {
    }

    class PagerAdapterObserver extends DataSetObserver {
        PagerAdapterObserver(TabLayout tabLayout0) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    class SlidingTabIndicator extends LinearLayout {
        private final GradientDrawable defaultSelectionIndicator;
        private ValueAnimator indicatorAnimator;
        private int indicatorLeft;
        private int indicatorRight;
        private int layoutDirection;
        private int selectedIndicatorHeight;
        private final Paint selectedIndicatorPaint;
        int selectedPosition;
        float selectionOffset;

        SlidingTabIndicator(TabLayout tabLayout0, Context context0) {
        }

        void animateIndicatorToPosition(int v, int v1) {

            class com.google.android.material.tabs.TabLayout.SlidingTabIndicator.1 implements ValueAnimator.AnimatorUpdateListener {
                final int val$finalTargetLeft;
                final int val$finalTargetRight;
                final int val$startLeft;
                final int val$startRight;

                com.google.android.material.tabs.TabLayout.SlidingTabIndicator.1(SlidingTabIndicator tabLayout$SlidingTabIndicator0, int v, int v1, int v2, int v3) {
                }

                @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                }
            }


            class com.google.android.material.tabs.TabLayout.SlidingTabIndicator.2 extends AnimatorListenerAdapter {
                final int val$position;

                com.google.android.material.tabs.TabLayout.SlidingTabIndicator.2(int v) {
                    SlidingTabIndicator.this = tabLayout$SlidingTabIndicator0;
                    this.val$position = v;
                    super();
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                }
            }

        }

        private void calculateTabViewContentBounds(TabView tabLayout$TabView0, RectF rectF0) {
            int v = TabView.access$500(tabLayout$TabView0);
            if(v < TabLayout.this.dpToPx(24)) {
                v = TabLayout.this.dpToPx(24);
            }
            int v1 = (tabLayout$TabView0.getLeft() + tabLayout$TabView0.getRight()) / 2;
            rectF0.set(((float)(v1 - v / 2)), 0.0f, ((float)(v1 + v / 2)), 0.0f);
        }

        boolean childrenNeedLayout() {
        }

        @Override  // android.view.View
        public void draw(Canvas canvas0) {
            int v = 0;
            int v1 = TabLayout.this.tabSelectedIndicator == null ? 0 : TabLayout.this.tabSelectedIndicator.getIntrinsicHeight();
            int v2 = this.selectedIndicatorHeight;
            if(v2 >= 0) {
                v1 = v2;
            }
            int v3 = TabLayout.this.tabIndicatorGravity;
            if(v3 == 0) {
                v = this.getHeight() - v1;
                v1 = this.getHeight();
            }
            else {
                switch(v3) {
                    case 1: {
                        v = (this.getHeight() - v1) / 2;
                        v1 = (this.getHeight() + v1) / 2;
                        break;
                    }
                    case 2: {
                        break;
                    }
                    default: {
                        v1 = v3 == 3 ? this.getHeight() : 0;
                    }
                }
            }
            if(this.indicatorLeft >= 0 && this.indicatorRight > this.indicatorLeft) {
                Drawable drawable0 = TabLayout.this.tabSelectedIndicator == null ? this.defaultSelectionIndicator : TabLayout.this.tabSelectedIndicator;
                Drawable drawable1 = DrawableCompat.Wwwwwwwww(drawable0);
                drawable1.setBounds(this.indicatorLeft, v, this.indicatorRight, v1);
                if(this.selectedIndicatorPaint != null) {
                    if(Build.VERSION.SDK_INT == 21) {
                        drawable1.setColorFilter(this.selectedIndicatorPaint.getColor(), PorterDuff.Mode.SRC_IN);
                    }
                    else {
                        DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable1, this.selectedIndicatorPaint.getColor());
                    }
                }
                drawable1.draw(canvas0);
            }
            super.draw(canvas0);
        }

        float getIndicatorPosition() {
        }

        @Override  // android.widget.LinearLayout
        protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        }

        @Override  // android.widget.LinearLayout
        protected void onMeasure(int v, int v1) {
        }

        @Override  // android.widget.LinearLayout
        public void onRtlPropertiesChanged(int v) {
        }

        void setIndicatorPosition(int v, int v1) {
            if(v != this.indicatorLeft || v1 != this.indicatorRight) {
                this.indicatorLeft = v;
                this.indicatorRight = v1;
                ViewCompat.Wwww(this);
            }
        }

        void setIndicatorPositionFromTabPosition(int v, float f) {
        }

        void setSelectedIndicatorColor(int v) {
        }

        void setSelectedIndicatorHeight(int v) {
        }

        private void updateIndicatorPosition() {
        }
    }

    public static class Tab {
        public static final int INVALID_POSITION;
        private CharSequence contentDesc;
        private View customView;
        private Drawable icon;
        public TabLayout parent;
        private int position;
        private Object tag;
        private CharSequence text;
        public TabView view;

        static CharSequence access$100(Tab tabLayout$Tab0) {
        }

        static CharSequence access$200(Tab tabLayout$Tab0) {
            return tabLayout$Tab0.text;
        }

        public CharSequence getContentDescription() {
        }

        public View getCustomView() {
        }

        public Drawable getIcon() {
        }

        public int getPosition() {
        }

        public Object getTag() {
        }

        public CharSequence getText() {
        }

        public boolean isSelected() {
            TabLayout tabLayout0 = this.parent;
            if(tabLayout0 != null) {
                return tabLayout0.getSelectedTabPosition() == this.position;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        void reset() {
            this.parent = null;
            this.view = null;
            this.tag = null;
            this.icon = null;
            this.text = null;
            this.contentDesc = null;
            this.position = -1;
            this.customView = null;
        }

        public void select() {
            TabLayout tabLayout0 = this.parent;
            if(tabLayout0 != null) {
                tabLayout0.selectTab(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public Tab setContentDescription(int v) {
        }

        public Tab setContentDescription(CharSequence charSequence0) {
        }

        public Tab setCustomView(int v) {
        }

        public Tab setCustomView(View view0) {
            this.customView = view0;
            this.updateView();
            return this;
        }

        public Tab setIcon(int v) {
        }

        public Tab setIcon(Drawable drawable0) {
        }

        void setPosition(int v) {
        }

        public Tab setTag(Object object0) {
        }

        public Tab setText(int v) {
        }

        public Tab setText(CharSequence charSequence0) {
        }

        void updateView() {
        }
    }

    public @interface TabGravity {
    }

    public @interface TabIndicatorGravity {
    }

    public static class TabLayoutOnPageChangeListener implements OnPageChangeListener {
        private int previousScrollState;
        private int scrollState;
        private final WeakReference tabLayoutRef;

        public TabLayoutOnPageChangeListener(TabLayout tabLayout0) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrollStateChanged(int v) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrolled(int v, float f, int v1) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageSelected(int v) {
        }

        void reset() {
        }
    }

    class TabView extends LinearLayout {
        private Drawable baseBackgroundDrawable;
        private ImageView customIconView;
        private TextView customTextView;
        private View customView;
        private int defaultMaxLines;
        private ImageView iconView;
        private Tab tab;
        private TextView textView;

        public TabView(TabLayout tabLayout0, Context context0) {
        }

        static void access$000(TabView tabLayout$TabView0, Context context0) {
        }

        static void access$300(TabView tabLayout$TabView0, Canvas canvas0) {
        }

        static int access$500(TabView tabLayout$TabView0) {
        }

        private float approximateLineWidth(Layout layout0, int v, float f) {
            return layout0.getLineWidth(v) * (f / layout0.getPaint().getTextSize());
        }

        private void drawBackground(Canvas canvas0) {
        }

        @Override  // android.view.ViewGroup
        protected void drawableStateChanged() {
        }

        private int getContentWidth() {
        }

        public Tab getTab() {
            return this.tab;
        }

        @Override  // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        }

        @Override  // android.widget.LinearLayout
        public void onMeasure(int v, int v1) {
        }

        @Override  // android.view.View
        public boolean performClick() {
        }

        void reset() {
        }

        @Override  // android.view.View
        public void setSelected(boolean z) {
        }

        void setTab(Tab tabLayout$Tab0) {
        }

        final void update() {
        }

        private void updateBackgroundDrawable(Context context0) {
        }

        final void updateOrientation() {
        }

        private void updateTextAndIcon(TextView textView0, ImageView imageView0) {
        }
    }

    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {
        private final ViewPager viewPager;

        public ViewPagerOnTabSelectedListener(ViewPager viewPager0) {
            this.viewPager = viewPager0;
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabReselected(Tab tabLayout$Tab0) {
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabSelected(Tab tabLayout$Tab0) {
        }

        @Override  // com.google.android.material.tabs.TabLayout$BaseOnTabSelectedListener
        public void onTabUnselected(Tab tabLayout$Tab0) {
        }
    }

    private static final int ANIMATION_DURATION;
    static final int DEFAULT_GAP_TEXT_ICON;
    private static final int DEFAULT_HEIGHT;
    private static final int DEFAULT_HEIGHT_WITH_TEXT_ICON;
    static final int FIXED_WRAP_GUTTER_MIN;
    public static final int GRAVITY_CENTER;
    public static final int GRAVITY_FILL;
    public static final int INDICATOR_GRAVITY_BOTTOM;
    public static final int INDICATOR_GRAVITY_CENTER;
    public static final int INDICATOR_GRAVITY_STRETCH;
    public static final int INDICATOR_GRAVITY_TOP;
    private static final int INVALID_WIDTH;
    private static final int MIN_INDICATOR_WIDTH;
    public static final int MODE_FIXED;
    public static final int MODE_SCROLLABLE;
    private static final int TAB_MIN_WIDTH_MARGIN;
    private AdapterChangeListener adapterChangeListener;
    private int contentInsetStart;
    private BaseOnTabSelectedListener currentVpSelectedListener;
    boolean inlineLabel;
    int mode;
    private TabLayoutOnPageChangeListener pageChangeListener;
    private PagerAdapter pagerAdapter;
    private DataSetObserver pagerAdapterObserver;
    private final int requestedTabMaxWidth;
    private final int requestedTabMinWidth;
    private ValueAnimator scrollAnimator;
    private final int scrollableTabMinWidth;
    private BaseOnTabSelectedListener selectedListener;
    private final ArrayList selectedListeners;
    private Tab selectedTab;
    private boolean setupViewPagerImplicitly;
    private final SlidingTabIndicator slidingTabIndicator;
    final int tabBackgroundResId;
    int tabGravity;
    ColorStateList tabIconTint;
    PorterDuff.Mode tabIconTintMode;
    int tabIndicatorAnimationDuration;
    boolean tabIndicatorFullWidth;
    int tabIndicatorGravity;
    int tabMaxWidth;
    int tabPaddingBottom;
    int tabPaddingEnd;
    int tabPaddingStart;
    int tabPaddingTop;
    private static final Pool tabPool;
    ColorStateList tabRippleColorStateList;
    Drawable tabSelectedIndicator;
    int tabTextAppearance;
    ColorStateList tabTextColors;
    float tabTextMultiLineSize;
    float tabTextSize;
    private final RectF tabViewContentBounds;
    private final Pool tabViewPool;
    private final ArrayList tabs;
    boolean unboundedRipple;
    ViewPager viewPager;

    static {
    }

    public TabLayout(Context context0) {
    }

    public TabLayout(Context context0, AttributeSet attributeSet0) {
    }

    public TabLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    static RectF access$400(TabLayout tabLayout0) {
    }

    public void addOnTabSelectedListener(BaseOnTabSelectedListener tabLayout$BaseOnTabSelectedListener0) {
    }

    public void addTab(Tab tabLayout$Tab0) {
        this.addTab(tabLayout$Tab0, this.tabs.isEmpty());
    }

    public void addTab(Tab tabLayout$Tab0, int v) {
    }

    public void addTab(Tab tabLayout$Tab0, int v, boolean z) {
    }

    public void addTab(Tab tabLayout$Tab0, boolean z) {
    }

    private void addTabFromItemView(TabItem tabItem0) {
        Tab tabLayout$Tab0 = this.newTab();
        if(tabItem0.text != null) {
            tabLayout$Tab0.setText(tabItem0.text);
        }
        if(tabItem0.icon != null) {
            tabLayout$Tab0.setIcon(tabItem0.icon);
        }
        if(tabItem0.customLayout != 0) {
            tabLayout$Tab0.setCustomView(tabItem0.customLayout);
        }
        if(!TextUtils.isEmpty(tabItem0.getContentDescription())) {
            tabLayout$Tab0.setContentDescription(tabItem0.getContentDescription());
        }
        this.addTab(tabLayout$Tab0);
    }

    private void addTabView(Tab tabLayout$Tab0) {
        TabView tabLayout$TabView0 = tabLayout$Tab0.view;
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = this.createLayoutParamsForTabs();
        this.slidingTabIndicator.addView(tabLayout$TabView0, tabLayout$Tab0.getPosition(), linearLayout$LayoutParams0);
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0) {
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, int v) {
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.widget.HorizontalScrollView
    public void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.addViewInternal(view0);
    }

    private void addViewInternal(View view0) {
        if((view0 instanceof TabItem)) {
            this.addTabFromItemView(((TabItem)view0));
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private void animateToTab(int v) {
    }

    private void applyModeAndGravity() {
    }

    private int calculateScrollXForTab(int v, float f) {
    }

    public void clearOnTabSelectedListeners() {
    }

    private void configureTab(Tab tabLayout$Tab0, int v) {
    }

    private static ColorStateList createColorStateList(int v, int v1) {
    }

    private LinearLayout.LayoutParams createLayoutParamsForTabs() {
    }

    protected Tab createTabFromPool() {
    }

    private TabView createTabView(Tab tabLayout$Tab0) {
    }

    private void dispatchTabReselected(Tab tabLayout$Tab0) {
    }

    private void dispatchTabSelected(Tab tabLayout$Tab0) {
        for(int v = this.selectedListeners.size() - 1; v >= 0; --v) {
            ((BaseOnTabSelectedListener)this.selectedListeners.get(v)).onTabSelected(tabLayout$Tab0);
        }
    }

    private void dispatchTabUnselected(Tab tabLayout$Tab0) {
    }

    int dpToPx(int v) {
    }

    private void ensureScrollAnimator() {

        class com.google.android.material.tabs.TabLayout.1 implements ValueAnimator.AnimatorUpdateListener {
            com.google.android.material.tabs.TabLayout.1() {
                TabLayout.this = tabLayout0;
                super();
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateDefaultLayoutParams();
    }

    private int getDefaultHeight() {
        int v = this.tabs.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Tab tabLayout$Tab0 = (Tab)this.tabs.get(v1);
            if(tabLayout$Tab0 != null && tabLayout$Tab0.getIcon() != null && !TextUtils.isEmpty(tabLayout$Tab0.getText())) {
                return this.inlineLabel ? 0x30 : 72;
            }
        }
        return 0x30;
    }

    public int getSelectedTabPosition() {
    }

    public Tab getTabAt(int v) {
    }

    public int getTabCount() {
    }

    public int getTabGravity() {
        return this.tabGravity;
    }

    public ColorStateList getTabIconTint() {
    }

    public int getTabIndicatorGravity() {
    }

    int getTabMaxWidth() {
        return this.tabMaxWidth;
    }

    private int getTabMinWidth() {
    }

    public int getTabMode() {
    }

    public ColorStateList getTabRippleColor() {
    }

    private int getTabScrollRange() {
        return Math.max(0, this.slidingTabIndicator.getWidth() - this.getWidth() - this.getPaddingLeft() - this.getPaddingRight());
    }

    public Drawable getTabSelectedIndicator() {
    }

    public ColorStateList getTabTextColors() {
        return this.tabTextColors;
    }

    public boolean hasUnboundedRipple() {
    }

    public boolean isInlineLabel() {
    }

    public boolean isTabIndicatorFullWidth() {
    }

    public Tab newTab() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.widget.HorizontalScrollView
    protected void onMeasure(int v, int v1) {
        int v2 = this.dpToPx(this.getDefaultHeight()) + this.getPaddingTop() + this.getPaddingBottom();
        switch(View.MeasureSpec.getMode(v1)) {
            case 0x80000000: {
                v1 = View.MeasureSpec.makeMeasureSpec(Math.min(v2, View.MeasureSpec.getSize(v1)), 0x40000000);
                break;
            }
            case 0: {
                v1 = View.MeasureSpec.makeMeasureSpec(v2, 0x40000000);
            }
        }
        int v3 = View.MeasureSpec.getSize(v);
        if(View.MeasureSpec.getMode(v) != 0) {
            this.tabMaxWidth = this.requestedTabMaxWidth > 0 ? this.requestedTabMaxWidth : v3 - this.dpToPx(56);
        }
        super.onMeasure(v, v1);
        if(this.getChildCount() == 1) {
            int v4 = 0;
            View view0 = this.getChildAt(0);
            switch(this.mode) {
                case 0: {
                    if(view0.getMeasuredWidth() < this.getMeasuredWidth()) {
                        v4 = 1;
                    }
                    break;
                }
                case 1: {
                    if(view0.getMeasuredWidth() != this.getMeasuredWidth()) {
                        v4 = 1;
                    }
                }
            }
            if(v4 != 0) {
                int v5 = TabLayout.getChildMeasureSpec(v1, this.getPaddingTop() + this.getPaddingBottom(), view0.getLayoutParams().height);
                view0.measure(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0x40000000), v5);
            }
        }
    }

    void populateFromPagerAdapter() {
    }

    protected boolean releaseFromTabPool(Tab tabLayout$Tab0) {
    }

    public void removeAllTabs() {
    }

    public void removeOnTabSelectedListener(BaseOnTabSelectedListener tabLayout$BaseOnTabSelectedListener0) {
    }

    public void removeTab(Tab tabLayout$Tab0) {
    }

    public void removeTabAt(int v) {
    }

    private void removeTabViewAt(int v) {
    }

    void selectTab(Tab tabLayout$Tab0) {
        this.selectTab(tabLayout$Tab0, true);
    }

    void selectTab(Tab tabLayout$Tab0, boolean z) {
        Tab tabLayout$Tab1 = this.selectedTab;
        if(tabLayout$Tab1 != tabLayout$Tab0) {
            int v = tabLayout$Tab0 == null ? -1 : tabLayout$Tab0.getPosition();
            if(z) {
                if((tabLayout$Tab1 == null || tabLayout$Tab1.getPosition() == -1) && v != -1) {
                    this.setScrollPosition(v, 0.0f, true);
                }
                else {
                    this.animateToTab(v);
                }
                if(v != -1) {
                    this.setSelectedTabView(v);
                }
            }
            this.selectedTab = tabLayout$Tab0;
            if(tabLayout$Tab1 != null) {
                this.dispatchTabUnselected(tabLayout$Tab1);
            }
            if(tabLayout$Tab0 != null) {
                this.dispatchTabSelected(tabLayout$Tab0);
            }
        }
        else if(tabLayout$Tab1 != null) {
            this.dispatchTabReselected(tabLayout$Tab0);
            this.animateToTab(tabLayout$Tab0.getPosition());
            return;
        }
    }

    public void setInlineLabel(boolean z) {
    }

    public void setInlineLabelResource(int v) {
    }

    public void setOnTabSelectedListener(BaseOnTabSelectedListener tabLayout$BaseOnTabSelectedListener0) {
    }

    void setPagerAdapter(PagerAdapter pagerAdapter0, boolean z) {
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.ensureScrollAnimator();
        this.scrollAnimator.addListener(animator$AnimatorListener0);
    }

    public void setScrollPosition(int v, float f, boolean z) {
    }

    void setScrollPosition(int v, float f, boolean z, boolean z1) {
    }

    public void setSelectedTabIndicator(int v) {
    }

    public void setSelectedTabIndicator(Drawable drawable0) {
    }

    public void setSelectedTabIndicatorColor(int v) {
    }

    public void setSelectedTabIndicatorGravity(int v) {
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int v) {
        this.slidingTabIndicator.setSelectedIndicatorHeight(v);
    }

    private void setSelectedTabView(int v) {
    }

    public void setTabGravity(int v) {
    }

    public void setTabIconTint(ColorStateList colorStateList0) {
    }

    public void setTabIconTintResource(int v) {
    }

    public void setTabIndicatorFullWidth(boolean z) {
    }

    public void setTabMode(int v) {
    }

    public void setTabRippleColor(ColorStateList colorStateList0) {
    }

    public void setTabRippleColorResource(int v) {
        this.setTabRippleColor(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    public void setTabTextColors(int v, int v1) {
    }

    public void setTabTextColors(ColorStateList colorStateList0) {
    }

    public void setTabsFromPagerAdapter(PagerAdapter pagerAdapter0) {
    }

    public void setUnboundedRipple(boolean z) {
    }

    public void setUnboundedRippleResource(int v) {
        this.setUnboundedRipple(this.getResources().getBoolean(v));
    }

    private void setupWithViewPager(ViewPager viewPager0, boolean z, boolean z1) {
    }

    public void setupWithViewPager(ViewPager viewPager0) {
    }

    public void setupWithViewPager(ViewPager viewPager0, boolean z) {
    }

    @Override  // android.widget.HorizontalScrollView
    public boolean shouldDelayChildPressedState() {
    }

    private void updateAllTabs() {
    }

    private void updateTabViewLayoutParams(LinearLayout.LayoutParams linearLayout$LayoutParams0) {
    }

    void updateTabViews(boolean z) {
    }
}

