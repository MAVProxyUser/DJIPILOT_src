package com.dji.active.ui;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.active.ActivateStatusListener;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;

public class ActivateStatementView extends ConstraintLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, ActivateStatusListener {
    private MainTopViewControl bJH;
    private ToggleButton bMd;
    private TextView bMe;
    private ToggleButton bMf;
    private Button bMg;
    private IActiveInject inject;
    private TextView mTvContent;
    private TextView mTvTitle;

    public ActivateStatementView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FF() {
        return true;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FG() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FH() {
        return false;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FI() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FJ() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FK() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FL() {
    }

    private void IN() {
    }

    private void IW() {
    }

    public ProductType getProductType() {
        return DJIProductManager.getInstance().dpo();
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.inject = ActiveInjectManager.getInstance.getActiveInject();
        this.initView();
        this.IN();
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void setMainTopViewControl(MainTopViewControl mainTopViewControl0) {
    }
}

