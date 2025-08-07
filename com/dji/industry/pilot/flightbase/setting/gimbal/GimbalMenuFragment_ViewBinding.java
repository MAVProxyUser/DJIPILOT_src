package com.dji.industry.pilot.flightbase.setting.gimbal;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;

public class GimbalMenuFragment_ViewBinding implements Unbinder {
    private GimbalMenuFragment dWH;
    private View dWI;
    private View dWJ;
    private View dWK;
    private View dWL;
    private View dWM;
    private View dWN;
    private View dWO;
    private View dWP;

    public GimbalMenuFragment_ViewBinding(GimbalMenuFragment gimbalMenuFragment0, View view0) {
        this.dWH = gimbalMenuFragment0;
        gimbalMenuFragment0.mMainCameraSpinnerCell = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE2, "field \'mMainCameraSpinnerCell\'", SpinnerCell.class);  // id:setting_menu_gimbal_main_camera
        gimbalMenuFragment0.mPitchSmoothSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE7, "field \'mPitchSmoothSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_pitch_smooth
        gimbalMenuFragment0.mYawSmoothSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF4, "field \'mYawSmoothSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_yaw_smooth
        gimbalMenuFragment0.mZoomMultiSpinnerCell = (SpinnerCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF5, "field \'mZoomMultiSpinnerCell\'", SpinnerCell.class);  // id:setting_menu_gimbal_zoom_multi
        gimbalMenuFragment0.mGimbalTabSelectCell = (TabSelectCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF1, "field \'mGimbalTabSelectCell\'", TabSelectCell.class);  // id:setting_menu_gimbal_tab
        gimbalMenuFragment0.mGimbalProhibitText = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0CE8, "field \'mGimbalProhibitText\'", TextView.class);  // id:setting_menu_gimbal_prohibit
        gimbalMenuFragment0.mGimbalModeSelectCell = (TabSelectCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE3, "field \'mGimbalModeSelectCell\'", TabSelectCell.class);  // id:setting_menu_gimbal_mode_tab
        gimbalMenuFragment0.mPitchLimitCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE5, "field \'mPitchLimitCell\'", SwitcherCell.class);  // id:setting_menu_gimbal_pitch_limit_switch
        gimbalMenuFragment0.mPitchMaxSpeedSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE6, "field \'mPitchMaxSpeedSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_pitch_max_speed
        gimbalMenuFragment0.mYawMaxSpeedSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF3, "field \'mYawMaxSpeedSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_yaw_max_speed
        gimbalMenuFragment0.mPitchDynamicsSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CE4, "field \'mPitchDynamicsSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_pitch_dynamics_adjust
        gimbalMenuFragment0.mYawDynamicsSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CF2, "field \'mYawDynamicsSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_yaw_dynamics_adjust
        gimbalMenuFragment0.mRollDynamicsSeek = (SeekBarCell)Utils.findRequiredViewAsType(view0, 0x7F0A0CEE, "field \'mRollDynamicsSeek\'", SeekBarCell.class);  // id:setting_menu_gimbal_roll_dynamics_adjust
        gimbalMenuFragment0.mGimbalContainer = Utils.findRequiredView(view0, 0x7F0A04D5, "field \'mGimbalContainer\'");  // id:gimbal_container
        gimbalMenuFragment0.mGimbalResetYawLl = (LinearLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0CED, "field \'mGimbalResetYawLl\'", LinearLayout.class);  // id:setting_menu_gimbal_reset_yaw_ll
        View view1 = Utils.findRequiredView(view0, 0x7F0A0CEC, "field \'mGimbalResetYawBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_reset_yaw
        gimbalMenuFragment0.mGimbalResetYawBtn = (Button)Utils.castView(view1, 0x7F0A0CEC, "field \'mGimbalResetYawBtn\'", Button.class);  // id:setting_menu_gimbal_reset_yaw
        this.dWI = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            {
                GimbalMenuFragment_ViewBinding.this = gimbalMenuFragment_ViewBinding0;
                this.dWQ = gimbalMenuFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dWQ.onClick(view0);
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0CEB, "field \'mGimbalParamResetBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_reset_param
        gimbalMenuFragment0.mGimbalParamResetBtn = (Button)Utils.castView(view2, 0x7F0A0CEB, "field \'mGimbalParamResetBtn\'", Button.class);  // id:setting_menu_gimbal_reset_param
        this.dWJ = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mGimbalResetLineView = Utils.findRequiredView(view0, 0x7F0A04DC, "field \'mGimbalResetLineView\'");  // id:gimbal_reset_param_line
        View view3 = Utils.findRequiredView(view0, 0x7F0A0CEF, "field \'mSelfTuningBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_self_tuning
        gimbalMenuFragment0.mSelfTuningBtn = (Button)Utils.castView(view3, 0x7F0A0CEF, "field \'mSelfTuningBtn\'", Button.class);  // id:setting_menu_gimbal_self_tuning
        this.dWK = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mSelfTuningView = Utils.findRequiredView(view0, 0x7F0A0CF0, "field \'mSelfTuningView\'");  // id:setting_menu_gimbal_self_tuning_line
        View view4 = Utils.findRequiredView(view0, 0x7F0A0CDD, "field \'mBalanceBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_balance
        gimbalMenuFragment0.mBalanceBtn = (Button)Utils.castView(view4, 0x7F0A0CDD, "field \'mBalanceBtn\'", Button.class);  // id:setting_menu_gimbal_balance
        this.dWL = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mBalanceView = Utils.findRequiredView(view0, 0x7F0A0CDE, "field \'mBalanceView\'");  // id:setting_menu_gimbal_balance_line
        View view5 = Utils.findRequiredView(view0, 0x7F0A0CDB, "field \'mAxialCheckBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_axial_check
        gimbalMenuFragment0.mAxialCheckBtn = (Button)Utils.castView(view5, 0x7F0A0CDB, "field \'mAxialCheckBtn\'", Button.class);  // id:setting_menu_gimbal_axial_check
        this.dWM = view5;
        view5.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mAxialCheckView = Utils.findRequiredView(view0, 0x7F0A0CDC, "field \'mAxialCheckView\'");  // id:setting_menu_gimbal_axial_check_line
        View view6 = Utils.findRequiredView(view0, 0x7F0A0CE9, "field \'mControlParamResetBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_reset_control_param
        gimbalMenuFragment0.mControlParamResetBtn = (Button)Utils.castView(view6, 0x7F0A0CE9, "field \'mControlParamResetBtn\'", Button.class);  // id:setting_menu_gimbal_reset_control_param
        this.dWN = view6;
        view6.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            {
                GimbalMenuFragment_ViewBinding.this = gimbalMenuFragment_ViewBinding0;
                this.dWQ = gimbalMenuFragment0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mControlParamResetView = Utils.findRequiredView(view0, 0x7F0A0CEA, "field \'mControlParamResetView\'");  // id:setting_menu_gimbal_reset_control_param_line
        View view7 = Utils.findRequiredView(view0, 0x7F0A0CE0, "field \'mFineTuneBtn\' and method \'onClick\'");  // id:setting_menu_gimbal_fine_tune
        gimbalMenuFragment0.mFineTuneBtn = (Button)Utils.castView(view7, 0x7F0A0CE0, "field \'mFineTuneBtn\'", Button.class);  // id:setting_menu_gimbal_fine_tune
        this.dWO = view7;
        view7.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        gimbalMenuFragment0.mFineTuneView = Utils.findRequiredView(view0, 0x7F0A0CE1, "field \'mFineTuneView\'");  // id:setting_menu_gimbal_fine_tune_line
        View view8 = Utils.findRequiredView(view0, 0x7F0A0CDF, "method \'onClick\'");  // id:setting_menu_gimbal_calibration
        this.dWP = view8;
        view8.setOnClickListener(new DebouncingOnClickListener(gimbalMenuFragment0) {
            final GimbalMenuFragment dWQ;
            final GimbalMenuFragment_ViewBinding dWR;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

