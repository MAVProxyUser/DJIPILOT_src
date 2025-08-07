package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJICareModel;
import dji.publics.DJIUI.DJILinearLayout;

public class DjicareBannerView extends DJILinearLayout implements View.OnClickListener {
    private DJICareModel bKs;
    IActiveInject inject;
    TextView mTextView;

    public DjicareBannerView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.inject = ActiveInjectManager.getInstance.getActiveInject();
        this.initView();
    }

    private void initView() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

