package com.dji.industry.pilot.flightbase.checklist.flightmode;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.keysdk.DJIKey;

public class FlightModeWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey duE;
    private DJIKey duF;
    private String duG;
    private boolean duH;

    public FlightModeWidget(Context context0) {
        this(context0, null);
    }

    public FlightModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FlightModeWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    private void asD() {
    }

    private void asJ() {
    }

    private void init() {
    }

    private void initView() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

