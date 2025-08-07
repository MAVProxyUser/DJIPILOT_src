package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.styleable;

public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {
    private Button actionView;
    private int maxInlineActionWidth;
    private int maxWidth;
    private TextView messageView;

    public SnackbarContentLayout(Context context0) {
    }

    public SnackbarContentLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.SnackbarLayout);
        this.maxWidth = typedArray0.getDimensionPixelSize(styleable.SnackbarLayout_android_maxWidth, -1);
        this.maxInlineActionWidth = typedArray0.getDimensionPixelSize(styleable.SnackbarLayout_maxActionInlineWidth, -1);
        typedArray0.recycle();
    }

    @Override  // com.google.android.material.snackbar.ContentViewCallback
    public void animateContentIn(int v, int v1) {
        this.messageView.setAlpha(0.0f);
        this.messageView.animate().alpha(1.0f).setDuration(((long)v1)).setStartDelay(((long)v)).start();
        if(this.actionView.getVisibility() == 0) {
            this.actionView.setAlpha(0.0f);
            this.actionView.animate().alpha(1.0f).setDuration(((long)v1)).setStartDelay(((long)v)).start();
        }
    }

    @Override  // com.google.android.material.snackbar.ContentViewCallback
    public void animateContentOut(int v, int v1) {
    }

    public Button getActionView() {
    }

    public TextView getMessageView() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }

    private static void updateTopBottomPadding(View view0, int v, int v1) {
        if(ViewCompat.Illlllllllll(view0)) {
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, ViewCompat.Kkkkkkkkkkkkk(view0), v, ViewCompat.Kkkkkkkkkkkk(view0), v1);
            return;
        }
        view0.setPadding(view0.getPaddingLeft(), v, view0.getPaddingRight(), v1);
    }

    private boolean updateViewsWithinLayout(int v, int v1, int v2) {
    }
}

