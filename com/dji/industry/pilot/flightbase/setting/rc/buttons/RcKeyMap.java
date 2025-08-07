package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class RcKeyMap {
    public static class RcButtonMapItem {
        public CustomizableButton ekr;
        public int title;

        protected RcButtonMapItem(int v, CustomizableButton professionalRC$CustomizableButton0) {
        }
    }

    public static class RcKeyMapItem {
        public ButtonAction eks;
        public int title;

        protected RcKeyMapItem(int v, ButtonAction professionalRC$ButtonAction0) {
        }
    }

    public static final RcKeyMapItem ekm;
    public static final List ekn;
    public static final List eko;
    public static final List ekp;
    public static final List ekq;

    static {
        RcKeyMap.ekm = new RcKeyMapItem(0x7F111B5C, ButtonAction.NOT_DEFINED);  // string:setting_ui_rc_5d_button_undefined "Undefined"
        RcKeyMap.ekn = new ArrayList(Arrays.asList(new RcKeyMapItem[]{new RcKeyMapItem(0x7F111B50, ButtonAction.CUSTOM100), new RcKeyMapItem(0x7F111B56, ButtonAction.CUSTOM101), new RcKeyMapItem(0x7F111B4D, ButtonAction.EvAdd), new RcKeyMapItem(0x7F111B4E, ButtonAction.EvMinus), new RcKeyMapItem(0x7F1101B2, ButtonAction.IR_CUT), new RcKeyMapItem(0x7F111BE1, ButtonAction.CenterMetering), new RcKeyMapItem(0x7F111BE0, ButtonAction.CenterFocus), new RcKeyMapItem(0x7F111BD7, ButtonAction.AeLock), new RcKeyMapItem(0x7F111BD9, ButtonAction.AFMF), new RcKeyMapItem(0x7F111B88, ButtonAction.CUSTOM103), new RcKeyMapItem(0x7F1116E3, ButtonAction.SwitchWideZoom), new RcKeyMapItem(0x7F1116E1, ButtonAction.SwitchIRAndVL), new RcKeyMapItem(0x7F111B58, ButtonAction.PALETTE_SWITCH), new RcKeyMapItem(0x7F111B4F, ButtonAction.FFC), new RcKeyMapItem(0x7F111B5A, ButtonAction.TemperatureAlert), new RcKeyMapItem(0x7F111BDE, ButtonAction.CameraSetting), new RcKeyMapItem(0x7F111C13, ButtonAction.PlayBack)}));  // string:setting_ui_rc_5d_button_left_button_desc "Zoom In"
        RcKeyMap.eko = new ArrayList(Arrays.asList(new RcKeyMapItem[]{new RcKeyMapItem(0x7F111BF7, ButtonAction.GimbalCenter), new RcKeyMapItem(0x7F111BF9, ButtonAction.GimbalDown), new RcKeyMapItem(0x7F111BF5, ButtonAction.GimbalDownCenter), new RcKeyMapItem(0x7F111AF1, ButtonAction.GimbalPitch), new RcKeyMapItem(0x7F111AF2, ButtonAction.GimbalPitchDowm), new RcKeyMapItem(0x7F111C11, ButtonAction.GimbalPitchCenterDown), new RcKeyMapItem(0x7F111C1C, ButtonAction.GimbalMode), new RcKeyMapItem(0x7F111BFE, ButtonAction.GIMBAL_YAW_RECENTER)}));  // string:setting_ui_rcpro_func_gimbalcenter "Gimbal Recenter"
        RcKeyMap.ekp = new ArrayList(Arrays.asList(new RcKeyMapItem[]{new RcKeyMapItem(0x7F111B8D, ButtonAction.BeaconOn), new RcKeyMapItem(0x7F1116E4, ButtonAction.ForeArm), new RcKeyMapItem(0x7F111C20, ButtonAction.UpdateHomeDrone), new RcKeyMapItem(0x7F111C21, ButtonAction.UpdateHomeRC)}));  // string:setting_ui_rc_custom_navigation_led "Navigation Led On/Off"
        RcKeyMap.ekq = new ArrayList(Arrays.asList(new RcKeyMapItem[]{new RcKeyMapItem(0x7F111C03, ButtonAction.LiveViewExpand), new RcKeyMapItem(0x7F111C1B, ButtonAction.SwitchGimbalFpv), new RcKeyMapItem(0x7F1116E8, ButtonAction.SwitchGimbalView1), new RcKeyMapItem(0x7F1116E9, ButtonAction.SwitchGimbalView2), new RcKeyMapItem(0x7F1116EA, ButtonAction.SwitchGimbalView3), new RcKeyMapItem(0x7F111C04, ButtonAction.MapSwitch), new RcKeyMapItem(0x7F111BE4, ButtonAction.CloseDownVPS), new RcKeyMapItem(0x7F111BF3, ButtonAction.FullScreen)}));  // string:setting_ui_rcpro_func_liveviewexpand "Second Camera Scale"
    }

    public static RcKeyMapItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedHashMap linkedHashMap0, ButtonAction professionalRC$ButtonAction0, int[] arr_v) {
    }
}

