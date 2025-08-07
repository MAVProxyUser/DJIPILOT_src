package com.wx.wheelview.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

public class WheelItem extends FrameLayout {
    private ImageView iMc;
    private TextView iMd;

    public WheelItem(Context context0) {
        super(context0);
        this.init();
    }

    public WheelItem(Context context0, AttributeSet attributeSet0) {
    }

    public WheelItem(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void init() {
    }

    public void setImage(int v) {
    }

    public void setText(CharSequence charSequence0) {
        this.iMd.setText(charSequence0);
    }
}

