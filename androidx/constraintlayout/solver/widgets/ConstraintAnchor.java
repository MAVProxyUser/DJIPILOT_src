package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashSet;

public class ConstraintAnchor {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ConnectionType extends Enum {
        public static final enum ConnectionType RELAXED;
        public static final enum ConnectionType STRICT;
        private static final ConnectionType[] yJ;

        static {
        }

        private ConnectionType(String s, int v) {
        }

        public static ConnectionType valueOf(String s) {
        }

        public static ConnectionType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Strength extends Enum {
        public static final enum Strength NONE;
        public static final enum Strength STRONG;
        public static final enum Strength WEAK;
        private static final Strength[] yK;

        static {
        }

        private Strength(String s, int v) {
        }

        public static Strength valueOf(String s) {
        }

        public static Strength[] values() {
        }
    }

    public static enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y;

    }

    final Type yA;
    ConstraintAnchor yB;
    public int yC;
    int yD;
    private Strength yE;
    private ConnectionType yF;
    private int yG;
    SolverVariable yH;
    private static final boolean yt;
    private ResolutionAnchor yu;
    public static final int yv;
    public static final int yw;
    public static final int yx;
    private static final int yy;
    final ConstraintWidget yz;

    public ConstraintAnchor(ConstraintWidget constraintWidget0, Type constraintAnchor$Type0) {
    }

    public void O00000000(int v) {
    }

    public void O000000000(int v) {
        if(this.isConnected()) {
            this.yC = v;
        }
    }

    public void O0000000000(int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, HashSet hashSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cache cache0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionType constraintAnchor$ConnectionType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Strength constraintAnchor$Strength0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, int v, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, int v, int v1, Strength constraintAnchor$Strength0, int v2, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, int v, Strength constraintAnchor$Strength0, int v1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, ConstraintAnchor constraintAnchor0) {
    }

    public ResolutionAnchor bX() {
    }

    public SolverVariable bY() {
    }

    public ConstraintWidget bZ() {
        return this.yz;
    }

    public Type ca() {
    }

    public int cb() {
    }

    public Strength cc() {
    }

    public ConstraintAnchor cd() {
    }

    public ConnectionType ce() {
    }

    public int cf() {
    }

    public boolean cg() {
        switch(this.yA) {
            case LEFT: 
            case RIGHT: 
            case TOP: 
            case BOTTOM: {
                return true;
            }
            case CENTER: 
            case BASELINE: 
            case CENTER_X: 
            case CENTER_Y: 
            case NONE: {
                return false;
            }
            default: {
                throw new AssertionError(this.yA.name());
            }
        }
    }

    public boolean ch() {
    }

    public int ci() {
    }

    public int cj() {
        switch(this.yA) {
            case CENTER: 
            case LEFT: 
            case RIGHT: 
            case TOP: 
            case BOTTOM: {
                return 2;
            }
            case BASELINE: {
                return 1;
            }
            case CENTER_X: 
            case CENTER_Y: 
            case NONE: {
                return 0;
            }
            default: {
                throw new AssertionError(this.yA.name());
            }
        }
    }

    public final ConstraintAnchor ck() {
    }

    public boolean isConnected() {
    }

    public void reset() {
    }

    @Override
    public String toString() {
    }
}

