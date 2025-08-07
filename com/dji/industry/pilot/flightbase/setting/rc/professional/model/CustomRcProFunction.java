package com.dji.industry.pilot.flightbase.setting.rc.professional.model;

import dji.common.remotecontroller.ProfessionalRC.ButtonAction;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class CustomRcProFunction extends Enum {
    public static final enum CustomRcProFunction NOT_DEFINED;
    public static final enum CustomRcProFunction XT2_DISPLAY_MODE;
    public static final enum CustomRcProFunction Z30_ZOOM_R;
    public static final enum CustomRcProFunction Z30_ZOOM_T;
    public static final enum CustomRcProFunction Z30_ZOOM_W;
    private static final CustomRcProFunction[] eqd;
    private ButtonAction mButtonAction;

    static {
    }

    private CustomRcProFunction(String s, int v, ButtonAction professionalRC$ButtonAction0) {
    }

    public static CustomRcProFunction find(ButtonAction professionalRC$ButtonAction0) {
    }

    public static CustomRcProFunction valueOf(String s) {
        return (CustomRcProFunction)Enum.valueOf(CustomRcProFunction.class, s);
    }

    public static CustomRcProFunction[] values() {
    }
}

