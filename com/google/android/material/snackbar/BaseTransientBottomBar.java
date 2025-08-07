package com.google.android.material.snackbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat.TouchExplorationStateChangeListener;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R.layout;
import com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.List;

public abstract class BaseTransientBottomBar {
    public static abstract class BaseCallback {
        public @interface DismissEvent {
        }

        public static final int DISMISS_EVENT_ACTION;
        public static final int DISMISS_EVENT_CONSECUTIVE;
        public static final int DISMISS_EVENT_MANUAL;
        public static final int DISMISS_EVENT_SWIPE;
        public static final int DISMISS_EVENT_TIMEOUT;

        public void onDismissed(Object object0, int v) {
        }

        public void onShown(Object object0) {
        }
    }

    public static class Behavior extends SwipeDismissBehavior {
        private final BehaviorDelegate delegate;

        static void access$000(Behavior baseTransientBottomBar$Behavior0, BaseTransientBottomBar baseTransientBottomBar0) {
        }

        @Override  // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean canSwipeDismissView(View view0) {
            return this.delegate.canSwipeDismissView(view0);
        }

        @Override  // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar0) {
        }
    }

    public static class BehaviorDelegate {
        private Callback managerCallback;

        public BehaviorDelegate(SwipeDismissBehavior swipeDismissBehavior0) {
        }

        public boolean canSwipeDismissView(View view0) {
        }

        public void onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        }

        public void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar0) {
        }
    }

    public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
    }

    public @interface Duration {
    }

    public interface OnAttachStateChangeListener {
        void onViewAttachedToWindow(View arg1);

        void onViewDetachedFromWindow(View arg1);
    }

    public interface OnLayoutChangeListener {
        void onLayoutChange(View arg1, int arg2, int arg3, int arg4, int arg5);
    }

    public static class SnackbarBaseLayout extends FrameLayout {
        private final AccessibilityManager accessibilityManager;
        private OnAttachStateChangeListener onAttachStateChangeListener;
        private OnLayoutChangeListener onLayoutChangeListener;
        private final TouchExplorationStateChangeListener touchExplorationStateChangeListener;

        protected SnackbarBaseLayout(Context context0) {
        }

        protected SnackbarBaseLayout(Context context0, AttributeSet attributeSet0) {

            class com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1 implements TouchExplorationStateChangeListener {
                com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1(SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout0) {
                }

                @Override  // androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener
                public void onTouchExplorationStateChanged(boolean z) {
                }
            }

        }

        static void access$300(SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout0, boolean z) {
        }

        @Override  // android.view.ViewGroup
        protected void onAttachedToWindow() {
        }

        @Override  // android.view.ViewGroup
        protected void onDetachedFromWindow() {
        }

        @Override  // android.widget.FrameLayout
        protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        }

        private void setClickableOrFocusableBasedOnAccessibility(boolean z) {
        }

        void setOnAttachStateChangeListener(OnAttachStateChangeListener baseTransientBottomBar$OnAttachStateChangeListener0) {
        }

        void setOnLayoutChangeListener(OnLayoutChangeListener baseTransientBottomBar$OnLayoutChangeListener0) {
        }
    }

    static final int ANIMATION_DURATION;
    static final int ANIMATION_FADE_DURATION;
    public static final int LENGTH_INDEFINITE;
    public static final int LENGTH_LONG;
    public static final int LENGTH_SHORT;
    static final int MSG_DISMISS;
    static final int MSG_SHOW;
    private static final int[] SNACKBAR_STYLE_ATTR;
    private static final boolean USE_OFFSET_API;
    private final AccessibilityManager accessibilityManager;
    private Behavior behavior;
    private List callbacks;
    private final com.google.android.material.snackbar.ContentViewCallback contentViewCallback;
    private final Context context;
    private int duration;
    static final Handler handler;
    final Callback managerCallback;
    private final ViewGroup targetParent;
    protected final SnackbarBaseLayout view;

    static {
    }

    protected BaseTransientBottomBar(ViewGroup viewGroup0, View view0, com.google.android.material.snackbar.ContentViewCallback contentViewCallback0) {

        class com.google.android.material.snackbar.BaseTransientBottomBar.2 implements OnApplyWindowInsetsListener {
            com.google.android.material.snackbar.BaseTransientBottomBar.2() {
                BaseTransientBottomBar.this = baseTransientBottomBar0;
                super();
            }

            @Override  // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
            }
        }


        class com.google.android.material.snackbar.BaseTransientBottomBar.3 extends AccessibilityDelegateCompat {
            com.google.android.material.snackbar.BaseTransientBottomBar.3(BaseTransientBottomBar baseTransientBottomBar0) {
            }

            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
            }

            @Override  // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
                if(v == 0x100000) {
                    BaseTransientBottomBar.this.dismiss();
                    return true;
                }
                return super.performAccessibilityAction(view0, v, bundle0);
            }
        }

    }

    static com.google.android.material.snackbar.ContentViewCallback access$100(BaseTransientBottomBar baseTransientBottomBar0) {
    }

    static boolean access$200() {
        return BaseTransientBottomBar.USE_OFFSET_API;
    }

    public BaseTransientBottomBar addCallback(BaseCallback baseTransientBottomBar$BaseCallback0) {
    }

    void animateViewIn() {

        class com.google.android.material.snackbar.BaseTransientBottomBar.8 extends AnimatorListenerAdapter {
            com.google.android.material.snackbar.BaseTransientBottomBar.8(BaseTransientBottomBar baseTransientBottomBar0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                BaseTransientBottomBar.this.onViewShown();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }


        class com.google.android.material.snackbar.BaseTransientBottomBar.9 implements ValueAnimator.AnimatorUpdateListener {
            private int previousAnimatedIntValue;
            final int val$translationYBottom;

            com.google.android.material.snackbar.BaseTransientBottomBar.9(BaseTransientBottomBar baseTransientBottomBar0, int v) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    private void animateViewOut(int v) {

        class com.google.android.material.snackbar.BaseTransientBottomBar.10 extends AnimatorListenerAdapter {
            final int val$event;

            com.google.android.material.snackbar.BaseTransientBottomBar.10(BaseTransientBottomBar baseTransientBottomBar0, int v) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }


        class com.google.android.material.snackbar.BaseTransientBottomBar.11 implements ValueAnimator.AnimatorUpdateListener {
            private int previousAnimatedIntValue;

            com.google.android.material.snackbar.BaseTransientBottomBar.11() {
                BaseTransientBottomBar.this = baseTransientBottomBar0;
                super();
                this.previousAnimatedIntValue = 0;
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    public void dismiss() {
    }

    protected void dispatchDismiss(int v) {
    }

    public Behavior getBehavior() {
    }

    public Context getContext() {
    }

    public int getDuration() {
    }

    protected SwipeDismissBehavior getNewBehavior() {
    }

    protected int getSnackbarBaseLayoutResId() {
        return this.hasSnackbarStyleAttr() ? layout.mtrl_layout_snackbar : layout.design_layout_snackbar;
    }

    private int getTranslationYBottom() {
    }

    public View getView() {
    }

    protected boolean hasSnackbarStyleAttr() {
    }

    final void hideView(int v) {
    }

    public boolean isShown() {
    }

    public boolean isShownOrQueued() {
        return SnackbarManager.getInstance().isCurrentOrNext(this.managerCallback);
    }

    void onViewHidden(int v) {
    }

    void onViewShown() {
    }

    public BaseTransientBottomBar removeCallback(BaseCallback baseTransientBottomBar$BaseCallback0) {
    }

    public BaseTransientBottomBar setBehavior(Behavior baseTransientBottomBar$Behavior0) {
    }

    public BaseTransientBottomBar setDuration(int v) {
    }

    boolean shouldAnimate() {
    }

    public void show() {
    }

    final void showView() {

        class com.google.android.material.snackbar.BaseTransientBottomBar.5 implements OnDismissListener {
            com.google.android.material.snackbar.BaseTransientBottomBar.5(BaseTransientBottomBar baseTransientBottomBar0) {
            }

            @Override  // com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener
            public void onDismiss(View view0) {
            }

            @Override  // com.google.android.material.behavior.SwipeDismissBehavior$OnDismissListener
            public void onDragStateChanged(int v) {
                switch(v) {
                    case 0: {
                        SnackbarManager.getInstance().restoreTimeoutIfPaused(BaseTransientBottomBar.this.managerCallback);
                        return;
                    }
                    case 1: 
                    case 2: {
                        SnackbarManager.getInstance().pauseTimeout(BaseTransientBottomBar.this.managerCallback);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
        }


        class com.google.android.material.snackbar.BaseTransientBottomBar.6 implements OnAttachStateChangeListener {
            com.google.android.material.snackbar.BaseTransientBottomBar.6(BaseTransientBottomBar baseTransientBottomBar0) {
            }

            @Override  // com.google.android.material.snackbar.BaseTransientBottomBar$OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view0) {
            }

            @Override  // com.google.android.material.snackbar.BaseTransientBottomBar$OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view0) {

                class com.google.android.material.snackbar.BaseTransientBottomBar.6.1 implements Runnable {
                    com.google.android.material.snackbar.BaseTransientBottomBar.6.1(com.google.android.material.snackbar.BaseTransientBottomBar.6 baseTransientBottomBar$60) {
                    }

                    @Override
                    public void run() {
                        BaseTransientBottomBar.this.onViewHidden(3);
                    }
                }

            }
        }


        class com.google.android.material.snackbar.BaseTransientBottomBar.7 implements OnLayoutChangeListener {
            com.google.android.material.snackbar.BaseTransientBottomBar.7(BaseTransientBottomBar baseTransientBottomBar0) {
            }

            @Override  // com.google.android.material.snackbar.BaseTransientBottomBar$OnLayoutChangeListener
            public void onLayoutChange(View view0, int v, int v1, int v2, int v3) {
            }
        }

    }

    final class com.google.android.material.snackbar.BaseTransientBottomBar.1 implements Handler.Callback {
        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class com.google.android.material.snackbar.BaseTransientBottomBar.4 implements Callback {
        com.google.android.material.snackbar.BaseTransientBottomBar.4(BaseTransientBottomBar baseTransientBottomBar0) {
        }

        @Override  // com.google.android.material.snackbar.SnackbarManager$Callback
        public void dismiss(int v) {
            Message message0 = BaseTransientBottomBar.handler.obtainMessage(1, v, 0, BaseTransientBottomBar.this);
            BaseTransientBottomBar.handler.sendMessage(message0);
        }

        @Override  // com.google.android.material.snackbar.SnackbarManager$Callback
        public void show() {
        }
    }

}

