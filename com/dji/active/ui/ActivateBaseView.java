package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.active.ActivateStatusListener;
import com.dji.active.model.DJIActivateIndustryType;

public abstract class ActivateBaseView extends LinearLayout implements ActivateStatusListener {
    public MainTopViewControl bJH;
    protected static DJIActivateIndustryType bJI;
    protected static String bJJ;
    public Handler mHandler;

    static {
    }

    public ActivateBaseView(Context context0) {
    }

    public ActivateBaseView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateBaseView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FF() {
        this.Ik();
        return true;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FG() {
        return false;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FH() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FI() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FJ() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FK() {
        return true;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FL() {
    }

    public void Ik() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void setMainTopViewControl(MainTopViewControl mainTopViewControl0) {
        this.bJH = mainTopViewControl0;
    }
}

