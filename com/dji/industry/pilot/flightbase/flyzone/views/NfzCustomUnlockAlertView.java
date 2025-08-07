package com.dji.industry.pilot.flightbase.flyzone.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.keysdk.DJIKey;
import java.util.List;

public class NfzCustomUnlockAlertView extends NfzAlertView implements KeyView {
    private CustomUnlockZone dAX;
    private DJIKey dAY;
    private KeyPresenter drg;
    private String mSn;

    public NfzCustomUnlockAlertView(Context context0) {
    }

    public NfzCustomUnlockAlertView(Context context0, AttributeSet attributeSet0) {
    }

    public NfzCustomUnlockAlertView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public NfzCustomUnlockAlertView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private String getAlertMessage() {
    }

    public CustomUnlockZone getCustomUnlockZone() {
    }

    @Override  // com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView
    protected void init(Context context0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView
    protected void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.onDetachedFromWindow();
    }

    public void setCustomUnlockZone(CustomUnlockZone customUnlockZone0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView
    public void setFlyZoneInformationList(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView
    public void setViewType(Type nfzAlertView$Type0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.flyzone.views.NfzCustomUnlockAlertView.1 {
        static final int[] dAN;

        static {
        }
    }

}

