package com.dji.industry.pilot.manualflight.livevideo;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import butterknife.internal.Utils;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel_ViewBinding;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton;
import com.dji.industry.pilot.tracking.TrackingObjectARView;

public class LiveVideoFPVPanel_ViewBinding extends BaseLiveVideoPanel_ViewBinding {
    private LiveVideoFPVPanel faa;

    public LiveVideoFPVPanel_ViewBinding(LiveVideoFPVPanel liveVideoFPVPanel0) {
    }

    public LiveVideoFPVPanel_ViewBinding(LiveVideoFPVPanel liveVideoFPVPanel0, View view0) {
        super(liveVideoFPVPanel0, view0);
        this.faa = liveVideoFPVPanel0;
        liveVideoFPVPanel0.mLivevideoPanelLayout = (RelativeLayout)Utils.findRequiredViewAsType(view0, 0x7F0A072E, "field \'mLivevideoPanelLayout\'", RelativeLayout.class);  // id:livevideo_panel_layout
        liveVideoFPVPanel0.mControlFlightIV = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A047F, "field \'mControlFlightIV\'", ImageView.class);  // id:fpv_panel_multi_rc_control_flight
        liveVideoFPVPanel0.mNavigationLEDButton = (NavigationLEDButton)Utils.findRequiredViewAsType(view0, 0x7F0A06E9, "field \'mNavigationLEDButton\'", NavigationLEDButton.class);  // id:liveVideo_widget_navigation_led_fpv
        liveVideoFPVPanel0.mTrackingObjectARView = (TrackingObjectARView)Utils.findRequiredViewAsType(view0, 0x7F0A04A4, "field \'mTrackingObjectARView\'", TrackingObjectARView.class);  // id:fpv_tracking_fpv_view
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel_ViewBinding
    public void unbind() {
    }
}

