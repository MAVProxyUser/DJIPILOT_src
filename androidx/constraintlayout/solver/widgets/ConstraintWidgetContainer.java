package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import java.util.ArrayList;
import java.util.List;

public class ConstraintWidgetContainer extends WidgetContainer {
    public int BI;
    public int BJ;
    private int BK;
    public boolean BL;
    private boolean BM;
    private boolean BN;
    int BO;
    private static final boolean Bj;
    private static final boolean Bk;
    static final boolean Bl;
    protected LinearSystem Bm;
    private Snapshot Bn;
    int Bo;
    int Bp;
    int Bq;
    int Br;
    int Bs;
    int Bt;
    ChainHead[] Bu;
    ChainHead[] Bv;
    public List Bw;
    public boolean Bx;
    public boolean By;
    public boolean Bz;
    private static final boolean DEBUG;
    private static final int MAX_ITERATIONS;
    private boolean qe;

    public ConstraintWidgetContainer() {
    }

    public ConstraintWidgetContainer(int v, int v1) {
    }

    public ConstraintWidgetContainer(int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void IIl(int v) {
        super.IIl(v);
        int v1 = this.Df.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            ((ConstraintWidget)this.Df.get(v2)).IIl(v);
        }
    }

    public void Kkkkkkkkkkkkkkk(boolean z) {
    }

    public boolean QQOOOO(int v) {
    }

    public void Wwwwwwww(int v, int v1) {
        if(this.Ac[0] != DimensionBehaviour.WRAP_CONTENT && this.zt != null) {
            this.zt.Sssssss(v);
        }
        if(this.Ac[1] != DimensionBehaviour.WRAP_CONTENT && this.zu != null) {
            this.zu.Sssssss(v1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, boolean[] arr_z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metrics metrics0) {
    }

    public ArrayList co() {
    }

    public ArrayList cp() {
    }

    public boolean cv() {
    }

    public void dA() {
    }

    public void dB() {
        ResolutionAnchor resolutionAnchor0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT).bX();
        ResolutionAnchor resolutionAnchor1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP).bX();
        resolutionAnchor0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
        resolutionAnchor1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, 0.0f);
    }

    public void dC() {
    }

    public void dD() {
    }

    public void dE() {
    }

    public LinearSystem dF() {
    }

    private void dG() {
        this.Bs = 0;
        this.Bt = 0;
    }

    public List dH() {
    }

    public boolean dw() {
    }

    public boolean dx() {
    }

    public boolean dy() {
        return this.qe;
    }

    @Override  // androidx.constraintlayout.solver.widgets.WidgetContainer
    public void dz() {
    }

    public int getOptimizationLevel() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String getType() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.WidgetContainer
    public void reset() {
    }

    public void setOptimizationLevel(int v) {
    }

    public void setPadding(int v, int v1, int v2, int v3) {
        this.Bo = v;
        this.Bp = v1;
        this.Bq = v2;
        this.Br = v3;
    }
}

