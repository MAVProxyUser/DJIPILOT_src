package com.dji.industry.pilot.flightbase.setting.hd;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;

public class SystemHDMIOSdSettingFragment_ViewBinding implements Unbinder {
    private SystemHDMIOSdSettingFragment dYT;

    public SystemHDMIOSdSettingFragment_ViewBinding(SystemHDMIOSdSettingFragment systemHDMIOSdSettingFragment0, View view0) {
        this.dYT = systemHDMIOSdSettingFragment0;
        systemHDMIOSdSettingFragment0.mOsdMarginLy = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0D29, "field \'mOsdMarginLy\'", LinearLayout.class);  // id:setting_menu_osd_margin_ll
        systemHDMIOSdSettingFragment0.mTopMarginCell = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D2C, "field \'mTopMarginCell\'", SeekBarCell.class);  // id:setting_menu_osd_top_margin
        systemHDMIOSdSettingFragment0.mLeftMarginCell = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D28, "field \'mLeftMarginCell\'", SeekBarCell.class);  // id:setting_menu_osd_left_margin
        systemHDMIOSdSettingFragment0.mBottomMarginCell = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D27, "field \'mBottomMarginCell\'", SeekBarCell.class);  // id:setting_menu_osd_bottom_margin
        systemHDMIOSdSettingFragment0.mRightMarginCell = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D2A, "field \'mRightMarginCell\'", SeekBarCell.class);  // id:setting_menu_osd_right_margin
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

