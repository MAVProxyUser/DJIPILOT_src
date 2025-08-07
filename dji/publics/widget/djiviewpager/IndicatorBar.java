package dji.publics.widget.djiviewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;

public class IndicatorBar extends LinearLayout {
    private ViewPager cii;
    private int cjJ;
    private Context context;
    private static final int lBG;
    private static final int lBH;
    private int lBI;
    private int lBJ;
    private int lBK;
    private int lBL;
    private boolean lBM;

    public IndicatorBar(Context context0) {
        super(context0);
        this.init(context0);
    }

    public IndicatorBar(Context context0, AttributeSet attributeSet0) {
    }

    public IndicatorBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void dMF() {
        for(int v = 0; v < this.getChildCount(); ++v) {
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)this.getChildAt(v).getLayoutParams();
            if(v == 0) {
                linearLayout$LayoutParams0.setMargins(0, 0, 0, 0);
            }
            else if(this.getOrientation() == 0) {
                linearLayout$LayoutParams0.setMargins(this.lBJ, 0, 0, 0);
            }
            else {
                linearLayout$LayoutParams0.setMargins(0, this.lBJ, 0, 0);
            }
            linearLayout$LayoutParams0.width = this.lBI;
            linearLayout$LayoutParams0.height = this.lBI;
            this.getChildAt(v).setLayoutParams(linearLayout$LayoutParams0);
        }
        this.dMG();
    }

    private void dMG() {
    }

    public void df(int v, int v1) {
    }

    public void dg(int v, int v1) {
    }

    private void init(Context context0) {
    }

    public void setCount(int v) {
    }

    public void setItemDisatance(int v) {
    }

    public void setItemSize(int v) {
    }

    public void setSelectedIndex(int v) {
    }

    public void setViewPager(ViewPager viewPager0) {

        class dji.publics.widget.djiviewpager.IndicatorBar.1 implements OnPageChangeListener {
            final IndicatorBar lBN;

            dji.publics.widget.djiviewpager.IndicatorBar.1(IndicatorBar indicatorBar0) {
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
        }

    }
}

