package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SpeedDisplayWidget_ViewBinding implements Unbinder {
    private SpeedDisplayWidget fpc;

    public SpeedDisplayWidget_ViewBinding(SpeedDisplayWidget speedDisplayWidget0) {
    }

    public SpeedDisplayWidget_ViewBinding(SpeedDisplayWidget speedDisplayWidget0, View view0) {
        this.fpc = speedDisplayWidget0;
        speedDisplayWidget0.mTvWsValue = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0A1C, "field \'mTvWsValue\'", TextView.class);  // id:pfd_ws_value
        speedDisplayWidget0.mSpeedDashBoard = (SpeedDashBoard)Utils.findRequiredViewAsType(view0, 0x7F0A0A19, "field \'mSpeedDashBoard\'", SpeedDashBoard.class);  // id:pfd_speed_dash_board
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

