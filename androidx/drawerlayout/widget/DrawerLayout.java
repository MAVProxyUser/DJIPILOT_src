package androidx.drawerlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper.Callback;
import androidx.customview.widget.ViewDragHelper;
import java.util.ArrayList;
import java.util.List;

public class DrawerLayout extends ViewGroup {
    class AccessibilityDelegate extends AccessibilityDelegateCompat {
        final DrawerLayout aeV;
        private final Rect aeW;

        AccessibilityDelegate(DrawerLayout drawerLayout0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, ViewGroup viewGroup0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat1) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            if(accessibilityEvent0.getEventType() == 0x20) {
                List list0 = accessibilityEvent0.getText();
                View view1 = this.aeV.jd();
                if(view1 != null) {
                    int v = this.aeV.Sss(view1);
                    CharSequence charSequence0 = this.aeV.w(v);
                    if(charSequence0 != null) {
                        list0.add(charSequence0);
                    }
                }
                return true;
            }
            return super.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0);
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        }
    }

    static final class ChildAccessibilityDelegate extends AccessibilityDelegateCompat {
        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }
    }

    public interface DrawerListener {
        void Wwwwwwwwwwwwwww(int arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, float arg2);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int aeX;
        private static final int aeY;
        private static final int aeZ;
        float afa;
        boolean afb;
        int afc;
        public int gravity;

        public LayoutParams(int v, int v1) {
            super(v, v1);
            this.gravity = 0;
        }

        public LayoutParams(int v, int v1, int v2) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams drawerLayout$LayoutParams0) {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        int afd;
        int afe;
        int aff;
        int afg;
        int afh;

        static {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class androidx.drawerlayout.widget.DrawerLayout.SavedState.1 implements Parcelable.ClassLoaderCreator {
            androidx.drawerlayout.widget.DrawerLayout.SavedState.1() {
                super();
            }

            public SavedState[] D(int v) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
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

    public static abstract class SimpleDrawerListener implements DrawerListener {
        @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        public void Wwwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        }

        @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        }
    }

    class ViewDragCallback extends Callback {
        final DrawerLayout aeV;
        private final int afi;
        private ViewDragHelper afj;
        private final Runnable afk;

        ViewDragCallback(DrawerLayout drawerLayout0, int v) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewDragHelper viewDragHelper0) {
            this.afj = viewDragHelper0;
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionHorizontal(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int clampViewPositionVertical(View view0, int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public int getViewHorizontalDragRange(View view0) {
        }

        public void iy() {
        }

        private void jf() {
        }

        void jg() {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onEdgeDragStarted(int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public boolean onEdgeLock(int v) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onEdgeTouched(int v, int v1) {
        }

        @Override  // androidx.customview.widget.ViewDragHelper$Callback
        public void onViewCaptured(View view0, int v) {
            ((LayoutParams)view0.getLayoutParams()).afb = false;
            this.jf();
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
            return (this.aeV.Oooooooooo(view0)) && (this.aeV.Wwwwww(view0, this.afi)) && this.aeV.Sssssss(view0) == 0;
        }

        class androidx.drawerlayout.widget.DrawerLayout.ViewDragCallback.1 implements Runnable {
            final ViewDragCallback afl;

            androidx.drawerlayout.widget.DrawerLayout.ViewDragCallback.1() {
                ViewDragCallback.this = drawerLayout$ViewDragCallback0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private static final int[] Illlllllllllllllll;
    public static final int STATE_DRAGGING;
    public static final int STATE_IDLE;
    public static final int STATE_SETTLING;
    private static final String TAG;
    public static final int adZ;
    private int aeA;
    private int aeB;
    private int aeC;
    private int aeD;
    private boolean aeE;
    private boolean aeF;
    private DrawerListener aeG;
    private float aeH;
    private float aeI;
    private Drawable aeJ;
    private Drawable aeK;
    private CharSequence aeL;
    private CharSequence aeM;
    private Object aeN;
    private Drawable aeO;
    private Drawable aeP;
    private Drawable aeQ;
    private Drawable aeR;
    private final ArrayList aeS;
    private Rect aeT;
    private Matrix aeU;
    public static final int aea;
    public static final int aeb;
    public static final int aec;
    private static final int aed;
    private static final int aee;
    private static final int aef;
    private static final int aeg;
    private static final int aeh;
    private static final boolean aei;
    private static final boolean aej;
    private static final float aek;
    static final int[] ael;
    static final boolean aem;
    private static final boolean aen;
    private final ChildAccessibilityDelegate aeo;
    private float aep;
    private int aeq;
    private int aer;
    private float aet;
    private final ViewDragHelper aeu;
    private final ViewDragHelper aev;
    private final ViewDragCallback aew;
    private final ViewDragCallback aex;
    private int aey;
    private boolean aez;
    private boolean mDrawStatusBarBackground;
    private boolean mInLayout;
    private List mListeners;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;

    static {
    }

    public DrawerLayout(Context context0) {
    }

    public DrawerLayout(Context context0, AttributeSet attributeSet0) {
    }

    public DrawerLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.aeo = new ChildAccessibilityDelegate();
        this.aer = 0x99000000;
        this.mScrimPaint = new Paint();
        this.aez = true;
        this.aeA = 3;
        this.aeB = 3;
        this.aeC = 3;
        this.aeD = 3;
        this.aeO = null;
        this.aeP = null;
        this.aeQ = null;
        this.aeR = null;
        this.setDescendantFocusability(0x40000);
        float f = this.getResources().getDisplayMetrics().density;
        this.aeq = (int)(64.0f * f + 0.5f);
        this.aew = new ViewDragCallback(this, 3);
        this.aex = new ViewDragCallback(this, 5);
        this.aeu = ViewDragHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 1.0f, this.aew);
        this.aeu.m(1);
        this.aeu.Kkkkkkkkkkkkkkkkk(400.0f * f);
        this.aew.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aeu);
        this.aev = ViewDragHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 1.0f, this.aex);
        this.aev.m(2);
        this.aev.Kkkkkkkkkkkkkkkkk(400.0f * f);
        this.aex.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aev);
        this.setFocusableInTouchMode(true);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(this, 1);
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new AccessibilityDelegate(this));
        this.setMotionEventSplittingEnabled(false);
        if(ViewCompat.Illllllllllllllll(this)) {
            if(Build.VERSION.SDK_INT >= 21) {
                this.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                    final DrawerLayout aeV;

                    @Override  // android.view.View$OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
                    }
                });
                this.setSystemUiVisibility(0x500);
                TypedArray typedArray0 = context0.obtainStyledAttributes(DrawerLayout.Illlllllllllllllll);
                try {
                    this.mStatusBarBackground = typedArray0.getDrawable(0);
                }
                catch(Throwable throwable0) {
                    typedArray0.recycle();
                    throw throwable0;
                }
                typedArray0.recycle();
            }
            else {
                this.mStatusBarBackground = null;
            }
        }
        this.aep = f * 10.0f;
        this.aeS = new ArrayList();
    }

    public void A(int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, true);
    }

    public boolean B(int v) {
    }

    public boolean C(int v) {
    }

    void IIllllll(boolean z) {
    }

    public void Illllllllllllllllllll(int v, int v1) {
    }

    public void Illlllllllllllllllllll(int v, int v1) {
    }

    static boolean Ooooo(View view0) {
    }

    public boolean Oooooo(View view0) {
    }

    public boolean Ooooooo(View view0) {
    }

    public void Oooooooo(View view0) {
    }

    public void Ooooooooo(View view0) {
    }

    boolean Oooooooooo(View view0) {
    }

    protected boolean Ooooooooooo(View view0) {
    }

    private static boolean Ss(View view0) {
    }

    int Sss(View view0) {
    }

    float Ssss(View view0) {
    }

    void Sssss(View view0) {
    }

    void Ssssss(View view0) {
    }

    public int Sssssss(View view0) {
    }

    boolean Wwwwww(View view0, int v) {
    }

    void Wwwwwwwwwwwwwwww(View view0, float f) {
        float f1 = this.Ssss(view0);
        float f2 = (float)view0.getWidth();
        view0.offsetLeftAndRight((this.Wwwwww(view0, 3) ? ((int)(f2 * f)) - ((int)(f1 * f2)) : -(((int)(f2 * f)) - ((int)(f1 * f2)))));
        this.Wwwwwwwwwwwwwwwww(view0, f);
    }

    void Wwwwwwwwwwwwwwwww(View view0, float f) {
    }

    void Wwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
        View view0 = this.x(v);
        if(view0 != null) {
            this.Wwwwwwwwwwwwwwwwwww(view0, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + DrawerLayout.y(v));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    private MotionEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawerListener drawerLayout$DrawerListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, View view0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, View view0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawerListener drawerLayout$DrawerListener0) {
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.addView(view0, v, viewGroup$LayoutParams0);
        if(this.iW() == null && !this.Oooooooooo(view0)) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, 1);
        }
        else {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, 4);
        }
        if(!DrawerLayout.aem) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, this.aeo);
        }
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.View
    public void computeScroll() {
    }

    @Override  // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas0, View view0, long v) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public float getDrawerElevation() {
    }

    public Drawable getStatusBarBackgroundDrawable() {
    }

    View iW() {
    }

    private void iX() {
        if(DrawerLayout.aen) {
            return;
        }
        this.aeJ = this.iY();
        this.aeK = this.iZ();
    }

    private Drawable iY() {
    }

    private Drawable iZ() {
    }

    public void ja() {
    }

    private boolean jb() {
    }

    private boolean jc() {
        return this.jd() != null;
    }

    View jd() {
        int v = this.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.getChildAt(v1);
            if((this.Oooooooooo(view0)) && (this.Oooooo(view0))) {
                return view0;
            }
        }
        return null;
    }

    void je() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.aez = true;
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        if(v == 4 && (this.jc())) {
            keyEvent0.startTracking();
            return true;
        }
        return super.onKeyDown(v, keyEvent0);
    }

    @Override  // android.view.View
    public boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        if(((SavedState)parcelable0).afd != 0) {
            View view0 = this.x(((SavedState)parcelable0).afd);
            if(view0 != null) {
                this.Ooooooooo(view0);
            }
        }
        if(((SavedState)parcelable0).afe != 3) {
            this.Illllllllllllllllllll(((SavedState)parcelable0).afe, 3);
        }
        if(((SavedState)parcelable0).aff != 3) {
            this.Illllllllllllllllllll(((SavedState)parcelable0).aff, 5);
        }
        if(((SavedState)parcelable0).afg != 3) {
            this.Illllllllllllllllllll(((SavedState)parcelable0).afg, 0x800003);
        }
        if(((SavedState)parcelable0).afh != 3) {
            this.Illllllllllllllllllll(((SavedState)parcelable0).afh, 0x800005);
        }
    }

    @Override  // android.view.View
    public void onRtlPropertiesChanged(int v) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public void setDrawerElevation(float f) {
        this.aep = f;
        for(int v = 0; v < this.getChildCount(); ++v) {
            View view0 = this.getChildAt(v);
            if(this.Oooooooooo(view0)) {
                ViewCompat.Wwwwwwwwwwwwwwwwwwwww(view0, this.aep);
            }
        }
    }

    public void setDrawerListener(DrawerListener drawerLayout$DrawerListener0) {
    }

    public void setDrawerLockMode(int v) {
    }

    public void setScrimColor(int v) {
    }

    public void setStatusBarBackground(int v) {
    }

    public void setStatusBarBackground(Drawable drawable0) {
    }

    public void setStatusBarBackgroundColor(int v) {
    }

    public int v(int v) {
    }

    public CharSequence w(int v) {
    }

    View x(int v) {
    }

    static String y(int v) {
    }

    public void z(int v) {
    }
}

