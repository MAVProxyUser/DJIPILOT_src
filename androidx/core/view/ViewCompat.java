package androidx.core.view;

import android.content.ClipData;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View.AccessibilityDelegate;
import android.view.View.DragShadowBuilder;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnUnhandledKeyEventListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.R.id;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ViewCompat {
    static class AccessibilityPaneVisibilityManager implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
        private WeakHashMap Yv;

        void O0(View view0) {
            this.Yv.remove(view0);
            view0.removeOnAttachStateChangeListener(this);
            this.OO00000000(view0);
        }

        void O00(View view0) {
        }

        private void OO00000000(View view0) {
        }

        private void OO000000000(View view0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
        }

        @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
        public void onGlobalLayout() {
        }

        @Override  // android.view.View$OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view0) {
        }

        @Override  // android.view.View$OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view0) {
        }
    }

    static abstract class AccessibilityViewProperty {
        private final int Yw;
        private final Class Yx;
        private final int Yy;

        AccessibilityViewProperty(int v, Class class0, int v1) {
        }

        AccessibilityViewProperty(int v, Class class0, int v1, int v2) {
        }

        abstract Object O0000(View arg1);

        Object OO0000000(View view0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            return object1.equals(object0) ^ 1;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        }

        abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, Object arg2);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) {
        }

        private boolean hu() {
        }

        private boolean hv() {
        }
    }

    static class Api21Impl {
        static WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, WindowInsetsCompat windowInsetsCompat0, Rect rect0) {
        }
    }

    static class Api23Impl {
        public static WindowInsets OO000000(View view0) {
        }
    }

    static class Api29Impl {
        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Context context0, int[] arr_v, AttributeSet attributeSet0, TypedArray typedArray0, int v, int v1) {
        }
    }

    public @interface FocusDirection {
    }

    public @interface FocusRealDirection {
    }

    public @interface FocusRelativeDirection {
    }

    public @interface NestedScrollType {
    }

    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(View arg1, KeyEvent arg2);
    }

    public @interface ScrollAxis {
    }

    public @interface ScrollIndicators {
    }

    static class UnhandledKeyEventManager {
        private WeakHashMap YA;
        private SparseArray YB;
        private WeakReference YC;
        private static final ArrayList Yz;

        static {
        }

        static void OO000(View view0) {
            ArrayList arrayList0 = UnhandledKeyEventManager.Yz;
            synchronized(arrayList0) {
                for(int v = 0; v < UnhandledKeyEventManager.Yz.size(); ++v) {
                    if(((WeakReference)UnhandledKeyEventManager.Yz.get(v)).get() == view0) {
                        UnhandledKeyEventManager.Yz.remove(v);
                        return;
                    }
                }
                return;
            }
        }

        static void OO0000(View view0) {
        }

        static UnhandledKeyEventManager OO00000(View view0) {
            UnhandledKeyEventManager viewCompat$UnhandledKeyEventManager0 = (UnhandledKeyEventManager)view0.getTag(id.tag_unhandled_key_event_manager);
            if(viewCompat$UnhandledKeyEventManager0 == null) {
                viewCompat$UnhandledKeyEventManager0 = new UnhandledKeyEventManager();
                view0.setTag(id.tag_unhandled_key_event_manager, viewCompat$UnhandledKeyEventManager0);
            }
            return viewCompat$UnhandledKeyEventManager0;
        }

        private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, KeyEvent keyEvent0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, KeyEvent keyEvent0) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyEvent keyEvent0) {
        }

        private SparseArray hw() {
        }

        private void hx() {
        }

        private boolean onUnhandledKeyEvent(View view0, KeyEvent keyEvent0) {
        }
    }

    public static final int ACCESSIBILITY_LIVE_REGION_ASSERTIVE;
    public static final int ACCESSIBILITY_LIVE_REGION_NONE;
    public static final int ACCESSIBILITY_LIVE_REGION_POLITE;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_AUTO;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS;
    public static final int IMPORTANT_FOR_ACCESSIBILITY_YES;
    public static final int LAYER_TYPE_HARDWARE;
    public static final int LAYER_TYPE_NONE;
    public static final int LAYER_TYPE_SOFTWARE;
    public static final int LAYOUT_DIRECTION_INHERIT;
    public static final int LAYOUT_DIRECTION_LOCALE;
    public static final int LAYOUT_DIRECTION_LTR;
    public static final int LAYOUT_DIRECTION_RTL;
    public static final int MEASURED_HEIGHT_STATE_SHIFT;
    public static final int MEASURED_SIZE_MASK;
    public static final int MEASURED_STATE_MASK;
    public static final int MEASURED_STATE_TOO_SMALL;
    public static final int OVER_SCROLL_ALWAYS;
    public static final int OVER_SCROLL_IF_CONTENT_SCROLLS;
    public static final int OVER_SCROLL_NEVER;
    public static final int SCROLL_AXIS_HORIZONTAL;
    public static final int SCROLL_AXIS_NONE;
    public static final int SCROLL_AXIS_VERTICAL;
    public static final int SCROLL_INDICATOR_BOTTOM;
    public static final int SCROLL_INDICATOR_END;
    public static final int SCROLL_INDICATOR_LEFT;
    public static final int SCROLL_INDICATOR_RIGHT;
    public static final int SCROLL_INDICATOR_START;
    public static final int SCROLL_INDICATOR_TOP;
    private static final String TAG;
    public static final int Yb;
    public static final int Yc;
    private static final AtomicInteger Yd;
    private static Field Ye;
    private static boolean Yf;
    private static Field Yg;
    private static boolean Yh;
    private static Method Yi;
    private static Method Yj;
    private static boolean Yk;
    private static WeakHashMap Yl;
    private static WeakHashMap Ym;
    private static Method Yn;
    private static Field Yo;
    private static boolean Yp;
    private static ThreadLocal Yq;
    private static final int[] Yr;
    private static AccessibilityPaneVisibilityManager Ys;

    static {
        ViewCompat.Yd = new AtomicInteger(1);
        ViewCompat.Ym = null;
        ViewCompat.Yp = false;
        ViewCompat.Yr = new int[]{id.accessibility_custom_action_0, id.accessibility_custom_action_1, id.accessibility_custom_action_2, id.accessibility_custom_action_3, id.accessibility_custom_action_4, id.accessibility_custom_action_5, id.accessibility_custom_action_6, id.accessibility_custom_action_7, id.accessibility_custom_action_8, id.accessibility_custom_action_9, id.accessibility_custom_action_10, id.accessibility_custom_action_11, id.accessibility_custom_action_12, id.accessibility_custom_action_13, id.accessibility_custom_action_14, id.accessibility_custom_action_15, id.accessibility_custom_action_16, id.accessibility_custom_action_17, id.accessibility_custom_action_18, id.accessibility_custom_action_19, id.accessibility_custom_action_20, id.accessibility_custom_action_21, id.accessibility_custom_action_22, id.accessibility_custom_action_23, id.accessibility_custom_action_24, id.accessibility_custom_action_25, id.accessibility_custom_action_26, id.accessibility_custom_action_27, id.accessibility_custom_action_28, id.accessibility_custom_action_29, id.accessibility_custom_action_30, id.accessibility_custom_action_31};
        ViewCompat.Ys = new AccessibilityPaneVisibilityManager();
    }

    public static boolean IIl(View view0) {
    }

    public static boolean IIll(View view0) {
    }

    public static int IIlll(View view0) {
    }

    public static void IIllll(View view0) {
    }

    public static Display IIlllll(View view0) {
    }

    public static int IIllllll(View view0) {
    }

    public static boolean IIlllllll(View view0) {
    }

    public static boolean IIllllllll(View view0) {
        return Build.VERSION.SDK_INT >= 19 ? view0.isAttachedToWindow() : view0.getWindowToken() != null;
    }

    public static Rect IIlllllllll(View view0) {
    }

    private static void Il(View view0) {
    }

    public static float Ill(View view0) {
    }

    public static boolean Illl(View view0) {
        return Build.VERSION.SDK_INT < 19 ? false : view0.isLayoutDirectionResolved();
    }

    public static boolean Illll(View view0) {
    }

    public static boolean Illlll(View view0) {
        return Build.VERSION.SDK_INT < 18 ? false : view0.isInLayout();
    }

    public static boolean Illllll(View view0) {
    }

    public static void Illlllll(View view0) {
        if(Build.VERSION.SDK_INT >= 21) {
            view0.stopNestedScroll();
            return;
        }
        if((view0 instanceof NestedScrollingChild)) {
            ((NestedScrollingChild)view0).stopNestedScroll();
        }
    }

    public static boolean Illllllll(View view0) {
        if(Build.VERSION.SDK_INT >= 21) {
            return view0.isNestedScrollingEnabled();
        }
        return (view0 instanceof NestedScrollingChild) ? ((NestedScrollingChild)view0).isNestedScrollingEnabled() : false;
    }

    public static PorterDuff.Mode Illlllllll(View view0) {
        if(Build.VERSION.SDK_INT >= 21) {
            return view0.getBackgroundTintMode();
        }
        return (view0 instanceof TintableBackgroundView) ? ((TintableBackgroundView)view0).getSupportBackgroundTintMode() : null;
    }

    public static ColorStateList Illllllllll(View view0) {
    }

    public static boolean Illlllllllll(View view0) {
    }

    public static boolean Illllllllllll(View view0) {
    }

    public static WindowInsetsCompat Illlllllllllll(View view0) {
    }

    public static List Illllllllllllll(View view0) {
    }

    public static void Illlllllllllllll(View view0) {
    }

    public static boolean Illllllllllllllll(View view0) {
    }

    public static void Illlllllllllllllll(View view0) {
    }

    public static int Illllllllllllllllll(View view0) {
    }

    public static String Illlllllllllllllllll(View view0) {
    }

    public static float Illllllllllllllllllll(View view0) {
    }

    public static float Illlllllllllllllllllll(View view0) {
    }

    public static float Illllllllllllllllllllll(View view0) {
    }

    @Deprecated
    public static float Illlllllllllllllllllllll(View view0) {
        return view0.getX();
    }

    public static float Illllllllllllllllllllllll(View view0) {
    }

    public static float Illlllllllllllllllllllllll(View view0) {
    }

    public static float Illllllllllllllllllllllllll(View view0) {
    }

    public static float Illlllllllllllllllllllllllll(View view0) {
    }

    public static float Illllllllllllllllllllllllllll(View view0) {
    }

    public static float Kk(View view0) {
    }

    public static float Kkk(View view0) {
    }

    public static ViewPropertyAnimatorCompat Kkkk(View view0) {
    }

    public static int Kkkkk(View view0) {
    }

    public static int Kkkkkk(View view0) {
    }

    public static Matrix Kkkkkkk(View view0) {
    }

    public static float Kkkkkkkk(View view0) {
    }

    public static float Kkkkkkkkk(View view0) {
    }

    public static void Kkkkkkkkkk(View view0) {
    }

    public static void Kkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkkkk(View view0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static ViewParent Kkkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    @Deprecated
    public static float Kkkkkkkkkkkkkkkkkkkkkkk(View view0) {
        return view0.getAlpha();
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    private static int Kkkkkkkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(View view0) {
    }

    public static boolean O000000(View view0) {
    }

    public static CharSequence O0000000(View view0) {
    }

    public static boolean O00000000(View view0) {
    }

    public static boolean O000000000(View view0) {
    }

    public static boolean O0000000000(View view0) {
    }

    public static int Www(View view0) {
    }

    public static void Wwww(View view0) {
    }

    public static boolean Wwwww(View view0) {
    }

    private static View.AccessibilityDelegate Wwwwww(View view0) {
    }

    private static View.AccessibilityDelegate Wwwwwww(View view0) {
    }

    static AccessibilityDelegateCompat Wwwwwwww(View view0) {
    }

    public static AccessibilityDelegateCompat Wwwwwwwww(View view0) {
    }

    public static boolean Wwwwwwwwww(View view0) {
        return ViewCompat.Wwwwwww(view0) != null;
    }

    static void Wwwwwwwwwww(View view0, int v) {
    }

    public static boolean Wwwwwwwwwww(View view0) {
    }

    public static int Wwwwwwwwwwww(View view0) {
    }

    public static void Wwwwwwwwwwww(View view0, int v) {
    }

    public static int Wwwwwwwwwwwww(View view0) {
    }

    public static void Wwwwwwwwwwwww(View view0, int v) {
        if(Build.VERSION.SDK_INT >= 23) {
            view0.setScrollIndicators(v);
        }
    }

    private static void Wwwwwwwwwwwwww(View view0, int v) {
        view0.offsetLeftAndRight(v);
        if(view0.getVisibility() == 0) {
            ViewCompat.Il(view0);
            ViewParent viewParent0 = view0.getParent();
            if((viewParent0 instanceof View)) {
                ViewCompat.Il(((View)viewParent0));
            }
        }
    }

    public static void Wwwwwwwwwwwwwww(View view0, int v) {
    }

    private static void Wwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwww(View view0, int v) {
        if(Build.VERSION.SDK_INT >= 23) {
            view0.offsetTopAndBottom(v);
            return;
        }
        if(Build.VERSION.SDK_INT >= 21) {
            Rect rect0 = ViewCompat.hp();
            int v1 = 0;
            ViewParent viewParent0 = view0.getParent();
            if((viewParent0 instanceof View)) {
                rect0.set(((View)viewParent0).getLeft(), ((View)viewParent0).getTop(), ((View)viewParent0).getRight(), ((View)viewParent0).getBottom());
                v1 = rect0.intersects(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom()) ^ 1;
            }
            ViewCompat.Wwwwwwwwwwwwwwww(view0, v);
            if(v1 != 0 && (rect0.intersect(view0.getLeft(), view0.getTop(), view0.getRight(), view0.getBottom()))) {
                ((View)viewParent0).invalidate(rect0);
                return;
            }
        }
        else {
            ViewCompat.Wwwwwwwwwwwwwwww(view0, v);
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwww(View view0, int v) {
        if((view0 instanceof NestedScrollingChild2)) {
            ((NestedScrollingChild2)view0).hasNestedScrollingParent(v);
            return false;
        }
        return v == 0 ? ViewCompat.Illllll(view0) : false;
    }

    public static void Wwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static View Wwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setPivotX(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setScaleX(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setRotationX(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setRotation(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setY(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    @Deprecated
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        view0.setX(f);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View view0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, KeyEvent keyEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, OnUnhandledKeyEventListenerCompat viewCompat$OnUnhandledKeyEventListenerCompat0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CharSequence charSequence0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Runnable runnable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, KeyEvent keyEvent0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CharSequence charSequence0, AccessibilityViewCommand accessibilityViewCommand0) {
    }

    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, int v) {
    }

    public static WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, WindowInsetsCompat windowInsetsCompat0) {
    }

    public static WindowInsetsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, WindowInsetsCompat windowInsetsCompat0, Rect rect0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, Paint paint0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Context context0, int[] arr_v, AttributeSet attributeSet0, TypedArray typedArray0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Paint paint0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, PorterDuff.Mode porterDuff$Mode0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Drawable drawable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View.DragShadowBuilder view$DragShadowBuilder0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AccessibilityDelegateCompat accessibilityDelegateCompat0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, OnApplyWindowInsetsListener onApplyWindowInsetsListener0) {
        if(Build.VERSION.SDK_INT >= 21) {
            if(onApplyWindowInsetsListener0 == null) {
                view0.setOnApplyWindowInsetsListener(null);
                return;
            }
            view0.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(onApplyWindowInsetsListener0) {
                final OnApplyWindowInsetsListener Yt;

                @Override  // android.view.View$OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view0, WindowInsets windowInsets0) {
                }
            });
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, PointerIconCompat pointerIconCompat0) {
        if(Build.VERSION.SDK_INT >= 24) {
            view0.setPointerIcon(((PointerIcon)(pointerIconCompat0 == null ? null : pointerIconCompat0.ho())));
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, OnUnhandledKeyEventListenerCompat viewCompat$OnUnhandledKeyEventListenerCompat0) {

        class androidx.core.view.ViewCompat.2 implements View.OnUnhandledKeyEventListener {
            final OnUnhandledKeyEventListenerCompat Yu;

            androidx.core.view.ViewCompat.2(OnUnhandledKeyEventListenerCompat viewCompat$OnUnhandledKeyEventListenerCompat0) {
            }

            @Override  // android.view.View$OnUnhandledKeyEventListener
            public boolean onUnhandledKeyEvent(View view0, KeyEvent keyEvent0) {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AccessibilityActionCompat accessibilityNodeInfoCompat$AccessibilityActionCompat0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AccessibilityActionCompat accessibilityNodeInfoCompat$AccessibilityActionCompat0, CharSequence charSequence0, AccessibilityViewCommand accessibilityViewCommand0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CharSequence charSequence0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Runnable runnable0, long v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Collection collection0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, List list0) {
        if(Build.VERSION.SDK_INT >= 29) {
            view0.setSystemGestureExclusionRects(list0);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String[] arr_s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1) {
        if(Build.VERSION.SDK_INT >= 21) {
            return view0.dispatchNestedPreFling(f, f1);
        }
        return (view0 instanceof NestedScrollingChild) ? ((NestedScrollingChild)view0).dispatchNestedPreFling(f, f1) : false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f, float f1, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int[] arr_v) {
        if(Build.VERSION.SDK_INT >= 21) {
            return view0.dispatchNestedScroll(v, v1, v2, v3, arr_v);
        }
        return (view0 instanceof NestedScrollingChild) ? ((NestedScrollingChild)view0).dispatchNestedScroll(v, v1, v2, v3, arr_v) : false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3, int[] arr_v, int v4) {
        if((view0 instanceof NestedScrollingChild2)) {
            return ((NestedScrollingChild2)view0).dispatchNestedScroll(v, v1, v2, v3, arr_v, v4);
        }
        return v4 == 0 ? ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v, v1, v2, v3, arr_v) : false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int[] arr_v, int[] arr_v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, ClipData clipData0, View.DragShadowBuilder view$DragShadowBuilder0, Object object0, int v) {
    }

    public static int combineMeasuredStates(int v, int v1) {
    }

    public static int generateViewId() {
    }

    public static AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view0) {
    }

    private static List getActionList(View view0) {
        List list0 = (ArrayList)view0.getTag(id.tag_accessibility_actions);
        if(list0 == null) {
            list0 = new ArrayList();
            view0.setTag(id.tag_accessibility_actions, list0);
        }
        return list0;
    }

    private static Rect hp() {
    }

    private static void hq() {
    }

    private static AccessibilityViewProperty hr() {
        return new AccessibilityViewProperty(id.tag_screen_reader_focusable, Boolean.class, 28) {
            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            Object O0000(View view0) {
            }

            Boolean O00000(View view0) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0), ((Boolean)object1));
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ((Boolean)object0));
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Boolean boolean0) {
                view0.setScreenReaderFocusable(boolean0.booleanValue());
            }

            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) {
            }
        };
    }

    private static AccessibilityViewProperty hs() {

        class androidx.core.view.ViewCompat.4 extends AccessibilityViewProperty {
            androidx.core.view.ViewCompat.4(int v, Class class0, int v1, int v2) {
            }

            CharSequence O000(View view0) {
                return view0.getAccessibilityPaneTitle();
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            Object O0000(View view0) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CharSequence charSequence0) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
            }

            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, CharSequence charSequence1) {
                return TextUtils.equals(charSequence0, charSequence1) ^ 1;
            }
        }

    }

    private static AccessibilityViewProperty ht() {

        class androidx.core.view.ViewCompat.5 extends AccessibilityViewProperty {
            androidx.core.view.ViewCompat.5(int v, Class class0, int v1) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            Object O0000(View view0) {
            }

            Boolean O00000(View view0) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
            }

            @Override  // androidx.core.view.ViewCompat$AccessibilityViewProperty
            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Boolean boolean0) {
            }

            boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1) {
            }
        }

    }

    public static WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
    }

    public static void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    public static void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
    }

    public static void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
    }

    public static boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        return Build.VERSION.SDK_INT < 16 ? false : view0.performAccessibilityAction(v, bundle0);
    }

    public static int resolveSizeAndState(int v, int v1, int v2) {
    }

    public static void setLabelFor(View view0, int v) {
    }
}

