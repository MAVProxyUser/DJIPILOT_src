package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnHoverListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewConfigurationCompat;

class TooltipCompatHandler implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {
    private static final String TAG;
    private final CharSequence ha;
    private final View pR;
    private static final long tZ;
    private static final long ua;
    private static final long ub;
    private final int uc;
    private final Runnable ud;
    private final Runnable ue;
    private int uf;
    private int ug;
    private TooltipPopup uh;
    private boolean ui;
    private static TooltipCompatHandler uj;
    private static TooltipCompatHandler uk;

    private TooltipCompatHandler(View view0, CharSequence charSequence0) {
        this.ud = new Runnable() {
            final TooltipCompatHandler ul;

            @Override
            public void run() {
            }
        };
        this.ue = new Runnable() {
            final TooltipCompatHandler ul;

            @Override
            public void run() {
            }
        };
        this.pR = view0;
        this.ha = charSequence0;
        this.uc = ViewConfigurationCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewConfiguration.get(this.pR.getContext()));
        this.aD();
        this.pR.setOnLongClickListener(this);
        this.pR.setOnHoverListener(this);
    }

    void Kkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, CharSequence charSequence0) {
        if(TooltipCompatHandler.uj != null && TooltipCompatHandler.uj.pR == view0) {
            TooltipCompatHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        }
        if(TextUtils.isEmpty(charSequence0)) {
            TooltipCompatHandler tooltipCompatHandler0 = TooltipCompatHandler.uk;
            if(tooltipCompatHandler0 != null && tooltipCompatHandler0.pR == view0) {
                tooltipCompatHandler0.hide();
            }
            view0.setOnLongClickListener(null);
            view0.setLongClickable(false);
            view0.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view0, charSequence0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TooltipCompatHandler tooltipCompatHandler0) {
    }

    private void aB() {
    }

    private void aC() {
    }

    private void aD() {
    }

    void hide() {
    }

    @Override  // android.view.View$OnHoverListener
    public boolean onHover(View view0, MotionEvent motionEvent0) {
        if(this.uh != null && (this.ui)) {
            return false;
        }
        AccessibilityManager accessibilityManager0 = (AccessibilityManager)this.pR.getContext().getSystemService("accessibility");
        if((accessibilityManager0.isEnabled()) && (accessibilityManager0.isTouchExplorationEnabled())) {
            return false;
        }
        switch(motionEvent0.getAction()) {
            case 7: {
                if((this.pR.isEnabled()) && this.uh == null && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(motionEvent0))) {
                    TooltipCompatHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
                return false;
            }
            case 10: {
                this.aD();
                this.hide();
                return false;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // android.view.View$OnLongClickListener
    public boolean onLongClick(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
    }
}

