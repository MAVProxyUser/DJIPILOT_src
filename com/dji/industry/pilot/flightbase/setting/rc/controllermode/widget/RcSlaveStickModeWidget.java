package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.ButterKnife;
import com.dji.industry.pilot.R.styleable;

public class RcSlaveStickModeWidget extends ConstraintLayout {
    private final Drawable ens;
    ImageView mIvModeLeft;
    ImageView mIvModeRight;
    TextView mTvModeLeftDesc;
    TextView mTvModeName;
    TextView mTvModeRightDesc;

    public RcSlaveStickModeWidget(Context context0) {
    }

    public RcSlaveStickModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RcSlaveStickModeWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        RcSlaveStickModeWidget.inflate(context0, 0x7F0D0370, this);  // layout:view_rc_slave_stick_mode
        ButterKnife.bind(this);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.RcSlaveStickModeWidget);
        String s = typedArray0.getString(0);
        this.mTvModeName.setText(s);
        String s1 = typedArray0.getString(1);
        this.mTvModeLeftDesc.setText(s1);
        String s2 = typedArray0.getString(3);
        this.mTvModeRightDesc.setText(s2);
        Drawable drawable0 = typedArray0.getDrawable(2);
        if(drawable0 != null) {
            this.mIvModeLeft.setImageDrawable(drawable0);
        }
        Drawable drawable1 = typedArray0.getDrawable(4);
        if(drawable1 != null) {
            this.mIvModeRight.setImageDrawable(drawable1);
        }
        this.ens = context0.getResources().getDrawable(0x7F080514);  // drawable:ic_tick
        typedArray0.recycle();
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
    }
}

