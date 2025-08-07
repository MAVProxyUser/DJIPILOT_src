package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.view.LayoutInflater;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pandora.utils.AndUtil;

public class MappingElevationHintPopup extends BasePopupWindow {
    public MappingElevationHintPopup(Context context0) {
        super(context0);
        this.setBackgroundDrawable(AndUtil.jc(0x7F080AA7));  // drawable:white_round_bg
        this.setContentView(LayoutInflater.from(context0).inflate(0x7F0D0354, null));  // layout:view_mapping_elevation_opti_hint
    }
}

