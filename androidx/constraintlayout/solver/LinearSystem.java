package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

public class LinearSystem {
    interface Row {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable arg1);

        SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem arg1, boolean[] arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row arg1);

        SolverVariable bn();

        void clear();

        boolean isEmpty();
    }

    private static final boolean DEBUG;
    private static int POOL_SIZE;
    public static final boolean wG;
    int wH;
    private HashMap wI;
    private Row wJ;
    private int wK;
    private int wL;
    ArrayRow[] wM;
    public boolean wN;
    private boolean[] wO;
    int wP;
    int wQ;
    private int wR;
    private SolverVariable[] wT;
    private int wU;
    private ArrayRow[] wV;
    public static Metrics wW;
    private final Row wX;
    final Cache wo;

    static {
    }

    private String IIlll(int v) {
    }

    private String IIllll(int v) {
    }

    ArrayRow IIlllll(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    float Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
        SolverVariable solverVariable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, Type.UNRESTRICTED);
        return solverVariable0 == null ? 0.0f : solverVariable0.xS;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
        if(this.wM[this.wQ] != null) {
            this.wo.wD.release(this.wM[this.wQ]);
        }
        this.wM[this.wQ] = arrayRow0;
        arrayRow0.wy.xR = this.wQ;
        ++this.wQ;
        arrayRow0.wy.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row linearSystem$Row0) throws Exception {
    }

    public static ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, SolverVariable solverVariable0, SolverVariable solverVariable1, int v, boolean z) {
    }

    public ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    public static ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, SolverVariable solverVariable0, SolverVariable solverVariable1, int v, boolean z) {
    }

    private final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Type solverVariable$Type0) {
        if(this.wI == null) {
            this.wI = new HashMap();
        }
        SolverVariable solverVariable0 = (SolverVariable)this.wI.get(s);
        return solverVariable0 == null ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, solverVariable$Type0) : solverVariable0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row linearSystem$Row0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v, int v1) {
        ArrayRow arrayRow0 = this.br();
        SolverVariable solverVariable2 = this.bs();
        solverVariable2.strength = 0;
        arrayRow0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, solverVariable1, solverVariable2, v);
        if(v1 != 6) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0, ((int)(arrayRow0.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2) * -1.0f)), v1);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, boolean z) {
        ArrayRow arrayRow0 = this.br();
        SolverVariable solverVariable2 = this.bs();
        solverVariable2.strength = 0;
        arrayRow0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, solverVariable1, solverVariable2, 0);
        if(z) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0, ((int)(arrayRow0.wB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2) * -1.0f)), 1);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0);
    }

    private final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Row linearSystem$Row0, boolean z) {
    }

    public static ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, SolverVariable solverVariable0, SolverVariable solverVariable1, int v, float f, SolverVariable solverVariable2, SolverVariable solverVariable3, int v1, boolean z) {
    }

    public static ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, SolverVariable solverVariable0, SolverVariable solverVariable1, int v, boolean z) {
        ArrayRow arrayRow0 = linearSystem0.br();
        arrayRow0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0, solverVariable1, v);
        if(z) {
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0, 1);
        }
        return arrayRow0;
    }

    public static ArrayRow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, float f, boolean z) {
    }

    private SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type solverVariable$Type0, String s) {
    }

    private SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Type solverVariable$Type0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayRow0, v, 0);
    }

    public SolverVariable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
        Metrics metrics0 = LinearSystem.wW;
        if(metrics0 != null) {
            ++metrics0.xk;
        }
        if(this.wP + 1 >= this.wL) {
            this.bp();
        }
        SolverVariable solverVariable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.ERROR, s);
        ++this.wH;
        ++this.wP;
        solverVariable0.id = this.wH;
        solverVariable0.strength = v;
        this.wo.wF[this.wH] = solverVariable0;
        this.wJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable0);
        return solverVariable0;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metrics metrics0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v, float f, SolverVariable solverVariable2, SolverVariable solverVariable3, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, SolverVariable solverVariable2, SolverVariable solverVariable3, float f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SolverVariable solverVariable0, SolverVariable solverVariable1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, ConstraintWidget constraintWidget1, float f, int v) {
    }

    public void bA() {
    }

    public int bB() {
        int v1 = 0;
        for(int v = 0; v < this.wQ; ++v) {
            ArrayRow[] arr_arrayRow = this.wM;
            if(arr_arrayRow[v] != null) {
                v1 += arr_arrayRow[v].bi();
            }
        }
        return v1;
    }

    public int bC() {
    }

    public int bD() {
    }

    void bE() {
    }

    private void bF() {
    }

    public Cache bG() {
        return this.wo;
    }

    public static Metrics bo() {
    }

    private void bp() {
    }

    private void bq() {
        for(int v = 0; true; ++v) {
            ArrayRow[] arr_arrayRow = this.wM;
            if(v >= arr_arrayRow.length) {
                return;
            }
            ArrayRow arrayRow0 = arr_arrayRow[v];
            if(arrayRow0 != null) {
                this.wo.wD.release(arrayRow0);
            }
            this.wM[v] = null;
        }
    }

    public ArrayRow br() {
    }

    public SolverVariable bs() {
        Metrics metrics0 = LinearSystem.wW;
        if(metrics0 != null) {
            ++metrics0.xl;
        }
        if(this.wP + 1 >= this.wL) {
            this.bp();
        }
        SolverVariable solverVariable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.SLACK, null);
        ++this.wH;
        ++this.wP;
        solverVariable0.id = this.wH;
        this.wo.wF[this.wH] = solverVariable0;
        return solverVariable0;
    }

    public SolverVariable bt() {
    }

    Row bu() {
    }

    public void bw() throws Exception {
    }

    private void bx() {
    }

    private void by() {
        this.bF();
        String s = "";
        for(int v = 0; v < this.wQ; ++v) {
            s = s + this.wM[v] + "\n";
        }
        System.out.println(s + this.wJ + "\n");
    }

    void bz() {
    }

    public void reset() {
        for(int v = 0; v < this.wo.wF.length; ++v) {
            SolverVariable solverVariable0 = this.wo.wF[v];
            if(solverVariable0 != null) {
                solverVariable0.reset();
            }
        }
        this.wo.wE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.wT, this.wU);
        this.wU = 0;
        Arrays.fill(this.wo.wF, null);
        HashMap hashMap0 = this.wI;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
        this.wH = 0;
        this.wJ.clear();
        this.wP = 1;
        for(int v1 = 0; v1 < this.wQ; ++v1) {
            this.wM[v1].used = false;
        }
        this.bq();
        this.wQ = 0;
    }
}

