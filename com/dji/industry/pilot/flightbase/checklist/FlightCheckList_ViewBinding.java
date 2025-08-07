package com.dji.industry.pilot.flightbase.checklist;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;

public class FlightCheckList_ViewBinding implements Unbinder {
    private FlightCheckList dtJ;
    private View dtK;
    private View dtL;
    private View dtM;

    public FlightCheckList_ViewBinding(FlightCheckList flightCheckList0) {
    }

    public FlightCheckList_ViewBinding(FlightCheckList flightCheckList0, View view0) {
        this.dtJ = flightCheckList0;
        flightCheckList0.mGoHomeEditCell = (EditorCell)Utils.findRequiredViewAsType(view0, 0x7F0A026C, "field \'mGoHomeEditCell\'", EditorCell.class);  // id:checklist_manual_return
        flightCheckList0.mCompassStatusTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0267, "field \'mCompassStatusTv\'", TextView.class);  // id:checklist_manual_compass_status
        flightCheckList0.mIMUStatusTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A026A, "field \'mIMUStatusTv\'", TextView.class);  // id:checklist_manual_imu_status
        flightCheckList0.mRCModeWidget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A026B, "field \'mRCModeWidget\'", TabModeWidget.class);  // id:checklist_manual_rcMode_status
        flightCheckList0.mSlaverRCModeWidget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A026E, "field \'mSlaverRCModeWidget\'", TabModeWidget.class);  // id:checklist_manual_slave_rcMode_status
        flightCheckList0.mSlaverRCModePM430Widget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A026D, "field \'mSlaverRCModePM430Widget\'", TabModeWidget.class);  // id:checklist_manual_slave_rcMode_pm430_status
        View view1 = Utils.findRequiredView(view0, 0x7F0A0265, "field \'mCompassAction\' and method \'onClickCompassCalibrate\'");  // id:checklist_manual_compass_action
        flightCheckList0.mCompassAction = (TextView)Utils.castView(view1, 0x7F0A0265, "field \'mCompassAction\'", TextView.class);  // id:checklist_manual_compass_action
        this.dtK = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(flightCheckList0) {
            final FlightCheckList dtN;
            final FlightCheckList_ViewBinding dtO;

            {
                FlightCheckList_ViewBinding.this = flightCheckList_ViewBinding0;
                this.dtN = flightCheckList0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0268, "field \'mIMUAction\' and method \'onClickIMUCalibrate\'");  // id:checklist_manual_imu_action
        flightCheckList0.mIMUAction = (TextView)Utils.castView(view2, 0x7F0A0268, "field \'mIMUAction\'", TextView.class);  // id:checklist_manual_imu_action
        this.dtL = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(flightCheckList0) {
            final FlightCheckList dtN;
            final FlightCheckList_ViewBinding dtO;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        flightCheckList0.mBatteryTempStatus = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0254, "field \'mBatteryTempStatus\'", TextView.class);  // id:checklist_battery_temp_status
        flightCheckList0.mRcModeLayout = Utils.findRequiredView(view0, 0x7F0A0248, "field \'mRcModeLayout\'");  // id:check_list_rc_mode
        flightCheckList0.mRcSlaveModeLayout = Utils.findRequiredView(view0, 0x7F0A0249, "field \'mRcSlaveModeLayout\'");  // id:check_list_rc_slave_mode
        flightCheckList0.mRcModeTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0272, "field \'mRcModeTv\'", TextView.class);  // id:checklist_rc_title
        flightCheckList0.mRcSlaveModeTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0271, "field \'mRcSlaveModeTv\'", TextView.class);  // id:checklist_rc_slave_tv
        View view3 = Utils.findRequiredView(view0, 0x7F0A0264, "method \'onClickClose\'");  // id:checklist_manual_close_btn
        this.dtM = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(flightCheckList0) {
            final FlightCheckList dtN;
            final FlightCheckList_ViewBinding dtO;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

