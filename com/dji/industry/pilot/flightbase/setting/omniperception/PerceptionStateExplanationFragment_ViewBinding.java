package com.dji.industry.pilot.flightbase.setting.omniperception;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class PerceptionStateExplanationFragment_ViewBinding implements Unbinder {
    private PerceptionStateExplanationFragment edU;

    public PerceptionStateExplanationFragment_ViewBinding(PerceptionStateExplanationFragment perceptionStateExplanationFragment0, View view0) {
        this.edU = perceptionStateExplanationFragment0;
        perceptionStateExplanationFragment0.mDescription = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0A05, "field \'mDescription\'", TextView.class);  // id:perception_state_description
        perceptionStateExplanationFragment0.mRadarTips = Utils.findRequiredView(view0, 0x7F0A0A0B, "field \'mRadarTips\'");  // id:perception_state_radar_tips
        perceptionStateExplanationFragment0.mImageView = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0A08, "field \'mImageView\'", ImageView.class);  // id:perception_state_image
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

