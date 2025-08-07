package androidx.constraintlayout.solver;

public class Cache {
    Pool wD;
    Pool wE;
    SolverVariable[] wF;

    public Cache() {
        this.wD = new SimplePool(0x100);
        this.wE = new SimplePool(0x100);
        this.wF = new SolverVariable[0x20];
    }
}

