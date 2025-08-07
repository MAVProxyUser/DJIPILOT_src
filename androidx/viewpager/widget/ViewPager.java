package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ViewPager extends ViewGroup {
    public @interface DecorView {
    }

    static class ItemInfo {
        float CF;
        boolean aWv;
        float aWw;
        Object object;
        int position;

    }

    public static class LayoutParams extends ViewGroup.LayoutParams {
        float aWw;
        public boolean aWx;
        boolean aWy;
        int aWz;
        public int gravity;
        int position;

        public LayoutParams() {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            this.aWw = 0.0f;
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, ViewPager.ael);
            this.gravity = typedArray0.getInteger(0, 0x30);
            typedArray0.recycle();
        }
    }

    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        final ViewPager aWu;

        MyAccessibilityDelegate(ViewPager viewPager0) {
        }

        private boolean iB() {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        }
    }

    public interface OnAdapterChangeListener {
        void onAdapterChanged(ViewPager arg1, PagerAdapter arg2, PagerAdapter arg3);
    }

    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int arg1);

        void onPageScrolled(int arg1, float arg2, int arg3);

        void onPageSelected(int arg1);
    }

    public interface PageTransformer {
        void Wwwwwwwwwwww(View arg1, float arg2);
    }

    class PagerObserver extends DataSetObserver {
        final ViewPager aWu;

        PagerObserver(ViewPager viewPager0) {
        }

        @Override  // android.database.DataSetObserver
        public void onChanged() {
        }

        @Override  // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        Parcelable aWA;
        ClassLoader loader;
        int position;

        static {
            SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                public SavedState Wwwwwwwwwww(Parcel parcel0) {
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                }

                public SavedState[] cB(int v) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$ClassLoaderCreator
                public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                    return this.Wwwwwwwwwwwwwwwwwwwwwwww(parcel0, classLoader0);
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                    return this.cB(v);
                }
            };
        }

        SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override
        public String toString() {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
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

    static class ViewPositionComparator implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final Comparator COMPARATOR;
    private static final boolean DEBUG;
    private static final int INVALID_POINTER;
    public static final int SCROLL_STATE_DRAGGING;
    public static final int SCROLL_STATE_IDLE;
    public static final int SCROLL_STATE_SETTLING;
    private static final String TAG;
    private boolean aJO;
    PagerAdapter aVA;
    int aVB;
    private int aVC;
    private Parcelable aVD;
    private ClassLoader aVE;
    private Scroller aVF;
    private boolean aVG;
    private PagerObserver aVH;
    private int aVI;
    private Drawable aVJ;
    private int aVK;
    private int aVL;
    private float aVM;
    private float aVN;
    private int aVO;
    private int aVP;
    private boolean aVQ;
    private boolean aVR;
    private int aVS;
    private int aVT;
    private int aVU;
    private float aVV;
    private float aVW;
    private int aVX;
    private int aVY;
    private static final int aVZ;
    private static final boolean aVu;
    private static final int aVv;
    private static final int aVw;
    private static final int aVx;
    private int aVy;
    private final ItemInfo aVz;
    private boolean aWa;
    private long aWb;
    private EdgeEffect aWc;
    private EdgeEffect aWd;
    private boolean aWe;
    private boolean aWf;
    private int aWg;
    private List aWh;
    private OnPageChangeListener aWi;
    private OnPageChangeListener aWj;
    private List aWk;
    private PageTransformer aWl;
    private int aWm;
    private static final int aWn;
    private static final int aWo;
    private static final int aWp;
    private int aWq;
    private ArrayList aWr;
    private static final ViewPositionComparator aWs;
    private final Runnable aWt;
    private boolean aco;
    private int acr;
    private int acs;
    private static final int adD;
    private static final Interpolator adV;
    private float aeH;
    private float aeI;
    private static final int aeh;
    static final int[] ael;
    private boolean aez;
    private boolean mInLayout;
    private final ArrayList mItems;
    private int mScrollState;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private int pb;

    static {
    }

    public ViewPager(Context context0) {
    }

    public ViewPager(Context context0, AttributeSet attributeSet0) {
    }

    public void Illlllllllll(float f) {
    }

    private boolean Illllllllllll(float f) {
    }

    float Kkkkkkkkkkkkkkkk(float f) {
        return (float)Math.sin((f - 0.5f) * 0.471239f);
    }

    private void QQOOOOOO(boolean z) {
    }

    private void QQOOOOOOO(boolean z) {
    }

    private void QQOOOOOOOO(boolean z) {
    }

    ItemInfo Ss(int v, int v1) {
        ItemInfo viewPager$ItemInfo0 = new ItemInfo();
        viewPager$ItemInfo0.position = v;
        viewPager$ItemInfo0.object = this.aVA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v);
        viewPager$ItemInfo0.aWw = 1.0f;
        if(v1 >= 0 && v1 < this.mItems.size()) {
            this.mItems.add(v1, viewPager$ItemInfo0);
            return viewPager$ItemInfo0;
        }
        this.mItems.add(viewPager$ItemInfo0);
        return viewPager$ItemInfo0;
    }

    private boolean Wwwwwwww(float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
        int v3;
        if(this.getChildCount() == 0) {
            this.setScrollingCacheEnabled(false);
            return;
        }
        if(this.aVF != null && !this.aVF.isFinished()) {
            v3 = this.aVG ? this.aVF.getCurrX() : this.aVF.getStartX();
            this.aVF.abortAnimation();
            this.setScrollingCacheEnabled(false);
        }
        else {
            v3 = this.getScrollX();
        }
        int v4 = this.getScrollY();
        int v5 = v - v3;
        int v6 = v1 - v4;
        if(v5 == 0 && v6 == 0) {
            this.QQOOOOOOOO(false);
            this.rs();
            this.setScrollState(0);
            return;
        }
        this.setScrollingCacheEnabled(true);
        this.setScrollState(2);
        int v7 = this.getClientWidth();
        int v8 = Math.abs(v2);
        this.aVG = false;
        this.aVF.startScroll(v3, v4, v5, v6, Math.min((v8 <= 0 ? ((int)((((float)Math.abs(v5)) / (((float)v7) * 1.0f + ((float)this.aVI)) + 1.0f) * 100.0f)) : Math.round(Math.abs((((float)(v7 / 2)) + this.Kkkkkkkkkkkkkkkk(Math.min(1.0f, ((float)Math.abs(v5)) * 1.0f / ((float)v7))) * ((float)(v7 / 2))) / ((float)v8)) * 1000.0f) * 4), 600));
        ViewCompat.Wwww(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.pb) {
            int v1 = v == 0 ? 1 : 0;
            this.aVV = motionEvent0.getX(v1);
            this.pb = motionEvent0.getPointerId(v1);
            VelocityTracker velocityTracker0 = this.mVelocityTracker;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
    }

    OnPageChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPageChangeListener viewPager$OnPageChangeListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAdapterChangeListener viewPager$OnAdapterChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPageChangeListener viewPager$OnPageChangeListener0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, int v1, int v2) {
    }

    private Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f, int v1) {
        OnPageChangeListener viewPager$OnPageChangeListener0 = this.aWi;
        if(viewPager$OnPageChangeListener0 != null) {
            viewPager$OnPageChangeListener0.onPageScrolled(v, f, v1);
        }
        List list0 = this.aWh;
        if(list0 != null) {
            int v3 = list0.size();
            for(int v2 = 0; v2 < v3; ++v2) {
                OnPageChangeListener viewPager$OnPageChangeListener1 = (OnPageChangeListener)this.aWh.get(v2);
                if(viewPager$OnPageChangeListener1 != null) {
                    viewPager$OnPageChangeListener1.onPageScrolled(v, f, v1);
                }
            }
        }
        OnPageChangeListener viewPager$OnPageChangeListener2 = this.aWj;
        if(viewPager$OnPageChangeListener2 != null) {
            viewPager$OnPageChangeListener2.onPageScrolled(v, f, v1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, int v1, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemInfo viewPager$ItemInfo0, int v, ItemInfo viewPager$ItemInfo1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnAdapterChangeListener viewPager$OnAdapterChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPageChangeListener viewPager$OnPageChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, PageTransformer viewPager$PageTransformer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, PageTransformer viewPager$PageTransformer0, int v) {
        int v1 = 1;
        boolean z1 = viewPager$PageTransformer0 != null;
        int v2 = z1 == (this.aWl != null) ? 0 : 1;
        this.aWl = viewPager$PageTransformer0;
        this.setChildrenDrawingOrderEnabled(z1);
        if(z1) {
            if(z) {
                v1 = 2;
            }
            this.aWq = v1;
            this.aWm = v;
        }
        else {
            this.aWq = 0;
        }
        if(v2 != 0) {
            this.rs();
        }
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, int v, int v1, int v2) {
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    public void addTouchables(ArrayList arrayList0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(!this.checkLayoutParams(viewGroup$LayoutParams0)) {
            viewGroup$LayoutParams0 = this.generateLayoutParams(viewGroup$LayoutParams0);
        }
        ((LayoutParams)viewGroup$LayoutParams0).aWx |= ViewPager.q(view0);
        if(this.mInLayout) {
            if(((LayoutParams)viewGroup$LayoutParams0) != null && (((LayoutParams)viewGroup$LayoutParams0).aWx)) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            ((LayoutParams)viewGroup$LayoutParams0).aWy = true;
            this.addViewInLayout(view0, v, viewGroup$LayoutParams0);
            return;
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    public boolean arrowScroll(int v) {
        int v1;
        View view0 = this.findFocus();
        boolean z = false;
        View view1 = null;
        if(view0 != this && view0 != null) {
            ViewParent viewParent0 = view0.getParent();
            while((viewParent0 instanceof ViewGroup)) {
                if(viewParent0 == this) {
                    v1 = 1;
                    goto label_13;
                }
                viewParent0 = viewParent0.getParent();
            }
            v1 = 0;
        label_13:
            if(v1 == 0) {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append(view0.getClass().getSimpleName());
                for(ViewParent viewParent1 = view0.getParent(); (viewParent1 instanceof ViewGroup); viewParent1 = viewParent1.getParent()) {
                    stringBuilder0.append(" => ");
                    stringBuilder0.append(viewParent1.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + stringBuilder0.toString());
            }
            else {
                view1 = view0;
            }
        }
        View view2 = FocusFinder.getInstance().findNextFocus(this, view1, v);
        if(view2 == null || view2 == view1) {
            switch(v) {
                case 1: 
                case 17: {
                    z = this.rA();
                    break;
                }
                case 2: 
                case 66: {
                    z = this.rB();
                }
            }
        }
        else if(v == 17) {
            z = view1 == null || this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTempRect, view2).left < this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTempRect, view1).left ? view2.requestFocus() : this.rA();
        }
        else if(v == 66) {
            z = view1 != null && this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTempRect, view2).left <= this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTempRect, view1).left ? this.rB() : view2.requestFocus();
        }
        if(z) {
            this.playSoundEffect(SoundEffectConstants.getContantForFocusDirection(v));
        }
        return z;
    }

    private void cA(int v) {
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return ((viewGroup$LayoutParams0 instanceof LayoutParams)) && (super.checkLayoutParams(viewGroup$LayoutParams0));
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    void cx(int v) {
    }

    ItemInfo cy(int v) {
    }

    private boolean cz(int v) {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    private void dispatchOnScrollStateChanged(int v) {
    }

    @Override  // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    public boolean executeKeyEvent(KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return this.generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.aVA;
    }

    @Override  // android.view.ViewGroup
    protected int getChildDrawingOrder(int v, int v1) {
    }

    private int getClientWidth() {
        return this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight();
    }

    public int getCurrentItem() {
    }

    public int getOffscreenPageLimit() {
    }

    public int getPageMargin() {
    }

    private void iG() {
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

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v19;
        int v18;
        int v4 = this.getChildCount();
        int v5 = v2 - v;
        int v6 = v3 - v1;
        int v7 = this.getPaddingLeft();
        int v8 = this.getPaddingTop();
        int v9 = this.getPaddingRight();
        int v10 = this.getPaddingBottom();
        int v11 = this.getScrollX();
        int v12 = v10;
        int v13 = 0;
        int v14 = v8;
        int v15 = v7;
        for(int v16 = 0; v16 < v4; ++v16) {
            View view0 = this.getChildAt(v16);
            if(view0.getVisibility() != 8) {
                LayoutParams viewPager$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(viewPager$LayoutParams0.aWx) {
                    int v17 = viewPager$LayoutParams0.gravity & 0x70;
                    switch(viewPager$LayoutParams0.gravity & 7) {
                        case 1: {
                            v18 = Math.max((v5 - view0.getMeasuredWidth()) / 2, v15);
                            break;
                        }
                        case 3: {
                            v18 = v15;
                            v15 = view0.getMeasuredWidth() + v15;
                            break;
                        }
                        case 5: {
                            v18 = v5 - v9 - view0.getMeasuredWidth();
                            v9 += view0.getMeasuredWidth();
                            break;
                        }
                        default: {
                            v18 = v15;
                        }
                    }
                    switch(v17) {
                        case 16: {
                            v19 = Math.max((v6 - view0.getMeasuredHeight()) / 2, v14);
                            break;
                        }
                        case 0x30: {
                            v19 = v14;
                            v14 = view0.getMeasuredHeight() + v14;
                            break;
                        }
                        case 80: {
                            v19 = v6 - v12 - view0.getMeasuredHeight();
                            v12 += view0.getMeasuredHeight();
                            break;
                        }
                        default: {
                            v19 = v14;
                        }
                    }
                    int v20 = v18 + v11;
                    view0.layout(v20, v19, view0.getMeasuredWidth() + v20, v19 + view0.getMeasuredHeight());
                    ++v13;
                }
            }
        }
        for(int v21 = 0; v21 < v4; ++v21) {
            View view1 = this.getChildAt(v21);
            if(view1.getVisibility() != 8) {
                LayoutParams viewPager$LayoutParams1 = (LayoutParams)view1.getLayoutParams();
                if(!viewPager$LayoutParams1.aWx) {
                    ItemInfo viewPager$ItemInfo0 = this.r(view1);
                    if(viewPager$ItemInfo0 != null) {
                        float f = (float)(v5 - v15 - v9);
                        int v22 = ((int)(viewPager$ItemInfo0.CF * f)) + v15;
                        if(viewPager$LayoutParams1.aWy) {
                            viewPager$LayoutParams1.aWy = false;
                            view1.measure(View.MeasureSpec.makeMeasureSpec(((int)(f * viewPager$LayoutParams1.aWw)), 0x40000000), View.MeasureSpec.makeMeasureSpec(v6 - v14 - v12, 0x40000000));
                        }
                        view1.layout(v22, v14, view1.getMeasuredWidth() + v22, view1.getMeasuredHeight() + v14);
                    }
                }
            }
        }
        this.aVK = v14;
        this.aVL = v6 - v12;
        this.aWg = v13;
        if(this.aez) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aVB, false, 0, false);
        }
        this.aez = false;
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    protected void onPageScrolled(int v, float f, int v1) {
        int v11;
        int v12;
        if(this.aWg > 0) {
            int v3 = this.getScrollX();
            int v4 = this.getPaddingLeft();
            int v5 = this.getPaddingRight();
            int v6 = this.getWidth();
            int v7 = this.getChildCount();
            int v8 = v5;
            int v9 = v4;
            for(int v10 = 0; v10 < v7; ++v10) {
                View view0 = this.getChildAt(v10);
                LayoutParams viewPager$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(viewPager$LayoutParams0.aWx) {
                    switch(viewPager$LayoutParams0.gravity & 7) {
                        case 1: {
                            v12 = Math.max((v6 - view0.getMeasuredWidth()) / 2, v9);
                            v11 = v9;
                            v9 = v12;
                            break;
                        }
                        case 3: {
                            v11 = view0.getWidth() + v9;
                            break;
                        }
                        case 5: {
                            v12 = v6 - v8 - view0.getMeasuredWidth();
                            v8 += view0.getMeasuredWidth();
                            v11 = v9;
                            v9 = v12;
                            break;
                        }
                        default: {
                            v11 = v9;
                        }
                    }
                    int v13 = v9 + v3 - view0.getLeft();
                    if(v13 != 0) {
                        view0.offsetLeftAndRight(v13);
                    }
                    v9 = v11;
                }
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, f, v1);
        if(this.aWl != null) {
            int v14 = this.getScrollX();
            int v15 = this.getChildCount();
            for(int v2 = 0; v2 < v15; ++v2) {
                View view1 = this.getChildAt(v2);
                if(!((LayoutParams)view1.getLayoutParams()).aWx) {
                    float f1 = ((float)(view1.getLeft() - v14)) / ((float)this.getClientWidth());
                    this.aWl.Wwwwwwwwwwww(view1, f1);
                }
            }
        }
        this.aWf = true;
    }

    @Override  // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int v, Rect rect0) {
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private static boolean q(View view0) {
        return view0.getClass().getAnnotation(DecorView.class) != null;
    }

    ItemInfo r(View view0) {
    }

    boolean rA() {
    }

    boolean rB() {
    }

    @Override  // android.view.ViewGroup
    public void removeView(View view0) {
    }

    void ro() {

        class androidx.viewpager.widget.ViewPager.4 implements OnApplyWindowInsetsListener {
            final ViewPager aWu;
            private final Rect mTempRect;

            androidx.viewpager.widget.ViewPager.4(ViewPager viewPager0) {
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
            }
        }

    }

    private void rp() {
    }

    public void rq() {
    }

    void rr() {
    }

    void rs() {
    }

    private void rt() {
    }

    private boolean ru() {
    }

    private ItemInfo rv() {
    }

    public boolean rw() {
        if(this.aco) {
            return false;
        }
        this.aWa = true;
        this.setScrollState(1);
        this.aVV = 0.0f;
        this.aeH = 0.0f;
        VelocityTracker velocityTracker0 = this.mVelocityTracker;
        if(velocityTracker0 == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        else {
            velocityTracker0.clear();
        }
        long v = SystemClock.uptimeMillis();
        MotionEvent motionEvent0 = MotionEvent.obtain(v, v, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEvent0);
        motionEvent0.recycle();
        this.aWb = v;
        return true;
    }

    public void ry() {
    }

    public boolean rz() {
    }

    ItemInfo s(View view0) {
        while(true) {
        label_0:
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 == this) {
                break;
            }
            if(viewParent0 != null && ((viewParent0 instanceof View))) {
                view0 = (View)viewParent0;
                goto label_0;
            }
            return null;
        }
        return this.r(view0);
    }

    public void setAdapter(PagerAdapter pagerAdapter0) {
    }

    public void setCurrentItem(int v) {
    }

    public void setCurrentItem(int v, boolean z) {
    }

    public void setOffscreenPageLimit(int v) {
        if(v < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + v + " too small; defaulting to " + 1);
            v = 1;
        }
        if(v != this.aVS) {
            this.aVS = v;
            this.rs();
        }
    }

    public void setOnPageChangeListener(OnPageChangeListener viewPager$OnPageChangeListener0) {
    }

    public void setPageMargin(int v) {
        int v1 = this.aVI;
        this.aVI = v;
        int v2 = this.getWidth();
        this.Wwwwwwwwwwwwwwww(v2, v2, v, v1);
        this.requestLayout();
    }

    public void setPageMarginDrawable(int v) {
        this.setPageMarginDrawable(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    public void setPageMarginDrawable(Drawable drawable0) {
        this.aVJ = drawable0;
        if(drawable0 != null) {
            this.refreshDrawableState();
        }
        this.setWillNotDraw(drawable0 == null);
        this.invalidate();
    }

    void setScrollState(int v) {
    }

    private void setScrollingCacheEnabled(boolean z) {
    }

    void smoothScrollTo(int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwww(v, v1, 0);
    }

    @Override  // android.view.View
    protected boolean verifyDrawable(Drawable drawable0) {
    }

    final class androidx.viewpager.widget.ViewPager.1 implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ItemInfo viewPager$ItemInfo0, ItemInfo viewPager$ItemInfo1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }


    final class androidx.viewpager.widget.ViewPager.2 implements Interpolator {
        androidx.viewpager.widget.ViewPager.2() {
            super();
        }

        @Override  // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
        }
    }


    class androidx.viewpager.widget.ViewPager.3 implements Runnable {
        final ViewPager aWu;

        androidx.viewpager.widget.ViewPager.3(ViewPager viewPager0) {
        }

        @Override
        public void run() {
        }
    }

}

