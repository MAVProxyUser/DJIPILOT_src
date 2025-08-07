package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.PopupWindow;

public class DjiPopupWindow {
    public interface OnViewListener {
        void SU();

        void SV();
    }

    private View cnQ;
    private boolean cnR;
    private final Rect nx;
    private View pA;
    private PopupWindow pK;

    public DjiPopupWindow(Context context0) {
        this.nx = new Rect();
        this.cnR = false;
        this.pK = new PopupWindow(context0);
        this.pK.setInputMethodMode(1);
    }

    public static int Illlllllllllllllll(Context context0) {
    }

    public void Kkkkkkkkk(Drawable drawable0) {
    }

    public static int OO00000000(Context context0) {
        return context0.getResources().getDisplayMetrics().widthPixels;
    }

    boolean Wwwwwwwwwwwwwwwww(View view0) {
    }

    static PopupWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiPopupWindow djiPopupWindow0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiPopupWindow djiPopupWindow0) {
    }

    private static int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, View view1, boolean z) {
        int[] arr_v = new int[2];
        int[] arr_v1 = new int[2];
        view0.getLocationOnScreen(arr_v1);
        int v = view0.getHeight();
        int v1 = DjiPopupWindow.Illlllllllllllllll(view0.getContext());
        int v2 = DjiPopupWindow.OO00000000(view0.getContext());
        view1.measure(0, 0);
        int v3 = view1.getMeasuredHeight();
        int v4 = view1.getMeasuredWidth();
        if(v1 - arr_v1[1] - v < v3) {
            arr_v[0] = v2 - v4;
            arr_v[1] = arr_v1[1] - v3 + v;
        }
        else {
            arr_v[0] = v2 - v4;
            arr_v[1] = arr_v1[1];
        }
        if(z) {
            int[] arr_v2 = new int[2];
            view0.getLocationOnScreen(arr_v2);
            arr_v[0] = arr_v2[0];
        }
        return arr_v;
    }

    public void av(boolean z) {
    }

    public void dismiss() {
    }

    public View getAnchorView() {
    }

    public void setAnchorView(View view0) {
        this.pA = view0;
    }

    public void setContentView(View view0) {
    }

    public void setWidth(int v) {
    }

    public void show() {

        class com.dji.industry.pandora.uikit.widget.DjiPopupWindow.1 implements ViewTreeObserver.OnGlobalLayoutListener {
            final DjiPopupWindow cnS;

            com.dji.industry.pandora.uikit.widget.DjiPopupWindow.1(DjiPopupWindow djiPopupWindow0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }


        class com.dji.industry.pandora.uikit.widget.DjiPopupWindow.2 implements PopupWindow.OnDismissListener {
            final DjiPopupWindow cnS;
            final ViewTreeObserver.OnGlobalLayoutListener nA;

            com.dji.industry.pandora.uikit.widget.DjiPopupWindow.2(DjiPopupWindow djiPopupWindow0, ViewTreeObserver.OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener0) {
            }

            @Override  // android.widget.PopupWindow$OnDismissListener
            public void onDismiss() {
            }
        }

    }
}

