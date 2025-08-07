package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;

public class Snapshot {
    static class Connection {
        private ConstraintAnchor Ci;
        private Strength Dd;
        private int De;
        private ConstraintAnchor yB;
        private int yC;

        public Connection(ConstraintAnchor constraintAnchor0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
            this.Ci = constraintWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ci.ca());
            ConstraintAnchor constraintAnchor0 = this.Ci;
            if(constraintAnchor0 != null) {
                this.yB = constraintAnchor0.cd();
                this.yC = this.Ci.cb();
                this.Dd = this.Ci.cc();
                this.De = this.Ci.cf();
                return;
            }
            this.yB = null;
            this.yC = 0;
            this.Dd = Strength.STRONG;
            this.De = 0;
        }
    }

    private int Ag;
    private int Ah;
    private ArrayList Dc;
    private int mHeight;
    private int mWidth;

    public Snapshot(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
        this.Ag = constraintWidget0.getX();
        this.Ah = constraintWidget0.getY();
        this.mWidth = constraintWidget0.getWidth();
        this.mHeight = constraintWidget0.getHeight();
        int v = this.Dc.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Connection)this.Dc.get(v1)).Wwwwwwwwwwwwwwwwwwwwwww(constraintWidget0);
        }
    }
}

