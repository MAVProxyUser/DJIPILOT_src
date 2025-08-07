package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;

public class SelectBottomView extends CustomizedLayout {
    public interface OnSelectBottomViewClickListener {
        void onCollectClick();

        void onCopyClick();

        void onDeleteClick();

        void onExportClick();
    }

    private OnSelectBottomViewClickListener fzT;
    ImageButton mCollectionBtn;
    ImageButton mCopyBtn;
    ImageButton mDeleteBtn;
    ImageButton mExportBtn;

    public SelectBottomView(Context context0) {
    }

    public SelectBottomView(Context context0, AttributeSet attributeSet0) {
    }

    public SelectBottomView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public int getLayoutId() {
    }

    public void iE(boolean z) {
    }

    public void iF(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public void initialize() {
    }

    public void iz(boolean z) {
    }

    public void onCollectClick() {
    }

    @OnClick({0x7F0A02F1})  // id:copy_btn
    public void onCopyClick() {
        OnSelectBottomViewClickListener selectBottomView$OnSelectBottomViewClickListener0 = this.fzT;
        if(selectBottomView$OnSelectBottomViewClickListener0 != null) {
            selectBottomView$OnSelectBottomViewClickListener0.onCopyClick();
        }
    }

    public void onDeleteClick() {
    }

    public void onExportClick() {
    }

    public void setOnSelectBottomViewClickListener(OnSelectBottomViewClickListener selectBottomView$OnSelectBottomViewClickListener0) {
    }
}

