package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;
import java.util.List;

public class Analyzer {
    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidgetContainer constraintWidgetContainer0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, int v, boolean z, int v1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidgetGroup constraintWidgetGroup0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, int v, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidgetContainer constraintWidgetContainer0) {
        if((constraintWidgetContainer0.getOptimizationLevel() & 0x20) != 0x20) {
            Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidgetContainer0);
            return;
        }
        constraintWidgetContainer0.BL = true;
        constraintWidgetContainer0.Bx = false;
        constraintWidgetContainer0.By = false;
        constraintWidgetContainer0.Bz = false;
        ArrayList arrayList0 = constraintWidgetContainer0.Df;
        List list0 = constraintWidgetContainer0.Bw;
        int v = constraintWidgetContainer0.dq() == DimensionBehaviour.WRAP_CONTENT ? 1 : 0;
        int v1 = constraintWidgetContainer0.dr() == DimensionBehaviour.WRAP_CONTENT ? 1 : 0;
        list0.clear();
        for(Object object0: arrayList0) {
            ((ConstraintWidget)object0).zI = null;
            ((ConstraintWidget)object0).AW = false;
            ((ConstraintWidget)object0).bM();
        }
        for(Object object1: arrayList0) {
            ConstraintWidget constraintWidget0 = (ConstraintWidget)object1;
            if(constraintWidget0.zI != null || (Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget0, list0, v != 0 || v1 != 0))) {
                continue;
            }
            Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidgetContainer0);
            constraintWidgetContainer0.BL = false;
            return;
        }
        int v2 = 0;
        int v3 = 0;
        for(Object object2: list0) {
            v2 = Math.max(v2, Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConstraintWidgetGroup)object2), 0));
            v3 = Math.max(v3, Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ConstraintWidgetGroup)object2), 1));
        }
        if(v != 0) {
            constraintWidgetContainer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.FIXED);
            constraintWidgetContainer0.setWidth(v2);
            constraintWidgetContainer0.Bx = true;
            constraintWidgetContainer0.By = true;
            constraintWidgetContainer0.BI = v2;
        }
        if(v1 != 0) {
            constraintWidgetContainer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.FIXED);
            constraintWidgetContainer0.setHeight(v3);
            constraintWidgetContainer0.Bx = true;
            constraintWidgetContainer0.Bz = true;
            constraintWidgetContainer0.BJ = v3;
        }
        Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, 0, constraintWidgetContainer0.getWidth());
        Analyzer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, 1, constraintWidgetContainer0.getHeight());
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidgetContainer constraintWidgetContainer0, ConstraintWidget constraintWidget0, ConstraintWidgetGroup constraintWidgetGroup0) {
        constraintWidgetGroup0.BL = false;
        constraintWidgetContainer0.BL = false;
        constraintWidget0.AT = false;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, ConstraintWidgetGroup constraintWidgetGroup0, List list0, boolean z) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, List list0, boolean z) {
    }
}

