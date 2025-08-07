package androidx.constraintlayout.solver;

public class ArrayRow implements Row {
    private static final boolean DEBUG;
    boolean used;
    private static final float wA;
    public final ArrayLinkedVariables wB;
    boolean wC;
    SolverVariable wy;
    float wz;

    public ArrayRow(Cache cache0) {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v) {
        if(v < 0) {
            this.wz = (float)(v * -1);
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, 1.0f);
            return this;
        }
        this.wz = (float)v;
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, -1.0f);
        return this;
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, int v) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, SolverVariable solverVariable3, float f) {
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, 0.5f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, 0.5f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, -0.5f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, -0.5f);
        this.wz = -f;
        return this;
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, SolverVariable solverVariable0, int v, SolverVariable solverVariable1, int v1, SolverVariable solverVariable2, int v2, SolverVariable solverVariable3, int v3) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, SolverVariable solverVariable3) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, int v) {
    }

    ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v, SolverVariable solverVariable1) {
        this.wz = (float)v;
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, -1.0f);
        return this;
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v) {
        int v1 = 0;
        if(v != 0) {
            if(v < 0) {
                v *= -1;
                v1 = 1;
            }
            this.wz = (float)v;
        }
        if(v1 == 0) {
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, -1.0f);
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, 1.0f);
            return this;
        }
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, 1.0f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, -1.0f);
        return this;
    }

    ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v, float f, SolverVariable solverVariable2, SolverVariable solverVariable3, int v1) {
    }

    ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, float f) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, int v) {
        int v1 = 0;
        if(v != 0) {
            if(v < 0) {
                v *= -1;
                v1 = 1;
            }
            this.wz = (float)v;
        }
        if(v1 == 0) {
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, -1.0f);
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, 1.0f);
            this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, 1.0f);
            return this;
        }
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, 1.0f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, -1.0f);
        this.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, -1.0f);
        return this;
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, SolverVariable solverVariable3, float f) {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, boolean[] arr_z) {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row linearSystem$Row0) {
    }

    int bi() {
        return this.wy == null ? 8 + this.wB.bi() : 12 + this.wB.bi();
    }

    boolean bk() {
        return this.wy != null && (this.wy.xV == Type.UNRESTRICTED || this.wz >= 0.0f);
    }

    String bl() {
    }

    void bm() {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public SolverVariable bn() {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public void clear() {
    }

    @Override  // androidx.constraintlayout.solver.LinearSystem$Row
    public boolean isEmpty() {
    }

    public void reset() {
        this.wy = null;
        this.wB.clear();
        this.wz = 0.0f;
        this.wC = false;
    }

    @Override
    public String toString() {
    }
}

