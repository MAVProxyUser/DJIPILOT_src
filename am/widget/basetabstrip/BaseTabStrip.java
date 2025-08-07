package am.widget.basetabstrip;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.BaseSavedState;
import android.view.View;
import android.view.ViewParent;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public abstract class BaseTabStrip extends View {
    static class BaseTabStripSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        int Wwwwwwwww;

        static {
        }

        private BaseTabStripSavedState(Parcel parcel0) {
        }

        BaseTabStripSavedState(Parcel parcel0, am.widget.basetabstrip.BaseTabStrip.1 baseTabStrip$10) {
        }

        BaseTabStripSavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.Wwwwwwwww);
        }

        final class am.widget.basetabstrip.BaseTabStrip.BaseTabStripSavedState.1 implements Parcelable.Creator {
            public BaseTabStripSavedState[] Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
            }

            public BaseTabStripSavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public interface ItemTabAdapter {
        String Wwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);
    }

    public interface OnChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, float arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, float arg3);
    }

    public interface OnItemClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwww(int arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

        void onItemClick(int arg1);
    }

    class PageListener extends DataSetObserver implements OnAdapterChangeListener, OnPageChangeListener {
        final BaseTabStrip Wwwwwwww;
        private int mScrollState;

        private PageListener(BaseTabStrip baseTabStrip0) {
        }

        PageListener(BaseTabStrip baseTabStrip0, am.widget.basetabstrip.BaseTabStrip.1 baseTabStrip$10) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager0, PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
            this.Wwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pagerAdapter0, pagerAdapter1);
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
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

    class TabStripGestureDetector {
        private long Www;
        private int Wwww;
        private float Wwwww;
        private float Wwwwww;
        private final int Wwwwwww;
        final BaseTabStrip Wwwwwwww;
        private int mLastPosition;

        private TabStripGestureDetector(BaseTabStrip baseTabStrip0) {
        }

        TabStripGestureDetector(BaseTabStrip baseTabStrip0, am.widget.basetabstrip.BaseTabStrip.1 baseTabStrip$10) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        float Wwwwwwwwwwwwwwwwwwwwwwww() {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v) {
            if((BaseTabStrip.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwww)) && BaseTabStrip.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwww) != null) {
                BaseTabStrip.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwww).Wwwwwwwwwwwwwwwwwwwwwwwww(v);
            }
        }

        float Wwwwwwwwwwwwwwwwwwwwwwwww() {
        }

        boolean onTouchEvent(MotionEvent motionEvent0) {
        }
    }

    public static class TagLocation {
        public static final int Kkkkkkkkkkkkkkkkkkkkkkkkk;
        public static final int Kkkkkkkkkkkkkkkkkkkkkkkkkk;
        private int location;
        private int marginBottom;
        private int marginLeft;
        private int marginRight;
        private int marginTop;
        private int paddingBottom;
        private int paddingLeft;
        private int paddingRight;
        private int paddingTop;

        public TagLocation() {
        }

        public TagLocation(int v) {
        }

        public int Wwwwwwwwwwwwwwwwwwww() {
        }

        public int Wwwwwwwwwwwwwwwwwwwww() {
        }

        public int Wwwwwwwwwwwwwwwwwwwwww() {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwww() {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        public int getLocation() {
        }

        public int getPaddingBottom() {
        }

        public int getPaddingLeft() {
        }

        public int getPaddingRight() {
        }

        public int getPaddingTop() {
        }
    }

    private final Rect Wwwwwwwwww;
    private final Rect Wwwwwwwwwww;
    private ArrayList Wwwwwwwwwwww;
    private OnItemClickListener Wwwwwwwwwwwww;
    private TabStripGestureDetector Wwwwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwwww;
    private ArrayList Wwwwwwwwwwwwwwwww;
    private Drawable Wwwwwwwwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwwwwwww;
    private int Wwwwwwwwwwwwwwwwwwww;
    private float Wwwwwwwwwwwwwwwwwwwww;
    private int Wwwwwwwwwwwwwwwwwwwwww;
    private WeakReference Wwwwwwwwwwwwwwwwwwwwwww;
    private final PageListener Wwwwwwwwwwwwwwwwwwwwwwww;
    private ViewPager Wwwwwwwwwwwwwwwwwwwwwwwww;
    private int mPosition;

    public BaseTabStrip(Context context0) {
    }

    public BaseTabStrip(Context context0, AttributeSet attributeSet0) {
    }

    public BaseTabStrip(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BaseTabStrip(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.Wwwwwwwwwwwwwwwwwwwwwwww = new PageListener(this, null);
        this.Wwwwwwwwwwwwwwwwwwwwww = 0;
        this.Wwwwwwwwwwwwwwwwwwwww = -1.0f;
        this.Wwwwwwwwwwwwwwwwwwww = 0;
        this.mPosition = 0;
        this.Wwwwwwwwwwwwwwwwwww = false;
        this.Wwwwwwwwwwwwwwwww = new ArrayList();
        this.Wwwwwwwwwww = new Rect();
        this.Wwwwwwwwww = new Rect();
        this.initView();
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww() {
        return this.Wwwwwwwwwwwwwwww;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1);

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    static OnItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0) {
        return baseTabStrip0.Wwwwwwwwwwwww;
    }

    protected Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww()) {
            return;
        }
        int v = this.getItemCount();
        if(v > 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                if(v1 < this.Wwwwwwwwwwwwwwwww.size()) {
                    ((Drawable)this.Wwwwwwwwwwwwwwwww.get(v1)).setState(this.onCreateDrawableState(0));
                }
                else {
                    Drawable drawable0 = this.Wwwwwwwwwwwwwwwwww.getConstantState() == null ? this.Wwwwwwwwwwwwwwwwww.mutate() : this.Wwwwwwwwwwwwwwwwww.getConstantState().newDrawable().mutate();
                    drawable0.setCallback(this);
                    this.Wwwwwwwwwwwwwwwww.add(drawable0);
                }
            }
        }
        else {
            for(Object object0: this.Wwwwwwwwwwwwwwwww) {
                ((Drawable)object0).setState(this.onCreateDrawableState(0));
            }
        }
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, float arg3);

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, float arg3);

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, false, true);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        for(Object object0: this.Wwwwwwwwwwwwwwwww) {
            ((Drawable)object0).setCallback(null);
        }
        this.Wwwwwwwwwwwwwwwww.clear();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener baseTabStrip$OnChangeListener0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0) {
        return baseTabStrip0.Wwwwwwwwwwwwwwwwwwwww;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStrip baseTabStrip0, int v, float f, boolean z) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, float f, float f1) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener baseTabStrip$OnChangeListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
        if(pagerAdapter0 != null) {
            pagerAdapter0.unregisterDataSetObserver(this.Wwwwwwwwwwwwwwwwwwwwwwww);
            this.Wwwwwwwwwwwwwwwwwwwwwww = null;
        }
        if(pagerAdapter1 != null) {
            pagerAdapter1.registerDataSetObserver(this.Wwwwwwwwwwwwwwwwwwwwwwww);
            this.Wwwwwwwwwwwwwwwwwwwwwww = new WeakReference(pagerAdapter1);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww();
        this.requestLayout();
        this.invalidate();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPager viewPager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
    }

    @Override  // android.view.View
    protected void drawableStateChanged() {
    }

    public int getCurrentItem() {
    }

    protected Drawable getDefaultTagBackground() {
    }

    protected int getItemCount() {
    }

    protected CharSequence getItemText(int v) {
    }

    protected int getMinItemBackgroundHeight() {
    }

    protected int getMinItemBackgroundWidth() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() ? this.Wwwwwwwwwwwwwwwwww.getMinimumWidth() : 0;
    }

    protected ViewPager getViewPager() {
    }

    private void initView() {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent viewParent0 = this.getParent();
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwww == null && viewParent0 != null && ((viewParent0 instanceof ViewPager))) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewPager)viewParent0));
        }
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseTabStripSavedState)parcelable0).Wwwwwwwww, false, false);
        super.onRestoreInstanceState(((BaseTabStripSavedState)parcelable0).getSuperState());
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean performClick() {
    }

    public void setClickSmoothScroll(boolean z) {
    }

    public void setItemBackground(int v) {
        this.setItemBackground(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    public void setItemBackground(Drawable drawable0) {
    }

    public void setItemClickable(boolean z) {
    }

    public void setOnItemClickListener(OnItemClickListener baseTabStrip$OnItemClickListener0) {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }

    class am.widget.basetabstrip.BaseTabStrip.1 {
    }

}

