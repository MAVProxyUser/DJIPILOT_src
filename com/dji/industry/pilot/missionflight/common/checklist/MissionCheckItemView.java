package com.dji.industry.pilot.missionflight.common.checklist;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.R.styleable;

public class MissionCheckItemView extends LinearLayout {
    public interface MissionCheckItemListener {
        void onButtonClick();
    }

    private MissionCheckItemListener fvP;
    Button mBtn;
    TextView mContentTv;
    TextView mTitleTv;

    public MissionCheckItemView(Context context0) {
        this(context0, null);
    }

    public MissionCheckItemView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionCheckItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MissionCheckItemView(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v);
    }

    public void Kkkkkkkkkkkk(String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        LayoutInflater.from(context0).inflate(0x7F0D01DE, this, true);  // layout:mission_check_recycler_item_view
        ButterKnife.bind(this);
        TypedArray typedArray0 = context0.getTheme().obtainStyledAttributes(attributeSet0, styleable.MissionCheckItemView, v, 0);
        if(typedArray0.hasValue(3)) {
            this.mTitleTv.setText(typedArray0.getString(3));
        }
        if(typedArray0.hasValue(0)) {
            this.mContentTv.setText(typedArray0.getString(0));
        }
        if(typedArray0.hasValue(2)) {
            Drawable drawable0 = typedArray0.getDrawable(2);
            if(drawable0 != null) {
                drawable0.setBounds(0, 0, 0, 0);
            }
            this.mContentTv.setCompoundDrawables(drawable0, null, null, null);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, Drawable drawable0) {
    }

    public void iv(boolean z) {
    }

    void onButtonClick() {
    }

    public void setContent(Drawable drawable0) {
    }

    public void setContent(String s) {
    }

    public void setMissionCheckItemListener(MissionCheckItemListener missionCheckItemView$MissionCheckItemListener0) {
        this.fvP = missionCheckItemView$MissionCheckItemListener0;
    }

    public void setTitle(String s) {
    }
}

