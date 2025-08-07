package com.dji.industry.pilot.speaker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;

public class TopTipsView extends ConstraintLayout {
    TextView mContentTv;
    ImageView mIconIv;

    public TopTipsView(Context context0) {
    }

    public TopTipsView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TopTipsView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(0x7F0D0380, this, true);  // layout:view_top_tips
        ButterKnife.bind(this);
    }

    public void setContent(int v) {
    }

    public void setContent(String s) {
    }

    public void setIconRes(int v) {
    }
}

