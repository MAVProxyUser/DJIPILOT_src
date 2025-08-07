package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;

public class OnBoardSettingFragment_ViewBinding implements Unbinder {
    private OnBoardSettingFragment egf;
    private View egg;

    public OnBoardSettingFragment_ViewBinding(OnBoardSettingFragment onBoardSettingFragment0, View view0) {
        this.egf = onBoardSettingFragment0;
        onBoardSettingFragment0.mHeadTextView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0D81, "field \'mHeadTextView\'", TextView.class);  // id:setting_onboard_config_head
        onBoardSettingFragment0.mCategoryTabWidget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0D7C, "field \'mCategoryTabWidget\'", TabModeWidget.class);  // id:setting_onboard_category_layout
        onBoardSettingFragment0.mGpioElectricTabWidget = (TabModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0D8A, "field \'mGpioElectricTabWidget\'", TabModeWidget.class);  // id:setting_onboard_push_pull_lh
        onBoardSettingFragment0.mGpioCategoryRadioGroup = (RadioGroup)Utils.findRequiredViewAsType(view0, 0x7F0A0D86, "field \'mGpioCategoryRadioGroup\'", RadioGroup.class);  // id:setting_onboard_gpio_category_group
        onBoardSettingFragment0.mGpioCategoryDividerView = Utils.findRequiredView(view0, 0x7F0A0D85, "field \'mGpioCategoryDividerView\'");  // id:setting_onboard_gpio_category_divider
        onBoardSettingFragment0.mPwmDutyRadioEditorCell = (EditorCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D89, "field \'mPwmDutyRadioEditorCell\'", EditorCell.class);  // id:setting_onboard_input_pwm_ratio_ed
        onBoardSettingFragment0.mPwmFreqEditorCell = (EditorCell)Utils.findRequiredViewAsType(view0, 0x7F0A0D88, "field \'mPwmFreqEditorCell\'", EditorCell.class);  // id:setting_onboard_input_pwm_freq_ed
        onBoardSettingFragment0.mPwmDutyScopeLayout = (RelativeLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0D87, "field \'mPwmDutyScopeLayout\'", RelativeLayout.class);  // id:setting_onboard_input_pwm_duty_scope_layout
        onBoardSettingFragment0.mPwmOpposeCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A09AF, "field \'mPwmOpposeCell\'", SwitcherCell.class);  // id:onboard_setting_value_scope_oppose
        onBoardSettingFragment0.mPwmDefDutyRangeCell = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A09B0, "field \'mPwmDefDutyRangeCell\'", SwitcherCell.class);  // id:onboard_setting_value_scope_self
        onBoardSettingFragment0.mPwmDefDutyRangeLayout = (RelativeLayout)Utils.findRequiredViewAsType(view0, 0x7F0A09B1, "field \'mPwmDefDutyRangeLayout\'", RelativeLayout.class);  // id:onboard_setting_value_scope_self_detail
        onBoardSettingFragment0.mPwmDutyMinEdt = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A09AE, "field \'mPwmDutyMinEdt\'", EditText.class);  // id:onboard_scope_edt_min
        onBoardSettingFragment0.mPwmDutyMaxEdt = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A09AD, "field \'mPwmDutyMaxEdt\'", EditText.class);  // id:onboard_scope_edt_max
        View view1 = Utils.findRequiredView(view0, 0x7F0A0D80, "field \'mCommitButton\' and method \'btnClick\'");  // id:setting_onboard_commit_bt
        onBoardSettingFragment0.mCommitButton = (Button)Utils.castView(view1, 0x7F0A0D80, "field \'mCommitButton\'", Button.class);  // id:setting_onboard_commit_bt
        this.egg = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(onBoardSettingFragment0) {
            final OnBoardSettingFragment egh;
            final OnBoardSettingFragment_ViewBinding egi;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        onBoardSettingFragment0.mFunctionRelativeLayout = (RelativeLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0D84, "field \'mFunctionRelativeLayout\'", RelativeLayout.class);  // id:setting_onboard_function_rl
        onBoardSettingFragment0.mFunctionContentTextView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0D82, "field \'mFunctionContentTextView\'", TextView.class);  // id:setting_onboard_function_content
        onBoardSettingFragment0.mFunctionDividerView = Utils.findRequiredView(view0, 0x7F0A0D83, "field \'mFunctionDividerView\'");  // id:setting_onboard_function_divider
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

