package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

public class VideoCamsLayoutWidget extends FrameLayout {
    View mMainCamera;
    View mSecondaryCamera;

    public VideoCamsLayoutWidget(Context context0, AttributeSet attributeSet0) {
    }

    public VideoCamsLayoutWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void eO(boolean z) {
        int v = 0x7F080929;  // drawable:setting_ui_video_cameras_selected_bg
        this.mMainCamera.setBackgroundResource((z ? 0x7F080929 : 0x7F08092A));  // drawable:setting_ui_video_cameras_selected_bg
        View view0 = this.mSecondaryCamera;
        if(z) {
            v = 0x7F08092B;  // drawable:setting_ui_video_secondary_camera_normal_bg
        }
        view0.setBackgroundResource(v);
    }

    public void setSecCamVisibility(boolean z) {
    }
}

