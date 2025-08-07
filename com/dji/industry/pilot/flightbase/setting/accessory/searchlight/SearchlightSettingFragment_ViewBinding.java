package com.dji.industry.pilot.flightbase.setting.accessory.searchlight;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;

public class SearchlightSettingFragment_ViewBinding implements Unbinder {
    private SearchlightSettingFragment dMs;

    public SearchlightSettingFragment_ViewBinding(SearchlightSettingFragment searchlightSettingFragment0, View view0) {
        this.dMs = searchlightSettingFragment0;
        searchlightSettingFragment0.mEnableSwitchCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0C42, "field \'mEnableSwitchCell\'", SwitcherCell.class);  // id:searchlight_enable
        searchlightSettingFragment0.mBrightnessCell = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0C41, "field \'mBrightnessCell\'", SeekBarCell.class);  // id:searchlight_brightness
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

