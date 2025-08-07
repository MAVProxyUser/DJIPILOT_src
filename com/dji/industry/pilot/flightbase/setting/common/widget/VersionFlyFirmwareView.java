package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.event.UpgradeEvent;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.keysdk.DJIKey;

public class VersionFlyFirmwareView extends MultiRcItemViewLoadingBtnText implements KeyView {
    private final String TAG;
    private static final int dSQ;
    private static final int dSR;
    private boolean dSS;
    private DJIKey dST;
    private KeyPresenter dtQ;
    private DJIKey duy;
    private int mState;

    public VersionFlyFirmwareView(Context context0, AttributeSet attributeSet0) {
    }

    private void aDi() {
    }

    private boolean aDj() {
    }

    private void hx(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        if((droneEvent0.isConnected()) && droneEvent0.getType() == 1) {
            this.aw(true);
        }
        if(droneEvent0.getType() == 1 && !droneEvent0.isConnected()) {
            this.aw(false);
        }
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventUpgradeNotify(UpgradeEvent upgradeEvent0) {
        if(com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView.1.dSU[upgradeEvent0.ordinal()] == 1) {
            this.aDi();
        }
    }

    private void setFailState(String s) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dST)) {
            this.hx(String.valueOf(object0));
            return;
        }
        if(dJIKey0.equals(this.duy)) {
            this.setVisibility((ProductTypeUtils.bOO() ? 8 : 0));
        }
    }

    class com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView.1 {
        static final int[] dSU;

        static {
            com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView.1.dSU = new int[UpgradeEvent.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView.1.dSU[UpgradeEvent.CollectComplete.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

