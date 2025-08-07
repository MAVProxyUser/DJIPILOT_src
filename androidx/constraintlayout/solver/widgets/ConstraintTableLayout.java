package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;

public class ConstraintTableLayout extends ConstraintWidgetContainer {
    class HorizontalSlice {
        int padding;
        ConstraintWidget yX;
        ConstraintWidget yY;
        final ConstraintTableLayout yZ;

        HorizontalSlice(ConstraintTableLayout constraintTableLayout0) {
        }
    }

    class VerticalSlice {
        int padding;
        final ConstraintTableLayout yZ;
        ConstraintWidget za;
        ConstraintWidget zb;
        int zc;

        VerticalSlice(ConstraintTableLayout constraintTableLayout0) {
        }
    }

    public static final int ALIGN_CENTER;
    public static final int ALIGN_LEFT;
    public static final int ALIGN_RIGHT;
    private int wQ;
    private boolean yO;
    private int yP;
    private int yQ;
    private ArrayList yR;
    private ArrayList yS;
    private ArrayList yT;
    private ArrayList yU;
    private static final int yV;
    private LinearSystem yW;

    public ConstraintTableLayout() {
    }

    public ConstraintTableLayout(int v, int v1) {
    }

    public ConstraintTableLayout(int v, int v1, int v2, int v3) {
    }

    public void Kkkkkkkkkkkkkkkkkk(boolean z) {
    }

    public void O000(int v) {
    }

    public void O0000(int v) {
    }

    public void O00000(int v) {
        if(!this.yO && this.yP != v) {
            this.wQ = v;
            this.ct();
            this.cq();
        }
    }

    public void O000000(int v) {
    }

    public String O0000000(int v) {
    }

    public void Wwwwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
        int v = this.Df.size();
        if(v == 0) {
            return;
        }
        this.cq();
        if(linearSystem0 == this.Bm) {
            int v1 = this.yT.size();
            for(int v3 = 0; true; ++v3) {
                boolean z = true;
                if(v3 >= v1) {
                    break;
                }
                Guideline guideline0 = (Guideline)this.yT.get(v3);
                if(this.dq() != DimensionBehaviour.WRAP_CONTENT) {
                    z = false;
                }
                guideline0.Kkkkkkkkkkkkkk(z);
                guideline0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
            }
            int v4 = this.yU.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                Guideline guideline1 = (Guideline)this.yU.get(v5);
                guideline1.Kkkkkkkkkkkkkk(this.dr() == DimensionBehaviour.WRAP_CONTENT);
                guideline1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
            }
            for(int v2 = 0; v2 < v; ++v2) {
                ((ConstraintWidget)this.Df.get(v2)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
            }
        }
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, String s) {
    }

    public int cl() {
        return this.yP;
    }

    public String cm() {
    }

    public boolean cn() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    public ArrayList co() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    public ArrayList cp() {
    }

    public void cq() {
        int v = this.Df.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += ((ConstraintWidget)this.Df.get(v1)).dl();
        }
        int v3 = v + v2;
        if(this.yO) {
            if(this.yP == 0) {
                this.O000000(1);
            }
            int v4 = this.yP;
            int v5 = v3 / v4;
            if(v4 * v5 < v3) {
                ++v5;
            }
            if(this.wQ == v5 && this.yT.size() == this.yP - 1) {
                return;
            }
            this.wQ = v5;
            this.ct();
        }
        else {
            if(this.wQ == 0) {
                this.O00000(1);
            }
            int v6 = this.wQ;
            int v7 = v3 / v6;
            if(v6 * v7 < v3) {
                ++v7;
            }
            if(this.yP == v7 && this.yU.size() == this.wQ - 1) {
                return;
            }
            this.yP = v7;
            this.cs();
        }
        this.cu();
    }

    private void cr() {
    }

    private void cs() {
    }

    private void ct() {
    }

    private void cu() {
        int v = this.Df.size();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            ConstraintWidget constraintWidget0 = (ConstraintWidget)this.Df.get(v1);
            int v3 = v2 + constraintWidget0.dl();
            int v4 = this.yP;
            HorizontalSlice constraintTableLayout$HorizontalSlice0 = (HorizontalSlice)this.yS.get(v3 / v4);
            VerticalSlice constraintTableLayout$VerticalSlice0 = (VerticalSlice)this.yR.get(v3 % v4);
            ConstraintWidget constraintWidget1 = constraintTableLayout$VerticalSlice0.za;
            ConstraintWidget constraintWidget2 = constraintTableLayout$VerticalSlice0.zb;
            ConstraintWidget constraintWidget3 = constraintTableLayout$HorizontalSlice0.yX;
            ConstraintWidget constraintWidget4 = constraintTableLayout$HorizontalSlice0.yY;
            constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT), this.yQ);
            if((constraintWidget2 instanceof Guideline)) {
                constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT), this.yQ);
            }
            else {
                constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT), this.yQ);
            }
            switch(constraintTableLayout$VerticalSlice0.zc) {
                case 1: {
                    constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Strength.STRONG);
                    constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Strength.WEAK);
                    break;
                }
                case 2: {
                    constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Strength.WEAK);
                    constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Strength.STRONG);
                    break;
                }
                case 3: {
                    constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.MATCH_CONSTRAINT);
                }
            }
            constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget3.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP), this.yQ);
            if((constraintWidget4 instanceof Guideline)) {
                constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget4.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP), this.yQ);
            }
            else {
                constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget4.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM), this.yQ);
            }
            v2 = v3 + 1;
        }
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    public boolean cv() {
    }

    public void cw() {
        int v = this.yT.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((Guideline)this.yT.get(v2)).dQ();
        }
        int v3 = this.yU.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((Guideline)this.yU.get(v1)).dQ();
        }
    }

    public int getNumRows() {
    }

    public int getPadding() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer
    public String getType() {
    }
}

