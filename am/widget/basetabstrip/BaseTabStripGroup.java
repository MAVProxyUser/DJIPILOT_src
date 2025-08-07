package am.widget.basetabstrip;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.BaseSavedState;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnAdapterChangeListener;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public abstract class BaseTabStripGroup extends ViewGroup {
    static class BaseTabStripSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR;
        int Wwwwwwwww;

        static {
            BaseTabStripSavedState.CREATOR = new Parcelable.Creator() {
                public BaseTabStripSavedState[] Wwwwwwwwwwwwwwwwwwwww(int v) {
                }

                public BaseTabStripSavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                    return new BaseTabStripSavedState(parcel0, null);
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        private BaseTabStripSavedState(Parcel parcel0) {
            super(parcel0);
            this.Wwwwwwwww = parcel0.readInt();
        }

        BaseTabStripSavedState(Parcel parcel0, am.widget.basetabstrip.BaseTabStripGroup.1 baseTabStripGroup$10) {
        }

        BaseTabStripSavedState(Parcelable parcelable0) {
        }

        @Override  // android.view.View$BaseSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeInt(this.Wwwwwwwww);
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
        final BaseTabStripGroup Kkkkkkkkkkkkkkkkkkkkk;
        private int mScrollState;

        private PageListener(BaseTabStripGroup baseTabStripGroup0) {
        }

        PageListener(BaseTabStripGroup baseTabStripGroup0, am.widget.basetabstrip.BaseTabStripGroup.1 baseTabStripGroup$10) {
        }

        @Override  // androidx.viewpager.widget.ViewPager$OnAdapterChangeListener
        public void onAdapterChanged(ViewPager viewPager0, PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
            this.Kkkkkkkkkkkkkkkkkkkkk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pagerAdapter0, pagerAdapter1);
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
        final BaseTabStripGroup Kkkkkkkkkkkkkkkkkkkkk;
        private long Www;
        private int Wwww;
        private float Wwwww;
        private float Wwwwww;
        private final int Wwwwwww;
        private int mLastPosition;

        private TabStripGestureDetector() {
            this.Wwwwwww = 300;
        }

        TabStripGestureDetector(BaseTabStripGroup baseTabStripGroup0, am.widget.basetabstrip.BaseTabStripGroup.1 baseTabStripGroup$10) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        float Wwwwwwwwwwwwwwwwwwwwwwww() {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v) {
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
            return this.marginTop;
        }

        public int Wwwwwwwwwwwwwwwwwwwwww() {
            return this.marginRight;
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwww(int v) {
        }

        public int Wwwwwwwwwwwwwwwwwwwwwww() {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
            if(v >= 0 && v1 >= 0 && v2 >= 0 && v3 >= 0 && (this.marginLeft != v || this.marginTop != v1 || this.marginRight != v2 || this.marginBottom != v3)) {
                this.marginLeft = v;
                this.marginTop = v1;
                this.marginRight = v2;
                this.marginBottom = v3;
                return true;
            }
            return false;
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

    private OnItemClickListener Kkkkkkkkkkkkkkkkkkkkkk;
    private TabStripGestureDetector Kkkkkkkkkkkkkkkkkkkkkkk;
    private final PageListener Kkkkkkkkkkkkkkkkkkkkkkkk;
    private final Rect Wwwwwwwwww;
    private final Rect Wwwwwwwwwww;
    private ArrayList Wwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwwww;
    private ArrayList Wwwwwwwwwwwwwwwww;
    private Drawable Wwwwwwwwwwwwwwwwww;
    private boolean Wwwwwwwwwwwwwwwwwww;
    private int Wwwwwwwwwwwwwwwwwwww;
    private float Wwwwwwwwwwwwwwwwwwwww;
    private int Wwwwwwwwwwwwwwwwwwwwww;
    private WeakReference Wwwwwwwwwwwwwwwwwwwwwww;
    private ViewPager Wwwwwwwwwwwwwwwwwwwwwwwww;
    private int mPosition;

    public BaseTabStripGroup(Context context0) {
    }

    public BaseTabStripGroup(Context context0, AttributeSet attributeSet0) {
    }

    public BaseTabStripGroup(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BaseTabStripGroup(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww() {
        return this.Wwwwwwwwwwwwwww;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww() {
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

    static OnItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0) {
        return baseTabStripGroup0.Kkkkkkkkkkkkkkkkkkkkkk;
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

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0) {
        return baseTabStripGroup0.Wwwwwwwwwwwwwwwwwww;
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, float arg3);

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        for(Object object0: this.Wwwwwwwwwwwwwwwww) {
            ((Drawable)object0).setCallback(null);
        }
        this.Wwwwwwwwwwwwwwwww.clear();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, float f, float f1) {
        return ((float)drawable0.getIntrinsicHeight()) * 0.5f;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener baseTabStripGroup$OnChangeListener0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0, int v) {
        baseTabStripGroup0.mPosition = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseTabStripGroup baseTabStripGroup0, int v, float f, boolean z) {
    }

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v, float f, float f1) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rect rect0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener baseTabStripGroup$OnChangeListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagerAdapter pagerAdapter0, PagerAdapter pagerAdapter1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewPager viewPager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    public int getCurrentItem() {
    }

    protected Drawable getDefaultTagBackground() {
        float f = this.getResources().getDisplayMetrics().density;
        Drawable drawable0 = new GradientDrawable();
        ((GradientDrawable)drawable0).setShape(0);
        ((GradientDrawable)drawable0).setColor(-48060);
        ((GradientDrawable)drawable0).setCornerRadius(100000.0f * f);
        int v = (int)(f * 10.0f);
        ((GradientDrawable)drawable0).setSize(v, v);
        return drawable0;
    }

    protected int getItemCount() {
    }

    protected CharSequence getItemText(int v) {
        try {
            return ((PagerAdapter)this.Wwwwwwwwwwwwwwwwwwwwwww.get()).cv(v);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    protected int getMinItemBackgroundHeight() {
    }

    protected int getMinItemBackgroundWidth() {
    }

    protected ViewPager getViewPager() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwww;
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    @Deprecated
    public boolean performClick() {
        return super.performClick();
    }

    public void setClickSmoothScroll(boolean z) {
    }

    public void setItemBackground(int v) {
        this.setItemBackground(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    public void setItemBackground(Drawable drawable0) {
        if(this.Wwwwwwwwwwwwwwwwww != drawable0) {
            this.Wwwwwwwwwwwwwwwwww = drawable0;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww();
            this.requestLayout();
            this.invalidate();
        }
    }

    public void setItemClickable(boolean z) {
        this.Wwwwwwwwwwwwwwww = z;
        if(this.Wwwwwwwwwwwwwwww) {
            this.setClickable(true);
        }
    }

    public void setOnItemClickListener(OnItemClickListener baseTabStripGroup$OnItemClickListener0) {
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }

    class am.widget.basetabstrip.BaseTabStripGroup.1 {
    }

}

