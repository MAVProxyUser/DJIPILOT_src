package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;

public class WaypointSwitchView extends DividerLinearLayout {
    public interface SwitchPointViewListener {
        void bwD();

        void bwE();
    }

    private SwitchPointViewListener fZx;
    ImageView mNextBtn;
    ImageView mPreviousBtn;
    TextView mTitle;

    public WaypointSwitchView(Context context0) {
    }

    public WaypointSwitchView(Context context0, AttributeSet attributeSet0) {
    }

    public WaypointSwitchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public WaypointSwitchView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void gI(String s) {
    }

    private void initialize(Context context0) {
    }

    public void kc(boolean z) {
        this.mPreviousBtn.setEnabled(z);
    }

    public void kd(boolean z) {
    }

    @OnClick({0x7F0A08F2})  // id:next_point_btn
    void onNextImgClicked() {
        SwitchPointViewListener waypointSwitchView$SwitchPointViewListener0 = this.fZx;
        if(waypointSwitchView$SwitchPointViewListener0 != null) {
            waypointSwitchView$SwitchPointViewListener0.bwE();
        }
    }

    @OnClick({0x7F0A0AAC})  // id:previous_point_btn
    void onPreviousImgClicked() {
        SwitchPointViewListener waypointSwitchView$SwitchPointViewListener0 = this.fZx;
        if(waypointSwitchView$SwitchPointViewListener0 != null) {
            waypointSwitchView$SwitchPointViewListener0.bwD();
        }
    }

    public void setSwitchPointViewListener(SwitchPointViewListener waypointSwitchView$SwitchPointViewListener0) {
    }
}

