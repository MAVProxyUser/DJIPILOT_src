package com.dji.industry.pandora.uikit.dialog;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import android.widget.PopupWindow;

public class BasePopupWindow extends PopupWindow {
    private static final float cgf;
    private boolean cgg;
    private boolean cgh;
    private Drawable cgi;
    private boolean fG;
    protected Context mContext;

    public BasePopupWindow(int v, int v1) {
    }

    public BasePopupWindow(Context context0) {
        super(context0);
        this.cgg = true;
        this.mContext = context0;
        this.initialize();
    }

    public BasePopupWindow(Context context0, AttributeSet attributeSet0) {
    }

    public BasePopupWindow(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BasePopupWindow(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public BasePopupWindow(View view0) {
    }

    public BasePopupWindow(View view0, int v, int v1) {
    }

    public BasePopupWindow(View view0, int v, int v1, boolean z) {
    }

    protected void QI() {
        if((this.cgg) && !this.isShowing()) {
            this.fG = this.isFocusable();
            this.setFocusable(false);
            this.update();
        }
    }

    protected void QJ() {
    }

    private ValueAnimator QK() {

        class com.dji.industry.pandora.uikit.dialog.BasePopupWindow.1 implements ValueAnimator.AnimatorUpdateListener {
            final BasePopupWindow cgj;

            com.dji.industry.pandora.uikit.dialog.BasePopupWindow.1(BasePopupWindow basePopupWindow0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    private ValueAnimator QL() {

        class com.dji.industry.pandora.uikit.dialog.BasePopupWindow.2 implements ValueAnimator.AnimatorUpdateListener {
            final BasePopupWindow cgj;

            com.dji.industry.pandora.uikit.dialog.BasePopupWindow.2(BasePopupWindow basePopupWindow0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    public void Y(boolean z) {
    }

    @Override  // android.widget.PopupWindow
    public void dismiss() {
    }

    public Context getContext() {
    }

    private void initialize() {
    }

    public boolean isAnimated() {
        return this.cgh;
    }

    public boolean isFullScreen() {
    }

    @Override  // android.widget.PopupWindow
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.PopupWindow
    public void setContentView(View view0) {
    }

    public void setFullScreen(boolean z) {
    }

    @Override  // android.widget.PopupWindow
    public void setOutsideTouchable(boolean z) {
    }

    public void setWindowBackgroundAlpha(float f) {
    }

    @Override  // android.widget.PopupWindow
    public void showAsDropDown(View view0) {
    }

    @Override  // android.widget.PopupWindow
    public void showAsDropDown(View view0, int v, int v1) {
        this.QI();
        super.showAsDropDown(view0, v, v1);
        this.QJ();
        if(this.cgh) {
            this.setWindowBackgroundAlpha(0.6f);
        }
    }

    @Override  // android.widget.PopupWindow
    public void showAsDropDown(View view0, int v, int v1, int v2) {
    }

    @Override  // android.widget.PopupWindow
    public void showAtLocation(View view0, int v, int v1, int v2) {
    }

    private void z(View view0) {

        class com.dji.industry.pandora.uikit.dialog.BasePopupWindow.3 implements View.OnKeyListener {
            final BasePopupWindow cgj;

            com.dji.industry.pandora.uikit.dialog.BasePopupWindow.3() {
                BasePopupWindow.this = basePopupWindow0;
                super();
            }

            @Override  // android.view.View$OnKeyListener
            public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
            }
        }

    }
}

