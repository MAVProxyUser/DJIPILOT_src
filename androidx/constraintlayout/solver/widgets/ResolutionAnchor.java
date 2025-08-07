package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;

public class ResolutionAnchor extends ResolutionNode {
    ConstraintAnchor CB;
    ResolutionAnchor CD;
    float CF;
    ResolutionAnchor CG;
    float CH;
    public static final int CI;
    public static final int CJ;
    public static final int CL;
    public static final int CM;
    public static final int CO;
    public static final int CP;
    private ResolutionAnchor CQ;
    private float CS;
    private ResolutionDimension CT;
    private int CU;
    private ResolutionDimension CV;
    private int CX;
    int type;
    float xS;

    public ResolutionAnchor(ConstraintAnchor constraintAnchor0) {
    }

    String Ssssssss(int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
        SolverVariable solverVariable0 = this.CB.bY();
        ResolutionAnchor resolutionAnchor0 = this.CG;
        if(resolutionAnchor0 == null) {
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, ((int)(this.CH + 0.5f)));
            return;
        }
        linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAnchor0.CB), ((int)(this.CH + 0.5f)), 6);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAnchor resolutionAnchor0, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAnchor resolutionAnchor0, int v, ResolutionDimension resolutionDimension0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ResolutionAnchor resolutionAnchor0, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAnchor resolutionAnchor0, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAnchor resolutionAnchor0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAnchor resolutionAnchor0, int v, ResolutionDimension resolutionDimension0) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ResolutionNode
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionDimension resolutionDimension0) {
    }

    public float dV() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ResolutionNode
    public void reset() {
        super.reset();
        this.CD = null;
        this.CF = 0.0f;
        this.CT = null;
        this.CU = 1;
        this.CV = null;
        this.CX = 1;
        this.CG = null;
        this.CH = 0.0f;
        this.xS = 0.0f;
        this.CQ = null;
        this.CS = 0.0f;
        this.type = 0;
    }

    @Override  // androidx.constraintlayout.solver.widgets.ResolutionNode
    public void resolve() {
    }

    public void setType(int v) {
    }

    @Override
    public String toString() {
    }

    public void update() {
        ConstraintAnchor constraintAnchor0 = this.CB.cd();
        if(constraintAnchor0 == null) {
            return;
        }
        if(constraintAnchor0.cd() == this.CB) {
            this.type = 4;
            constraintAnchor0.bX().type = 4;
        }
        int v = this.CB.cb();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor0.bX(), (this.CB.yA != Type.RIGHT && this.CB.yA != Type.BOTTOM ? this.CB.cb() : -v));
    }
}

