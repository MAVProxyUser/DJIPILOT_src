package com.dji.industry.pilot.view;

import android.view.View;
import android.widget.Button;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class DualLight247DisplaySwitchView_ViewBinding implements Unbinder {
    private DualLight247DisplaySwitchView gHk;

    public DualLight247DisplaySwitchView_ViewBinding(DualLight247DisplaySwitchView dualLight247DisplaySwitchView0) {
    }

    public DualLight247DisplaySwitchView_ViewBinding(DualLight247DisplaySwitchView dualLight247DisplaySwitchView0, View view0) {
        this.gHk = dualLight247DisplaySwitchView0;
        dualLight247DisplaySwitchView0.mSideBySideSwitcher = (Button)Utils.findRequiredViewAsType(view0, 0x7F0A08BF, "field \'mSideBySideSwitcher\'", Button.class);  // id:msx_other_switcher
        dualLight247DisplaySwitchView0.mVisibleIrSwitcher = (Button)Utils.findRequiredViewAsType(view0, 0x7F0A10D3, "field \'mVisibleIrSwitcher\'", Button.class);  // id:visible_ir_switcher
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

