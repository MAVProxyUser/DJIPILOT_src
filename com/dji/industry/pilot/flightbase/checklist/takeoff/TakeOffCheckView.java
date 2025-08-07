package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pandora.utils.AndUtil;
import java.util.List;

public class TakeOffCheckView extends DividerRelativeLayout implements View.OnClickListener, OnPageChangeListener {
    public interface ISkipClickListener {
        void atg();

        void ath();
    }

    class TakeOffViewPagerAdapter extends PagerAdapter {
        private List dxs;
        final TakeOffCheckView dxv;

        public TakeOffViewPagerAdapter(TakeOffCheckView takeOffCheckView0, List list0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
            Object object0 = (View)this.dxs.get(v);
            viewGroup0.addView(((View)object0));
            return object0;
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }
    }

    private static final String TAG;
    private Unbinder dxm;
    private List dxs;
    private TakeOffViewPagerAdapter dxt;
    private ISkipClickListener dxu;
    private int mCurrentIndex;
    TextView mFinishTv;
    private List mPointsList;
    TextView mSkipTv;
    LinearLayout mTakeOffBottomLayout;
    ViewPager mTakeOffCheckViewPager;
    private View mView;

    public TakeOffCheckView(Context context0) {
        this(context0, null);
    }

    public TakeOffCheckView(Context context0, AttributeSet attributeSet0) {
    }

    public TakeOffCheckView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ISkipClickListener ati() {
    }

    private void atj() {
        for(int v = 0; v < this.dxs.size(); ++v) {
            View view0 = new View(this.getContext());
            view0.setBackgroundResource(0x7F08084F);  // drawable:selector_view_pager_bottom_dots
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 8.0f), AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 8.0f));
            linearLayout$LayoutParams0.setMargins(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 12.0f), 0, 0, 0);
            view0.setLayoutParams(linearLayout$LayoutParams0);
            if(v == 0) {
                view0.setSelected(true);
            }
            else {
                view0.setSelected(false);
            }
            view0.setTag(Integer.valueOf(v));
            view0.setOnClickListener(this);
            this.mPointsList.add(view0);
            this.mTakeOffBottomLayout.addView(view0);
        }
    }

    private void initView() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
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

    private void setCurrentDots(int v) {
    }

    public void setSkipListener(ISkipClickListener takeOffCheckView$ISkipClickListener0) {
    }
}

