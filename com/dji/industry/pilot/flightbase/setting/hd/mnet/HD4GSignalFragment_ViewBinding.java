package com.dji.industry.pilot.flightbase.setting.hd.mnet;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;

public class HD4GSignalFragment_ViewBinding implements Unbinder {
    private HD4GSignalFragment edu;

    public HD4GSignalFragment_ViewBinding(HD4GSignalFragment hD4GSignalFragment0, View view0) {
        this.edu = hD4GSignalFragment0;
        hD4GSignalFragment0.mDroneLevel = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF8, "field \'mDroneLevel\'", TextCell.class);  // id:setting_menu_hd_4g_drone_info
        hD4GSignalFragment0.mRCLevel = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CFE, "field \'mRCLevel\'", TextCell.class);  // id:setting_menu_hd_4g_rc_info
        hD4GSignalFragment0.mDroneNetType = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF9, "field \'mDroneNetType\'", TextCell.class);  // id:setting_menu_hd_4g_drone_net_type
        hD4GSignalFragment0.mRCNetType = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CFF, "field \'mRCNetType\'", TextCell.class);  // id:setting_menu_hd_4g_rc_net_type
        hD4GSignalFragment0.mDroneOperator = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CFA, "field \'mDroneOperator\'", TextCell.class);  // id:setting_menu_hd_4g_drone_operator
        hD4GSignalFragment0.mRCNetOperator = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D00, "field \'mRCNetOperator\'", TextCell.class);  // id:setting_menu_hd_4g_rc_operator
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

