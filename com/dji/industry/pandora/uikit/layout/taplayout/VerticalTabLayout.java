package com.dji.industry.pandora.uikit.layout.taplayout;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;

public class VerticalTabLayout extends ScrollView {
    class OnTabPageChangeListener implements OnPageChangeListener {
        final VerticalTabLayout cip;

        public OnTabPageChangeListener(VerticalTabLayout verticalTabLayout0) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrollStateChanged(int v) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageScrolled(int v, float f, int v1) {
            VerticalTabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cip).QQOOOOOO(f + ((float)v));
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnPageChangeListener
        public void onPageSelected(int v) {
            if(v != VerticalTabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cip)) {
                this.cip.setTabSelected(v);
            }
        }
    }

    public interface OnTabSelectedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView arg1, int arg2);
    }

    class PagerAdapterObserver extends DataSetObserver {
        final VerticalTabLayout cip;

        private PagerAdapterObserver(VerticalTabLayout verticalTabLayout0) {
        }

        PagerAdapterObserver(VerticalTabLayout verticalTabLayout0, com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.1 verticalTabLayout$10) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    class TabStrip extends LinearLayout {
        private int aUU;
        final VerticalTabLayout cip;
        private float cir;
        private int cis;
        private int cit;
        private Paint ciu;

        public TabStrip(VerticalTabLayout verticalTabLayout0, Context context0) {
        }

        public void QQOOOOOO(float f) {
        }

        private float QQOOOOOOO(float f) {
        }

        public void RH() {
            this.cir = this.QQOOOOOOO(((float)VerticalTabLayout.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cip)));
            this.invalidate();
        }

        public void RI() {

            class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.1 implements Runnable {
                final TabStrip civ;

                com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.1(TabStrip verticalTabLayout$TabStrip0) {
                }

                @Override
                public void run() {
                }
            }

        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabStrip verticalTabLayout$TabStrip0, int v) {
            verticalTabLayout$TabStrip0.cit = v;
            return v;
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabStrip verticalTabLayout$TabStrip0) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabStrip verticalTabLayout$TabStrip0, float f) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabStrip verticalTabLayout$TabStrip0, int v) {
            verticalTabLayout$TabStrip0.cis = v;
            return v;
        }

        public void ij(int v) {

            class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2 implements Runnable {
                final TabStrip civ;
                final float ciw;

                com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2(TabStrip verticalTabLayout$TabStrip0, float f) {
                }

                @Override
                public void run() {

                    class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2.1 implements ValueAnimator.AnimatorUpdateListener {
                        final com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2 cix;

                        com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2.1(com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.TabStrip.2 verticalTabLayout$TabStrip$20) {
                        }

                        @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                        }
                    }

                }
            }

        }

        @Override  // android.widget.LinearLayout
        protected void onDraw(Canvas canvas0) {
        }

        @Override  // android.widget.LinearLayout
        protected void onMeasure(int v, int v1) {
        }
    }

    private TabStrip chW;
    private int chX;
    private TabView chY;
    private int chZ;
    private int cia;
    private int cic;
    private float cid;
    private int cie;
    private int cif;
    public static int cig;
    public static int cih;
    private ViewPager cii;
    private PagerAdapter cij;
    private TabAdapter cik;
    private OnTabSelectedListener cil;
    private OnTabPageChangeListener cim;
    private DataSetObserver cin;
    private Context mContext;

    static {
    }

    public VerticalTabLayout(Context context0) {
    }

    public VerticalTabLayout(Context context0, AttributeSet attributeSet0) {
    }

    public VerticalTabLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected int QQOOOOOOOO(float f) {
    }

    private void RG() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView tabView0) {

        class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.2 implements View.OnClickListener {
            final VerticalTabLayout cip;

            com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.2(VerticalTabLayout verticalTabLayout0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
        return verticalTabLayout0.cic;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView tabView0) {

        class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.1 implements Runnable {
            final TabView cio;
            final VerticalTabLayout cip;

            com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.1(VerticalTabLayout verticalTabLayout0, TabView tabView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0, int v) {
    }

    static TabStrip Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VerticalTabLayout verticalTabLayout0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLayout.LayoutParams linearLayout$LayoutParams0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView tabView0) {
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-1, -2);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearLayout$LayoutParams0);
        this.chW.addView(tabView0, linearLayout$LayoutParams0);
        if(this.chW.indexOfChild(tabView0) == 0) {
            tabView0.setChecked(true);
            LinearLayout.LayoutParams linearLayout$LayoutParams1 = (LinearLayout.LayoutParams)tabView0.getLayoutParams();
            linearLayout$LayoutParams1.setMargins(0, 0, 0, 0);
            tabView0.setLayoutParams(linearLayout$LayoutParams1);
            this.chY = tabView0;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView tabView0, int v) {
    }

    public void Xxxxxxxxxx(int v, int v1) {
    }

    private int getSelectedTabPosition() {
    }

    private int getTabCount() {
        return this.chW.getChildCount();
    }

    public TabView ii(int v) {
        return (TabView)this.chW.getChildAt(v);
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private void populateFromPagerAdapter() {
    }

    public void removeAllTabs() {
    }

    public void setIndicatorColor(int v) {
    }

    public void setIndicatorCorners(int v) {
    }

    public void setIndicatorGravity(int v) {
    }

    public void setIndicatorWidth(int v) {
    }

    public void setOnTabSelectedListener(OnTabSelectedListener verticalTabLayout$OnTabSelectedListener0) {
    }

    private void setPagerAdapter(PagerAdapter pagerAdapter0, boolean z) {
    }

    public void setTabAdapter(TabAdapter tabAdapter0) {
    }

    public void setTabHeight(int v) {

        class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.5 implements Runnable {
            final VerticalTabLayout cip;

            com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.5(VerticalTabLayout verticalTabLayout0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void setTabMargin(int v) {
        if(v == this.chZ) {
            return;
        }
        this.chZ = v;
        if(this.cie == VerticalTabLayout.cig) {
            return;
        }
        for(int v1 = 0; v1 < this.chW.getChildCount(); ++v1) {
            View view0 = this.chW.getChildAt(v1);
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)view0.getLayoutParams();
            linearLayout$LayoutParams0.setMargins(0, (v1 == 0 ? 0 : this.chZ), 0, 0);
            view0.setLayoutParams(linearLayout$LayoutParams0);
        }
        this.chW.invalidate();
        this.chW.post(new Runnable() {
            final VerticalTabLayout cip;

            @Override
            public void run() {
            }
        });
    }

    public void setTabMode(int v) {

        class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.3 implements Runnable {
            final VerticalTabLayout cip;

            com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.3(VerticalTabLayout verticalTabLayout0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void setTabSelected(int v) {
    }

    public void setupWithViewPager(ViewPager viewPager0) {

        class com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.6 implements OnTabSelectedListener {
            final VerticalTabLayout cip;
            final ViewPager ciq;

            com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout.6(VerticalTabLayout verticalTabLayout0, ViewPager viewPager0) {
            }

            @Override  // com.dji.industry.pandora.uikit.layout.taplayout.VerticalTabLayout$OnTabSelectedListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabView tabView0, int v) {
                this.ciq.setCurrentItem(v, false);
            }
        }

    }
}

