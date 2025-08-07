package com.dji.industry.pilot.flightbase.setting.rc.professional.model;

import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;

public class RcProFunctionHelper {
    public static final ButtonAction[] eqh;
    public static final ButtonAction[] eqi;
    public static final ButtonAction[] eqj;
    public static final ButtonAction[] eqk;
    public static final ButtonAction[] eql;
    public static final ButtonAction[] eqm;
    public static final ButtonAction[] eqn;
    public static final ButtonAction[] eqo;
    public static final ButtonAction[] eqp;
    public static final ButtonAction[] eqq;
    public static final ButtonAction[] eqr;
    public static final ButtonAction[] eqs;
    public static final ButtonAction[] eqt;
    public static final ButtonAction[] equ;
    public static final ButtonAction[] eqv;
    public static final ButtonAction[] eqw;

    static {
        RcProFunctionHelper.eqh = new ButtonAction[]{ButtonAction.CameraSetting, ButtonAction.CenterMetering, ButtonAction.PlayBack, ButtonAction.CenterFocus, ButtonAction.AFMF, ButtonAction.CUSTOM100, ButtonAction.CUSTOM101, ButtonAction.CUSTOM103, ButtonAction.PALETTE_SWITCH};
        RcProFunctionHelper.eqi = new ButtonAction[]{ButtonAction.GimbalCenter, ButtonAction.GetGimbalControl, ButtonAction.GimbalMode, ButtonAction.GIMBAL_YAW_RECENTER};
        RcProFunctionHelper.eqj = new ButtonAction[]{ButtonAction.UpdateHomeDrone, ButtonAction.UpdateHomeRC};
        RcProFunctionHelper.eqk = new ButtonAction[]{ButtonAction.MapSwitch, ButtonAction.SwitchGimbalFpv, ButtonAction.QuickSetting, ButtonAction.ClearRoute};
        RcProFunctionHelper.eql = new ButtonAction[]{ButtonAction.QuickSetting, ButtonAction.ClearRoute};
        RcProFunctionHelper.eqm = new ButtonAction[]{ButtonAction.CloseDownVPS, ButtonAction.CloseFrontAss};
        RcProFunctionHelper.eqn = new ButtonAction[]{ButtonAction.LiveViewExpand, ButtonAction.SWITCH_FREQUENCY};
        RcProFunctionHelper.eqo = new ButtonAction[]{ButtonAction.OnBoardInterfaceZero, ButtonAction.OnBoardInterfaceOne, ButtonAction.OnBoardInterfaceTwo, ButtonAction.OnBoardInterfaceThree, ButtonAction.OnBoardInterfaceFour};
        RcProFunctionHelper.eqp = new ButtonAction[]{ButtonAction.Focus};
        RcProFunctionHelper.eqq = new ButtonAction[0];
        RcProFunctionHelper.eqr = new ButtonAction[0];
        RcProFunctionHelper.eqs = new ButtonAction[0];
        RcProFunctionHelper.eqt = new ButtonAction[0];
        RcProFunctionHelper.equ = new ButtonAction[]{ButtonAction.OnBoardInterfaceZero, ButtonAction.OnBoardInterfaceOne, ButtonAction.OnBoardInterfaceTwo, ButtonAction.OnBoardInterfaceThree, ButtonAction.OnBoardInterfaceFour};
        RcProFunctionHelper.eqv = new ButtonAction[0];
        RcProFunctionHelper.eqw = new ButtonAction[]{ButtonAction.OTHER};
    }

    public static CustomizableButton find(int v) {
    }
}

