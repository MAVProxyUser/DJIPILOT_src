package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;

public abstract class ItemViewLoadingBtnText extends DividerLinearLayout implements View.OnClickListener {
    private static final String TAG;
    protected TextView cnZ;
    protected TextView coa;
    protected FrameLayout cob;
    private boolean coc;
    protected ImageView mIvLoading;
    protected TextView mTvTitle;
    protected View mView;

    public ItemViewLoadingBtnText(Context context0, AttributeSet attributeSet0) {
    }

    protected void SX() {
    }

    protected void SY() {
    }

    protected boolean SZ() {
        return this.coa != null && this.mIvLoading != null;
    }

    public boolean Ta() {
    }

    public void Tb() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    protected void aw(boolean z) {
        this.coc = z;
        this.cob.setVisibility((!z || !this.Ta() ? 8 : 0));
    }

    protected void iJ(int v) {
    }

    private void initView() {
    }

    protected void setContent(String s) {
        this.cnZ.setText(s);
    }
}

