package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;

public class AttitudeDisplayWidget extends AttributeDisplayWidget implements KeyView {
    private final DJIKey dEv;
    private float eZY;
    private float erH;
    private final DJIKey fnI;
    private float fnZ;
    private final DJIKey foa;
    AttitudeDashBoard mAttitudeDashBoard;
    TextView mTvAslText;
    TextView mTvAslValue;
    TextView mTvVsText;
    TextView mTvVsValue;

    public AttitudeDisplayWidget(Context context0) {
        this(context0, null);
    }

    public AttitudeDisplayWidget(Context context0, AttributeSet attributeSet0) {
    }

    public AttitudeDisplayWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dEv = FlightControllerKey.create("VelocityZ");
        this.fnI = FlightControllerKey.create("Altitude");
        this.foa = FlightControllerKey.createRTKKey("RTKFusionTakeOffAltitude");
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected void bji() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected void bjj() {
        this.bjl();
        this.bjk();
    }

    private void bjk() {
    }

    private void bjl() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget
    protected ScrollableAttributeDashBoard getDashBoard() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.AttributeDisplayWidget, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

