package com.dji.industry.pandora.uikit.topaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;

public abstract class TopSheetView extends ConstraintLayout {
    public interface OnHiddenListener {
        void onHidden(TopSheetView arg1);
    }

    public interface OnShownListener {
        void onShown(TopSheetView arg1);
    }

    private static final int aOG;
    private Transition aOY;
    private View cnd;
    private ConstraintSet cne;
    private ConstraintSet cnf;
    private boolean cng;
    private OnHiddenListener cnh;
    private OnShownListener cni;
    private ViewGroup mContainer;

    public TopSheetView(Context context0) {
    }

    public TopSheetView(Context context0, AttributeSet attributeSet0) {
    }

    public TopSheetView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void F(View view0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context arg1, ViewGroup arg2);

    public OnHiddenListener getOnHideListener() {
    }

    public OnShownListener getOnShowListener() {
    }

    public void hide() {
    }

    public boolean isShowing() {
    }

    public static void lambda$vmGqm7_9u-ONjhUZf8EJB9hZzGA(TopSheetView topSheetView0, View view0) {
    }

    private void setModal(boolean z) {
    }

    public void setOnHideListener(OnHiddenListener topSheetView$OnHiddenListener0) {
    }

    public void setOnShowListener(OnShownListener topSheetView$OnShownListener0) {
    }

    public void show() {
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.aOY);
        this.cnd.animate().alpha(1.0f).setDuration(0xFAL).start();
        this.cne.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.cng = true;
        this.setModal(true);
        OnShownListener topSheetView$OnShownListener0 = this.cni;
        if(topSheetView$OnShownListener0 != null) {
            topSheetView$OnShownListener0.onShown(this);
        }
    }
}

