package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;

public class RcModeItemListView extends DividerLinearLayout {
    ImageView mActionImgView;
    ImageView mStickImgView;
    TextView mTextView;

    public RcModeItemListView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public RcModeItemListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RcModeItemListView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    public void setActionImgRes(int v) {
    }

    public void setActionImgVisibility(int v) {
    }

    public void setStickImgRes(int v) {
        this.mStickImgView.setImageResource(v);
    }

    public void setTextRes(int v) {
        this.mTextView.setText(v);
    }
}

