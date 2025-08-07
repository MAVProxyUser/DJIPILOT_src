package com.dji.industry.pilot.upgrade.check.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import java.util.List;

public class UpgradeSyncTab extends RadioGroup implements RadioGroup.OnCheckedChangeListener {
    public interface OnTabSelectedListener {
        void onTabSelected(int arg1);
    }

    private static final String TAG;
    private OnTabSelectedListener gtw;

    public UpgradeSyncTab(Context context0) {
    }

    public UpgradeSyncTab(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.init();
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Context context0) {
    }

    private void init() {
    }

    @Override  // android.widget.RadioGroup$OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup0, int v) {
    }

    public void setCheckable(boolean z) {
    }

    public void setOnTabSelectedListener(OnTabSelectedListener upgradeSyncTab$OnTabSelectedListener0) {
        this.gtw = upgradeSyncTab$OnTabSelectedListener0;
    }

    public void wj(int v) {
    }
}

