package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.EditorTextCell;

public class CustomizeConfigFragment_ViewBinding implements Unbinder {
    private CustomizeConfigFragment dRK;

    public CustomizeConfigFragment_ViewBinding(CustomizeConfigFragment customizeConfigFragment0, View view0) {
        this.dRK = customizeConfigFragment0;
        customizeConfigFragment0.mCustomizeLiveAddress = (EditorTextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CC6, "field \'mCustomizeLiveAddress\'", EditorTextCell.class);  // id:setting_menu_customize_live_address_editor
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

