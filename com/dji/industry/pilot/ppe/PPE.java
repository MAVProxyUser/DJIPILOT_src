package com.dji.industry.pilot.ppe;

import com.dji.industry.pilot.ppe.model.PPEInput;
import com.dji.industry.pilot.ppe.model.PPEPoint;
import com.dji.industry.pilot.ppe.model.PPEResult;
import com.dji.industry.pilot.ppe.model.StripPPEArea;
import com.dji.industry.pilot.ppe.model.StripPPEEdge;
import java.util.ArrayList;
import java.util.List;

public class PPE {
    static {
    }

    private static native PPEResult nativePlanMappingTask(ArrayList arg0, PPEPoint arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, int arg10, double arg11) {
    }

    public static native StripPPEEdge nativePlanStripGetBlocks() {
    }

    public static native StripPPEArea nativePlanStripGetMissions() {
    }

    public static native int nativePlanStripInitParams(List arg0, PPEPoint arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, int arg12, boolean arg13) {
    }

    public static native StripPPEArea nativePlanStripSetStartPoint(int arg0, int arg1) {
    }

    public static PPEResult planMappingTask(PPEInput pPEInput0) {
    }

    public static void test() {
    }
}

