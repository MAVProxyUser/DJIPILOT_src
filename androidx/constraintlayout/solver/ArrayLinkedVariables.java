package androidx.constraintlayout.solver;

public class ArrayLinkedVariables {
    private static final boolean DEBUG;
    private static final int NONE;
    private int vP;
    private static final boolean wl;
    int wm;
    private final ArrayRow wn;
    private final Cache wo;
    private int wq;
    private SolverVariable wr;
    private int[] wt;
    private int[] wu;
    private float[] wv;
    private int ww;
    private boolean wx;

    ArrayLinkedVariables(ArrayRow arrayRow0, Cache cache0) {
    }

    final float IIllllll(int v) {
    }

    final SolverVariable IIlllllll(int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
        int v = this.vP;
        for(int v1 = 0; v != -1 && v1 < this.wm; ++v1) {
            this.wv[v] /= f;
            v = this.wu[v];
        }
    }

    public final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, LinearSystem linearSystem0) {
        return solverVariable0.xY <= 1;
    }

    public final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, boolean z) {
    }

    SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean[] arr_z, SolverVariable solverVariable0) {
    }

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0, ArrayRow arrayRow1, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0, ArrayRow[] arr_arrayRow) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, float f) {
    }

    final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, float f, boolean z) {
    }

    final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0) {
    }

    boolean bf() {
        int v = this.vP;
        for(int v1 = 0; v != -1 && v1 < this.wm; ++v1) {
            if((this.wv[v] > 0.0f)) {
                return true;
            }
            v = this.wu[v];
        }
        return false;
    }

    void bg() {
        int v = this.vP;
        for(int v1 = 0; v != -1 && v1 < this.wm; ++v1) {
            this.wv[v] *= -1.0f;
            v = this.wu[v];
        }
    }

    SolverVariable bh() {
        SolverVariable solverVariable0 = this.wr;
        if(solverVariable0 == null) {
            int v = this.vP;
            SolverVariable solverVariable1 = null;
            for(int v1 = 0; v != -1 && v1 < this.wm; ++v1) {
                if((this.wv[v] < 0.0f)) {
                    SolverVariable solverVariable2 = this.wo.wF[this.wt[v]];
                    if(solverVariable1 == null || solverVariable1.strength < solverVariable2.strength) {
                        solverVariable1 = solverVariable2;
                    }
                }
                v = this.wu[v];
            }
            return solverVariable1;
        }
        return solverVariable0;
    }

    int bi() {
    }

    public void bj() {
    }

    public final void clear() {
    }

    @Override
    public String toString() {
        int v = this.vP;
        String s = "";
        for(int v1 = 0; v != -1 && v1 < this.wm; ++v1) {
            s = s + " -> " + this.wv[v] + " : " + this.wo.wF[this.wt[v]];
            v = this.wu[v];
        }
        return s;
    }
}

