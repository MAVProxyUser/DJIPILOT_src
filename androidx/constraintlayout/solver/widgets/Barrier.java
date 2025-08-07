package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;

public class Barrier extends Helper {
    public static final int BOTTOM;
    public static final int LEFT;
    public static final int RIGHT;
    public static final int TOP;
    private int yb;
    private ArrayList yc;
    private boolean yd;

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void IIl(int v) {
        ResolutionAnchor resolutionAnchor1;
        ResolutionAnchor resolutionAnchor0;
        if(this.Ad == null) {
            return;
        }
        if(!((ConstraintWidgetContainer)this.Ad).QQOOOO(2)) {
            return;
        }
        switch(this.yb) {
            case 0: {
                resolutionAnchor0 = this.zL.bX();
                break;
            }
            case 1: {
                resolutionAnchor0 = this.zN.bX();
                break;
            }
            case 2: {
                resolutionAnchor0 = this.zM.bX();
                break;
            }
            case 3: {
                resolutionAnchor0 = this.zO.bX();
                break;
            }
            default: {
                return;
            }
        }
        resolutionAnchor0.setType(5);
        switch(this.yb) {
            case 0: 
            case 1: {
                this.zM.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
                this.zO.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
                break;
            }
            default: {
                this.zL.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
                this.zN.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
            }
        }
        this.yc.clear();
        for(int v1 = 0; v1 < this.ym; ++v1) {
            ConstraintWidget constraintWidget0 = this.Cn[v1];
            if((this.yd) || (constraintWidget0.bK())) {
                switch(this.yb) {
                    case 0: {
                        resolutionAnchor1 = constraintWidget0.zL.bX();
                        break;
                    }
                    case 1: {
                        resolutionAnchor1 = constraintWidget0.zN.bX();
                        break;
                    }
                    case 2: {
                        resolutionAnchor1 = constraintWidget0.zM.bX();
                        break;
                    }
                    case 3: {
                        resolutionAnchor1 = constraintWidget0.zO.bX();
                        break;
                    }
                    default: {
                        resolutionAnchor1 = null;
                    }
                }
                if(resolutionAnchor1 != null) {
                    this.yc.add(resolutionAnchor1);
                    resolutionAnchor1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAnchor0);
                }
            }
        }
    }

    public void IIll(int v) {
        this.yb = v;
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean bK() {
    }

    public boolean bL() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void bM() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void resolve() {
    }

    public void setAllowsGoneWidget(boolean z) {
    }
}

