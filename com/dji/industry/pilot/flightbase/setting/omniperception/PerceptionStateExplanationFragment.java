package com.dji.industry.pilot.flightbase.setting.omniperception;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;

public class PerceptionStateExplanationFragment extends MenuFragment implements KeyView {
    private boolean drZ;
    private KeyPresenter drg;
    private final DJIKey dsi;
    TextView mDescription;
    ImageView mImageView;
    View mRadarTips;

    private void aHF() {
        if(this.drZ) {
            this.mImageView.setImageResource(0x7F0806CD);  // drawable:percaption_state_radar
            this.mDescription.setText(0x7F11190C);  // string:setting_menu_perception_icon_radar_description "1. This icon displays the 
                                                    // working status of the omnidirectional Obstacle Avoidance system. Green indicates 
                                                    // normal status. Red indicates an error or the system is disabled. Watch out for obstacles 
                                                    // in the direction where the icon displays red\n2. R (short for Radar) means the CSM 
                                                    // radar is connected. Green indicates normal status. Red indicates a radar error or 
                                                    // the system is disabled"
            this.mRadarTips.setVisibility(0);
            return;
        }
        this.mImageView.setImageResource(0x7F0806DE);  // drawable:perception_state_visual
        this.mDescription.setText(0x7F111907);  // string:setting_menu_perception_icon_description "This icon displays the working 
                                                // status of the omnidirectional Obstacle Avoidance system. Green indicates normal 
                                                // status. Red indicates an error or the system is disabled. Watch out for obstacles 
                                                // in the direction where the icon displays red"
        this.mRadarTips.setVisibility(4);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

