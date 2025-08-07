package androidx.slidingpanelayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.customview.widget.ViewDragHelper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

public class SlidingPaneLayout extends ViewGroup {
    class AccessibilityDelegate extends AccessibilityDelegateCompat {
        final SlidingPaneLayout aJX;
        private final Rect aeW;

        AccessibilityDelegate(SlidingPaneLayout slidingPaneLayout0) {
        }

        public boolean Mmmmmm(View view0) {
            return this.aJX.Mmmmmmm(view0);
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat1) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
            return this.Mmmmmm(view0) ? false : super.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0);
        }
    }

    class DisableLayerRunnable implements Runnable {
        final SlidingPaneLayout aJX;
        final View aJY;

        DisableLayerRunnable(View view0) {
            this.aJY = view0;
        }

        @Override
        public void run() {
        }
    }

    class DragHelperCallback extends Callback {
        final SlidingPaneLayout aJX;

        DragHelperCallback(SlidingPaneLayout slidingPaneLayout0) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionHorizontal(View view0, int v, int v1) {
            LayoutParams slidingPaneLayout$LayoutParams0 = (LayoutParams)this.aJX.aJK.getLayoutParams();
            if(this.aJX.pV()) {
                int v2 = this.aJX.getWidth() - (this.aJX.getPaddingRight() + slidingPaneLayout$LayoutParams0.rightMargin + this.aJX.aJK.getWidth());
                return Math.max(Math.min(v, v2), v2 - this.aJX.aJN);
            }
            int v3 = this.aJX.getPaddingLeft() + slidingPaneLayout$LayoutParams0.leftMargin;
            return Math.min(Math.max(v, v3), this.aJX.aJN + v3);
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionVertical(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int getViewHorizontalDragRange(View view0) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onEdgeDragStarted(int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewCaptured(View view0, int v) {
            this.aJX.pO();
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewDragStateChanged(int v) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewReleased(View view0, float f, float f1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public boolean tryCaptureView(View view0, int v) {
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] Kkkkkkkk;
        boolean aJZ;
        boolean aKa;
        Paint aKb;
        public float weight;

        static {
        }

        public LayoutParams() {
        }

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams slidingPaneLayout$LayoutParams0) {
        }
    }

    public interface PanelSlideListener {
        void Mmmm(View arg1);

        void Mmmmm(View arg1);

        void Wwwwwwwwwwwwww(View arg1, float arg2);
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        boolean isOpen;

        static {
        }

        SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.slidingpanelayout.widget.SlidingPaneLayout.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState Wwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                return new SavedState(parcel0, null);
            }

            public SavedState[] ch(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static class SimplePanelSlideListener implements PanelSlideListener {
        @Override  // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        public void Mmmm(View view0) {
        }

        @Override  // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        public void Mmmmm(View view0) {
        }

        @Override  // androidx.slidingpanelayout.widget.SlidingPaneLayout$PanelSlideListener
        public void Wwwwwwwwwwwwww(View view0, float f) {
        }
    }

    private static final String TAG;
    private static final int aJC;
    private static final int aJD;
    private int aJE;
    private int aJF;
    private Drawable aJG;
    private Drawable aJH;
    private final int aJI;
    private boolean aJJ;
    View aJK;
    float aJL;
    private float aJM;
    int aJN;
    boolean aJO;
    private int aJP;
    private PanelSlideListener aJQ;
    final ViewDragHelper aJR;
    boolean aJS;
    final ArrayList aJT;
    private Method aJU;
    private Field aJV;
    private boolean aJW;
    private float aeH;
    private float aeI;
    private final Rect aeW;
    private static final int aeh;
    private boolean aez;

    public SlidingPaneLayout(Context context0) {
        this(context0, null);
    }

    public SlidingPaneLayout(Context context0, AttributeSet attributeSet0) {
    }

    public SlidingPaneLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.aJE = -858993460;
        this.aez = true;
        this.aeW = new Rect();
        this.aJT = new ArrayList();
        float f = context0.getResources().getDisplayMetrics().density;
        this.aJI = (int)(32.0f * f + 0.5f);
        this.setWillNotDraw(false);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new AccessibilityDelegate(this));
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(this, 1);
        this.aJR = ViewDragHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0.5f, new DragHelperCallback(this));
        this.aJR.Kkkkkkkkkkkkkkkkk(f * 400.0f);
    }

    void Cc(View view0) {
    }

    void Ccc(View view0) {
    }

    private void Illlllllllllllllllllllll(float f) {
    }

    private boolean Kkkkkkkkkkkkkkkkkk(View view0, int v) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkk(View view0, int v) {
    }

    boolean Mmmmmmm(View view0) {
        if(view0 == null) {
            return false;
        }
        LayoutParams slidingPaneLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
        return (this.aJJ) && (slidingPaneLayout$LayoutParams0.aKa) && ((this.aJL > 0.0f));
    }

    void Mmmmmmmm(View view0) {
        if(Build.VERSION.SDK_INT >= 17) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ((LayoutParams)view0.getLayoutParams()).aKb);
            return;
        }
        if(Build.VERSION.SDK_INT >= 16) {
            if(!this.aJW) {
                try {
                    this.aJU = View.class.getDeclaredMethod("getDisplayList", ((Class[])0));
                }
                catch(NoSuchMethodException noSuchMethodException0) {
                    Log.e("SlidingPaneLayout", "Couldn\'t fetch getDisplayList method; dimming won\'t work right.", noSuchMethodException0);
                }
                try {
                    this.aJV = View.class.getDeclaredField("mRecreateDisplayList");
                    this.aJV.setAccessible(true);
                }
                catch(NoSuchFieldException noSuchFieldException0) {
                    Log.e("SlidingPaneLayout", "Couldn\'t fetch mRecreateDisplayList field; dimming will be slow.", noSuchFieldException0);
                }
                this.aJW = true;
            }
            if(this.aJU != null) {
                Field field0 = this.aJV;
                if(field0 == null) {
                    view0.invalidate();
                    return;
                }
                try {
                    field0.setBoolean(view0, true);
                    this.aJU.invoke(view0, ((Object[])0));
                }
                catch(Exception exception0) {
                    Log.e("SlidingPaneLayout", "Error refreshing display list state", exception0);
                }
                goto label_31;
            }
            view0.invalidate();
            return;
        }
    label_31:
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom());
    }

    private static boolean Mmmmmmmmm(View view0) {
    }

    void Mmmmmmmmmm(View view0) {
    }

    void Mmmmmmmmmmm(View view0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, int v) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z, int v, int v1, int v2) {
    }

    void cg(int v) {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas0, View view0, long v) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public int getCoveredFadeColor() {
    }

    public int getParallaxDistance() {
        return this.aJP;
    }

    public int getSliderFadeColor() {
    }

    public boolean isOpen() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v21;
        int v20;
        int v18;
        int v17;
        boolean z1 = this.pV();
        if(z1) {
            this.aJR.m(2);
        }
        else {
            this.aJR.m(1);
        }
        int v4 = v2 - v;
        int v5 = z1 ? this.getPaddingRight() : this.getPaddingLeft();
        int v6 = z1 ? this.getPaddingLeft() : this.getPaddingRight();
        int v7 = this.getPaddingTop();
        int v8 = this.getChildCount();
        if(this.aez) {
            this.aJL = !this.aJJ || !this.aJS ? 0.0f : 1.0f;
        }
        int v9 = v5;
        int v10 = v9;
        int v11 = 0;
        while(v11 < v8) {
            View view0 = this.getChildAt(v11);
            if(view0.getVisibility() != 8) {
                LayoutParams slidingPaneLayout$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                int v12 = view0.getMeasuredWidth();
                if(slidingPaneLayout$LayoutParams0.aJZ) {
                    int v13 = v4 - v6;
                    int v14 = Math.min(v9, v13 - this.aJI) - v10 - (slidingPaneLayout$LayoutParams0.leftMargin + slidingPaneLayout$LayoutParams0.rightMargin);
                    this.aJN = v14;
                    int v15 = z1 ? slidingPaneLayout$LayoutParams0.rightMargin : slidingPaneLayout$LayoutParams0.leftMargin;
                    slidingPaneLayout$LayoutParams0.aKa = v10 + v15 + v14 + v12 / 2 > v13;
                    int v16 = (int)(((float)v14) * this.aJL);
                    v17 = v15 + v16 + v10;
                    this.aJL = ((float)v16) / ((float)this.aJN);
                    v18 = 0;
                }
                else if(this.aJJ) {
                    int v19 = this.aJP;
                    if(v19 == 0) {
                        goto label_37;
                    }
                    v18 = (int)((1.0f - this.aJL) * ((float)v19));
                    v17 = v9;
                }
                else {
                label_37:
                    v17 = v9;
                    v18 = 0;
                }
                if(z1) {
                    v20 = v4 - v17 + v18;
                    v21 = v20 - v12;
                }
                else {
                    v21 = v17 - v18;
                    v20 = v21 + v12;
                }
                view0.layout(v21, v7, v20, view0.getMeasuredHeight() + v7);
                v9 += view0.getWidth();
                v10 = v17;
            }
            ++v11;
        }
        if(this.aez) {
            if(this.aJJ) {
                if(this.aJP != 0) {
                    this.Illlllllllllllllllllllll(this.aJL);
                }
                if(((LayoutParams)this.aJK.getLayoutParams()).aKa) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aJK, this.aJL, this.aJE);
                }
            }
            else {
                for(int v22 = 0; v22 < v8; ++v22) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getChildAt(v22), 0.0f, this.aJE);
                }
            }
            this.Mmmmmmmmmm(this.aJK);
        }
        this.aez = false;
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(v != v2) {
            this.aez = true;
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(!this.aJJ) {
            return super.onTouchEvent(motionEvent0);
        }
        this.aJR.Wwwwwwwwwwwwwwwwwwwww(motionEvent0);
        switch(motionEvent0.getActionMasked()) {
            case 0: {
                float f = motionEvent0.getX();
                float f1 = motionEvent0.getY();
                this.aeH = f;
                this.aeI = f1;
                return true;
            }
            case 1: {
                break;
            }
            default: {
                return true;
            }
        }
        if(this.Mmmmmmm(this.aJK)) {
            float f2 = motionEvent0.getX();
            float f3 = motionEvent0.getY();
            float f4 = f2 - this.aeH;
            float f5 = f3 - this.aeI;
            int v = this.aJR.getTouchSlop();
            if(((f4 * f4 + f5 * f5 < ((float)(v * v)))) && (this.aJR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aJK, ((int)f2), ((int)f3)))) {
                this.Kkkkkkkkkkkkkkkkkkk(this.aJK, 0);
                return true;
            }
        }
        return true;
    }

    void pO() {
    }

    public void pP() {
    }

    public boolean pQ() {
    }

    public void pR() {
    }

    public boolean pS() {
    }

    public boolean pT() {
    }

    public boolean pU() {
    }

    boolean pV() {
    }

    @Override  // android.view.ViewGroup
    public void requestChildFocus(View view0, View view1) {
    }

    public void setCoveredFadeColor(int v) {
    }

    public void setPanelSlideListener(PanelSlideListener slidingPaneLayout$PanelSlideListener0) {
    }

    public void setParallaxDistance(int v) {
        this.aJP = v;
        this.requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable0) {
        this.setShadowDrawableLeft(drawable0);
    }

    public void setShadowDrawableLeft(Drawable drawable0) {
        this.aJG = drawable0;
    }

    public void setShadowDrawableRight(Drawable drawable0) {
    }

    public void setShadowResource(int v) {
    }

    public void setShadowResourceLeft(int v) {
    }

    public void setShadowResourceRight(int v) {
    }

    public void setSliderFadeColor(int v) {
        this.aJE = v;
    }
}

