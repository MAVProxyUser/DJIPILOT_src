package com.dji.industry.pilot.diagnostic.hms.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import io.reactivex.Observable;

public class HmsHdModuleStatusView extends AbstractHmsSignalModuleStatusView {
    @interface HdType {
    }

    AircraftRepository dev;
    private static final int dfv;
    private static final int dfw;
    private int dfx;
    private int dfy;
    AirLinkRepository dfz;

    public HmsHdModuleStatusView(Context context0) {
    }

    public HmsHdModuleStatusView(Context context0, AttributeSet attributeSet0) {
    }

    public HmsHdModuleStatusView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllllllllllll(Integer integer0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected Observable alS() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alT() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected View alV() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsSignalModuleStatusView
    protected void ame() {
        super.ame();
        if(this.deS != null) {
            ((SignalView)this.deS).setText(this.lG(this.dfx));
        }
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsSignalModuleStatusView
    protected int getCurrentSignalLevel() {
    }

    private int lG(int v) {
    }

    public static void lambda$4iVETA_qET4dL43FijoxWJz8oNQ(HmsHdModuleStatusView hmsHdModuleStatusView0, Integer integer0) {
    }

    public static void lambda$h5TVYzbDR0j0Xw9Th9zrEuWRA2Y(HmsHdModuleStatusView hmsHdModuleStatusView0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView
    protected void onConnected() {
    }
}

