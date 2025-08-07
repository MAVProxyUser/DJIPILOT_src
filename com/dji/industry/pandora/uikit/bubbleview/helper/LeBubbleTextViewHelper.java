package com.dji.industry.pandora.uikit.bubbleview.helper;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleTextView;
import com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;

public class LeBubbleTextViewHelper {
    private LeBubbleView cfa;
    private PopupWindow cfb;
    private int cfc;
    private int cfd;
    private View pR;

    public LeBubbleTextViewHelper() {
    }

    public LeBubbleTextViewHelper(LeBubbleView leBubbleView0) {
    }

    public void Kkkkkkkkkkkkkkkk(View view0, int v) {
        this.cfa = (LeBubbleView)LayoutInflater.from(view0.getContext()).inflate(v, null);
        this.pR = view0;
        this.cfb = new BasePopupWindow(this.cfa, -2, -2, true);
        this.cfb.setFocusable(false);
        this.cfb.setBackgroundDrawable(new ColorDrawable(0));
        this.cfa.measure(0, 0);
        this.cfc = this.cfa.getMeasuredWidth();
        this.cfd = this.cfa.getMeasuredHeight();
    }

    public PopupWindow Qs() {
    }

    public void Qt() {
    }

    public LeBubbleTextView Qu() {
    }

    public LeBubbleView Qv() {
    }

    public void Wwwwwwwwwwwwwwwww(View view0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    public void setBubbleText(String s) {
    }

    public void show() {
    }

    public void w(View view0) {
        this.pR = view0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(0, 0);
    }

    public void x(View view0) {
        this.pR = view0;
    }

    class com.dji.industry.pandora.uikit.bubbleview.helper.LeBubbleTextViewHelper.1 {
        static final int[] cfe;

        static {
        }
    }

}

