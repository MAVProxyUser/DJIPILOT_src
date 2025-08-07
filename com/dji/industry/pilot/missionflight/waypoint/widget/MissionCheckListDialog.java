package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.utils.AndUtil;

public class MissionCheckListDialog extends BaseDialog {
    public MissionCheckListDialog(Context context0, View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
        return AndUtil.TF() ? ((int)AndUtil.getDimension(0x7F070705)) : -1;  // dimen:mission_execution_check_view_width
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0, int v) {
    }

    public static void lambda$NJxvYXMtVFS6_4oAQZjRDu9Proo(Window window0, int v) {
    }
}

