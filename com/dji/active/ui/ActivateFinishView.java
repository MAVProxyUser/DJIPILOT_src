package com.dji.active.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;

public class ActivateFinishView extends ActivateBaseView implements View.OnClickListener {
    IActiveInject inject;

    public ActivateFinishView(Context context0) {
    }

    public ActivateFinishView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateFinishView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FI() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FJ() {
    }

    private void IJ() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        this.inject = ActiveInjectManager.getInstance.getActiveInject();
        this.initView();
    }
}

