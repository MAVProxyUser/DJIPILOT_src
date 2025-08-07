package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView;

public class StripBasicSettingsView_ViewBinding implements Unbinder {
    private StripBasicSettingsView fKY;
    private View fKZ;
    private View fLa;

    public StripBasicSettingsView_ViewBinding(StripBasicSettingsView stripBasicSettingsView0) {
        this(stripBasicSettingsView0, stripBasicSettingsView0);
    }

    public StripBasicSettingsView_ViewBinding(StripBasicSettingsView stripBasicSettingsView0, View view0) {
        this.fKY = stripBasicSettingsView0;
        stripBasicSettingsView0.mCameraTypeItem = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0EB5, "field \'mCameraTypeItem\'", SpinnerCell.class);  // id:strip_camera_type_item
        View view1 = Utils.findRequiredView(view0, 0x7F0A0EB8, "field \'mCreateCameraItem\' and method \'onClick\'");  // id:strip_create_camera_item
        stripBasicSettingsView0.mCreateCameraItem = (TextCell)Utils.castView(view1, 0x7F0A0EB8, "field \'mCreateCameraItem\'", TextCell.class);  // id:strip_create_camera_item
        this.fKZ = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(stripBasicSettingsView0) {
            final StripBasicSettingsView fLb;
            final StripBasicSettingsView_ViewBinding fLc;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        stripBasicSettingsView0.mGimbalItem = (AdjustableEditorCell)Utils.findRequiredViewAsType(view0, 0x7F0A0EC0, "field \'mGimbalItem\'", AdjustableEditorCell.class);  // id:strip_gimbal_item
        stripBasicSettingsView0.mGsdTitle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0EC1, "field \'mGsdTitle\'", TextView.class);  // id:strip_gsd_title
        stripBasicSettingsView0.mGsdValue = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0EC2, "field \'mGsdValue\'", TextView.class);  // id:strip_gsd_value
        stripBasicSettingsView0.mLeftExtandDistanceItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0EC8, "field \'mLeftExtandDistanceItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_left_extand_distance_item
        stripBasicSettingsView0.mRightExtandDistanceItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0ED1, "field \'mRightExtandDistanceItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_right_extand_distance_item
        stripBasicSettingsView0.mCutDistanceItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0EB9, "field \'mCutDistanceItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_cut_distance_item
        stripBasicSettingsView0.mCoordinateView = (MissionEditCoordinateView)Utils.findRequiredViewAsType(view0, 0x7F0A0EB7, "field \'mCoordinateView\'", MissionEditCoordinateView.class);  // id:strip_coordinate_view
        stripBasicSettingsView0.mExtandOutDistanceView = Utils.findRequiredView(view0, 0x7F0A0EBE, "field \'mExtandOutDistanceView\'");  // id:strip_extand_out_distance
        stripBasicSettingsView0.mAltitudeItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0E9C, "field \'mAltitudeItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_altitude_item
        stripBasicSettingsView0.mSpeedItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0ED4, "field \'mSpeedItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_speed_item
        stripBasicSettingsView0.mTakeoffSpeedItem = (AdjustableUnitSeekbarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0ED5, "field \'mTakeoffSpeedItem\'", AdjustableUnitSeekbarCell.class);  // id:strip_takeoff_speed_item
        stripBasicSettingsView0.mStripTaskModeItem = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0ED6, "field \'mStripTaskModeItem\'", SpinnerCell.class);  // id:strip_task_mode_spinner
        stripBasicSettingsView0.mPhotoModeSpinner = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0ECF, "field \'mPhotoModeSpinner\'", SpinnerCell.class);  // id:strip_photo_mode_spinner
        stripBasicSettingsView0.mCompletionActionItem = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0EB6, "field \'mCompletionActionItem\'", SpinnerCell.class);  // id:strip_completion_action_item
        View view2 = Utils.findRequiredView(view0, 0x7F0A0E9A, "field \'mAdvancedSettingsItem\' and method \'onClick\'");  // id:strip_advanced_settings_item
        stripBasicSettingsView0.mAdvancedSettingsItem = (TextCell)Utils.castView(view2, 0x7F0A0E9A, "field \'mAdvancedSettingsItem\'", TextCell.class);  // id:strip_advanced_settings_item
        this.fLa = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(stripBasicSettingsView0) {
            final StripBasicSettingsView fLb;
            final StripBasicSettingsView_ViewBinding fLc;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        stripBasicSettingsView0.mIncludeCenterLineView = Utils.findRequiredView(view0, 0x7F0A0EC5, "field \'mIncludeCenterLineView\'");  // id:strip_include_center_line
        stripBasicSettingsView0.mExtandOutDistanceSwitch = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A0EBF, "field \'mExtandOutDistanceSwitch\'", ToggleButton.class);  // id:strip_extand_out_distance_switch
        stripBasicSettingsView0.mIncludeCenterLineSwitch = (ToggleButton)Utils.findRequiredViewAsType(view0, 0x7F0A0EC6, "field \'mIncludeCenterLineSwitch\'", ToggleButton.class);  // id:strip_include_center_line_switch
        stripBasicSettingsView0.mStripLineSwitch = (RadioGroup)Utils.findRequiredViewAsType(view0, 0x7F0A0ECA, "field \'mStripLineSwitch\'", RadioGroup.class);  // id:strip_line_switch
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

