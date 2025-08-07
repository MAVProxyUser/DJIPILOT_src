package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.UnitUtils;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;

public class SpeedDashBoard extends ScrollableAttributeDashBoard implements KeyView {
    private final DJIKey dEu;
    private final DJIKey dEw;
    private final KeyPresenter dtQ;
    private float eZW;
    private float eZX;
    private float mSpeed;

    public SpeedDashBoard(Context context0) {
    }

    public SpeedDashBoard(Context context0, AttributeSet attributeSet0) {
    }

    public SpeedDashBoard(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dEu = FlightControllerKey.create("VelocityX");
        this.dEw = FlightControllerKey.create("VelocityY");
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected float Mmmmm(float f) {
        return UnitUtils.aj(f);
    }

    private float bjn() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected String getAttributeUnit() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected String getCurrentValueDisplayFormat() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.ScrollableAttributeDashBoard
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dtQ.onStop();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

