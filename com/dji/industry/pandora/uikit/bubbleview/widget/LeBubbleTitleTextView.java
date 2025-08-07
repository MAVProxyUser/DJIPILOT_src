package com.dji.industry.pandora.uikit.bubbleview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class LeBubbleTitleTextView extends LeBubbleView implements Runnable {
    private ImageView cfg;
    private TextView cfh;
    private TextView cfi;
    private String cfj;

    public LeBubbleTitleTextView(Context context0) {
    }

    public LeBubbleTitleTextView(Context context0, AttributeSet attributeSet0) {
    }

    public LeBubbleTitleTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Qw() {
    }

    private void Qx() {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    protected void Uuuuuuu(int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v, int v1, float f1, String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v, TypedArray typedArray0) {
    }

    private void fB(int v) {
    }

    private void fC(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    public String getBubbleText() {
        return this.cfi.getText().toString();
    }

    public View getCancelImage() {
        return this.cfg;
    }

    @Override  // com.dji.industry.pandora.uikit.bubbleview.widget.LeBubbleView
    public void setBubbleText(String s) {
    }

    public void setCancelImageOnClickListener(View.OnClickListener view$OnClickListener0) {
    }
}

