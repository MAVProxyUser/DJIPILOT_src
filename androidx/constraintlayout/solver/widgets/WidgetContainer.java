package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

public class WidgetContainer extends ConstraintWidget {
    protected ArrayList Df;

    public WidgetContainer() {
    }

    public WidgetContainer(int v, int v1) {
    }

    public WidgetContainer(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    public ConstraintWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cache cache0) {
    }

    public static Rectangle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget[] arr_constraintWidget) {
    }

    public ArrayList dZ() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void dh() {
        super.dh();
        ArrayList arrayList0 = this.Df;
        if(arrayList0 == null) {
            return;
        }
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ConstraintWidget constraintWidget0 = (ConstraintWidget)this.Df.get(v1);
            constraintWidget0.Wwwwwwwwwwwwwww(this.cT(), this.cU());
            if(!(constraintWidget0 instanceof ConstraintWidgetContainer)) {
                constraintWidget0.dh();
            }
        }
    }

    public void dz() {
    }

    public ConstraintWidgetContainer ea() {
    }

    public void eb() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void reset() {
    }
}

