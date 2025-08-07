package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import com.google.android.material.R.layout;

public final class Snackbar extends BaseTransientBottomBar {
    public static class Callback extends BaseCallback {
        public static final int DISMISS_EVENT_ACTION;
        public static final int DISMISS_EVENT_CONSECUTIVE;
        public static final int DISMISS_EVENT_MANUAL;
        public static final int DISMISS_EVENT_SWIPE;
        public static final int DISMISS_EVENT_TIMEOUT;

        public void onDismissed(Snackbar snackbar0, int v) {
        }

        @Override  // com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback
        public void onDismissed(Object object0, int v) {
        }

        public void onShown(Snackbar snackbar0) {
        }

        @Override  // com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback
        public void onShown(Object object0) {
        }
    }

    public @interface Duration {
    }

    public static final class SnackbarLayout extends SnackbarBaseLayout {
        public SnackbarLayout(Context context0) {
        }

        public SnackbarLayout(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // android.widget.FrameLayout
        protected void onMeasure(int v, int v1) {
        }
    }

    public static final int LENGTH_INDEFINITE;
    public static final int LENGTH_LONG;
    public static final int LENGTH_SHORT;
    private static final int[] SNACKBAR_BUTTON_STYLE_ATTR;
    private final AccessibilityManager accessibilityManager;
    private BaseCallback callback;
    private boolean hasAction;

    static {
    }

    private Snackbar(ViewGroup viewGroup0, View view0, ContentViewCallback contentViewCallback0) {
    }

    @Override  // com.google.android.material.snackbar.BaseTransientBottomBar
    public void dismiss() {
    }

    private static ViewGroup findSuitableParent(View view0) {
    }

    @Override  // com.google.android.material.snackbar.BaseTransientBottomBar
    public int getDuration() {
    }

    protected static boolean hasSnackbarButtonStyleAttr(Context context0) {
    }

    @Override  // com.google.android.material.snackbar.BaseTransientBottomBar
    public boolean isShown() {
        return super.isShown();
    }

    public static Snackbar make(View view0, int v, int v1) {
    }

    public static Snackbar make(View view0, CharSequence charSequence0, int v) {
        ViewGroup viewGroup0 = Snackbar.findSuitableParent(view0);
        if(viewGroup0 != null) {
            SnackbarContentLayout snackbarContentLayout0 = (SnackbarContentLayout)LayoutInflater.from(viewGroup0.getContext()).inflate((Snackbar.hasSnackbarButtonStyleAttr(viewGroup0.getContext()) ? layout.mtrl_layout_snackbar_include : layout.design_layout_snackbar_include), viewGroup0, false);
            Snackbar snackbar0 = new Snackbar(viewGroup0, snackbarContentLayout0, snackbarContentLayout0);
            snackbar0.setText(charSequence0);
            snackbar0.setDuration(v);
            return snackbar0;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    public Snackbar setAction(int v, View.OnClickListener view$OnClickListener0) {
    }

    public Snackbar setAction(CharSequence charSequence0, View.OnClickListener view$OnClickListener0) {
        Button button0 = ((SnackbarContentLayout)this.view.getChildAt(0)).getActionView();
        if(!TextUtils.isEmpty(charSequence0) && view$OnClickListener0 != null) {
            this.hasAction = true;
            button0.setVisibility(0);
            button0.setText(charSequence0);
            button0.setOnClickListener(new View.OnClickListener(view$OnClickListener0) {
                final View.OnClickListener val$listener;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                    this.val$listener.onClick(view0);
                    Snackbar.this.dispatchDismiss(1);
                }
            });
            return this;
        }
        button0.setVisibility(8);
        button0.setOnClickListener(null);
        this.hasAction = false;
        return this;
    }

    public Snackbar setActionTextColor(int v) {
    }

    public Snackbar setActionTextColor(ColorStateList colorStateList0) {
    }

    @Deprecated
    public Snackbar setCallback(Callback snackbar$Callback0) {
        BaseCallback baseTransientBottomBar$BaseCallback0 = this.callback;
        if(baseTransientBottomBar$BaseCallback0 != null) {
            this.removeCallback(baseTransientBottomBar$BaseCallback0);
        }
        if(snackbar$Callback0 != null) {
            this.addCallback(snackbar$Callback0);
        }
        this.callback = snackbar$Callback0;
        return this;
    }

    public Snackbar setText(int v) {
    }

    public Snackbar setText(CharSequence charSequence0) {
    }

    @Override  // com.google.android.material.snackbar.BaseTransientBottomBar
    public void show() {
    }
}

