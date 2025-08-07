package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;

public class ListItemView extends DividerRelativeLayout {
    private View bOP;
    private ImageView cod;
    private ImageView coe;
    private TextView mTipsTv;
    private TextView mTitleTv;

    public ListItemView(Context context0) {
        this(context0, null);
    }

    public ListItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ListItemView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        this.mTitleTv.setSelected(z);
        this.mTitleTv.setSelected(z);
        this.cod.setSelected(z);
        this.coe.setSelected(z);
    }

    public void setTips(String s) {
    }

    public void setTipsText(String s) {
    }

    public void setTitle(String s) {
    }

    public void setTitleText(String s) {
    }
}

