package com.dji.industry.pilot.flightbase.checklist.leds;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;

public class LEDsHideModeWidget_ViewBinding implements Unbinder {
    private LEDsHideModeWidget dvH;

    public LEDsHideModeWidget_ViewBinding(LEDsHideModeWidget lEDsHideModeWidget0) {
    }

    public LEDsHideModeWidget_ViewBinding(LEDsHideModeWidget lEDsHideModeWidget0, View view0) {
        this.dvH = lEDsHideModeWidget0;
        lEDsHideModeWidget0.mLEDsHideMode = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0260, "field \'mLEDsHideMode\'", SwitcherCell.class);  // id:checklist_leds_hide_sc
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        LEDsHideModeWidget lEDsHideModeWidget0 = this.dvH;
        if(lEDsHideModeWidget0 != null) {
            this.dvH = null;
            lEDsHideModeWidget0.mLEDsHideMode = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

