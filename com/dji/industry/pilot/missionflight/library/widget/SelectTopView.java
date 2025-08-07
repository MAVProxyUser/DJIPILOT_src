package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;

public class SelectTopView extends CustomizedLayout {
    public interface OnSelectTopViewClickListener {
        void onDoneClick();
    }

    private OnSelectTopViewClickListener fAb;
    TextView mDoneBtn;
    TextView mTitleTipsIv;

    public SelectTopView(Context context0) {
    }

    public SelectTopView(Context context0, AttributeSet attributeSet0) {
    }

    public SelectTopView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public void initialize() {
    }

    public void mH(int v) {
    }

    @OnClick({0x7F0A0369})  // id:done_btn
    public void onDoneClick() {
        OnSelectTopViewClickListener selectTopView$OnSelectTopViewClickListener0 = this.fAb;
        if(selectTopView$OnSelectTopViewClickListener0 != null) {
            selectTopView$OnSelectTopViewClickListener0.onDoneClick();
        }
    }

    public void setOnSelectTopViewClickListener(OnSelectTopViewClickListener selectTopView$OnSelectTopViewClickListener0) {
        this.fAb = selectTopView$OnSelectTopViewClickListener0;
    }
}

