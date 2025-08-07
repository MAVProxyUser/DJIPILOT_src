package com.dji.industry.pilot.flightbase.map.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.event.NullEvent;
import com.hwangjr.rxbus.RxBus;

public class PilotMapActionBar extends ConstraintLayout {
    private MapTypePopup dGZ;
    ImageView mCompassIcon;
    ImageButton mFlyZoneLayerBtn;
    BlockEventButton mMapTypeBtn;

    public PilotMapActionBar(Context context0) {
    }

    public PilotMapActionBar(Context context0, AttributeSet attributeSet0) {
    }

    public PilotMapActionBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ac(View view0) {
    }

    private void aie() {
    }

    private void initialize() {
    }

    public static void lambda$K6uPy5rWj4QgqbrhN1FIjUGCVs4(PilotMapActionBar pilotMapActionBar0, View view0) {
        pilotMapActionBar0.ac(view0);
    }

    public static void lambda$T5V5vmduK0TH_4ZZWDVIFzh66yk(int v) {
    }

    public static void lambda$VYMz3c6ng73fP4VfslRLcqihDro(PilotMapActionBar pilotMapActionBar0) {
    }

    private static void nq(int v) {
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_pilot_map_switch_type", Integer.valueOf(v));
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @OnClick({0x7F0A0450, 0x7F0A027C, 0x7F0A023C, 0x7F0A02C2})  // id:fly_zone_layer_btn
    void onButtonClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A023C: {  // id:center_btn
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_pilot_map_go_center", NullEvent.UM());
                return;
            }
            case 0x7F0A027C: {  // id:clear_trace_btn
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_pilot_map_clear_trace", NullEvent.UM());
                return;
            }
            case 0x7F0A02C2: {  // id:compass_lock_btn
                this.mCompassIcon.setSelected(((boolean)(1 ^ this.mCompassIcon.isSelected())));
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_pilot_map_rotate_gesture_enabled", Boolean.valueOf(this.mCompassIcon.isSelected()));
                if(this.mCompassIcon.isSelected()) {
                    this.mCompassIcon.setImageResource(0x7F080469);  // drawable:ic_map_osd_compass
                    return;
                }
                this.mCompassIcon.setImageResource(0x7F08046B);  // drawable:ic_map_osd_compass_locked
                return;
            }
            case 0x7F0A0450: {  // id:fly_zone_layer_btn
                int v = PreferencesUtil.getBoolean("pref_key_show_fly_zone_layer", true);
                PreferencesUtil.putBoolean("pref_key_show_fly_zone_layer", ((boolean)(v ^ 1)));
                this.mFlyZoneLayerBtn.setImageDrawable(AndUtil.jc((v == 0 ? 0x7F080639 : 0x7F080638)));  // drawable:mission_fly_zone_layer_active
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_show_zone_layer", Boolean.valueOf(((boolean)(v ^ 1))));
                ToastBox.dh(AndUtil.iY((v == 0 ? 0x7F1115EF : 0x7F1102E8)));  // string:open_fly_zone_layer "Displaying GEO Zones"
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onMapRotate(Float float0) {
    }
}

