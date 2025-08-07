package androidx.viewpager.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;

public class PagerTitleStrip extends ViewGroup {
    class PageListener extends DataSetObserver implements OnAdapterChangeListener, OnPageChangeListener {
        final PagerTitleStrip aVt;
        private int mScrollState;

        PageListener(PagerTitleStrip pagerTitleStrip0) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager0, PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
            this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwww.getCurrentItem(), this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwww.getAdapter());
            this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwww.getCurrentItem(), (this.aVt.Wwwwwwwwwwwwwwwwwwwww >= 0.0f ? this.aVt.Wwwwwwwwwwwwwwwwwwwww : 0.0f), true);
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrollStateChanged(int v) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrolled(int v, float f, int v1) {
            if((f > 0.5f)) {
                ++v;
            }
            this.aVt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, f, false);
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageSelected(int v) {
        }
    }

    static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {
        private Locale fB;

        SingleLineAllCapsTransform(Context context0) {
        }

        @Override  // android.text.method.ReplacementTransformationMethod
        public CharSequence getTransformation(CharSequence charSequence0, View view0) {
        }
    }

    private static final int[] Kkkkkkkk;
    float Wwwwwwwwwwwwwwwwwwwww;
    private WeakReference Wwwwwwwwwwwwwwwwwwwwwww;
    ViewPager Wwwwwwwwwwwwwwwwwwwwwwwww;
    TextView aVg;
    TextView aVh;
    TextView aVi;
    private int aVj;
    private int aVk;
    private boolean aVl;
    private boolean aVm;
    private final PageListener aVn;
    private static final int[] aVo;
    private static final float aVp;
    private static final int aVq;
    private int aVr;
    int aVs;
    private int mGravity;

    static {
    }

    public PagerTitleStrip(Context context0) {
    }

    public PagerTitleStrip(Context context0, AttributeSet attributeSet0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PagerAdapter pagerAdapter0) {
    }

    int getMinHeight() {
    }

    public int getTextSpacing() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager0 = this.Wwwwwwwwwwwwwwwwwwwwwwwww;
        if(viewPager0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewPager0.getAdapter(), null);
            this.Wwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            this.Wwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aVn);
            this.Wwwwwwwwwwwwwwwwwwwwwwwww = null;
        }
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if(!this.aVl) {
            super.requestLayout();
        }
    }

    public void setGravity(int v) {
        this.mGravity = v;
        this.requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
    }

    private static void setSingleLineAllCaps(TextView textView0) {
    }

    public void setTextColor(int v) {
    }

    public void setTextSize(int v, float f) {
    }

    public void setTextSpacing(int v) {
    }
}

