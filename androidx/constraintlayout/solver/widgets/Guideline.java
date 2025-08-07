package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;

public class Guideline extends ConstraintWidget {
    public static final int Ca;
    public static final int Cb;
    public static final int Cd;
    public static final int Ce;
    protected float Cf;
    protected int Cg;
    protected int Ch;
    private ConstraintAnchor Ci;
    private boolean Cj;
    private int Ck;
    private Rectangle Cl;
    private int Cm;
    public static final int HORIZONTAL;
    public static final int VERTICAL;
    private int mOrientation;

    public Guideline() {
        this.Cf = -1.0f;
        this.Cg = -1;
        this.Ch = -1;
        this.Ci = this.zM;
        this.mOrientation = 0;
        this.Cj = false;
        this.Ck = 0;
        this.Cl = new Rectangle();
        this.Cm = 8;
        this.zZ.clear();
        this.zZ.add(this.Ci);
        for(int v = 0; v < this.zY.length; ++v) {
            this.zY[v] = this.Ci;
        }
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void IIl(int v) {
    }

    public void Kkkkkkkkkkkkkk(boolean z) {
    }

    public void QQO(int v) {
    }

    public void Sssssssss(int v) {
        if(v > -1) {
            this.Cf = -1.0f;
            this.Cg = -1;
            this.Ch = v;
        }
    }

    public void Ssssssssss(int v) {
    }

    public void Sssssssssss(int v) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public ConstraintAnchor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0) {
        switch(androidx.constraintlayout.solver.widgets.Guideline.1.yI[constraintAnchor$Type0.ordinal()]) {
            case 1: 
            case 2: {
                if(this.mOrientation != 1) {
                    throw new AssertionError(constraintAnchor$Type0.name());
                }
                return this.Ci;
            }
            case 3: 
            case 4: {
                if(this.mOrientation == 0) {
                    return this.Ci;
                }
                throw new AssertionError(constraintAnchor$Type0.name());
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                return null;
            }
            default: {
                throw new AssertionError(constraintAnchor$Type0.name());
            }
        }
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public boolean bK() {
    }

    public int dK() {
    }

    public Rectangle dL() {
    }

    public ConstraintAnchor dM() {
    }

    public float dN() {
    }

    public int dO() {
    }

    public int dP() {
    }

    void dQ() {
        float f = ((float)this.getX()) / ((float)this.cH().getWidth());
        if(this.mOrientation == 0) {
            f = ((float)this.getY()) / ((float)this.cH().getHeight());
        }
        this.Wwwwwwwwwwwwwwwwwwwwww(f);
    }

    void dR() {
    }

    void dS() {
        int v = this.cH().getWidth() - this.getX();
        if(this.mOrientation == 0) {
            v = this.cH().getHeight() - this.getY();
        }
        this.Sssssssss(v);
    }

    public void dT() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public ArrayList dg() {
    }

    public int getOrientation() {
    }

    @Override  // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public String getType() {
        return "Guideline";
    }

    public void setOrientation(int v) {
    }

    class androidx.constraintlayout.solver.widgets.Guideline.1 {
        static final int[] yI;

        static {
        }
    }

}

