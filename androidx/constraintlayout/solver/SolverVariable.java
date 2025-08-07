package androidx.constraintlayout.solver;

public class SolverVariable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type CONSTANT;
        public static final enum Type ERROR;
        public static final enum Type SLACK;
        public static final enum Type UNKNOWN;
        public static final enum Type UNRESTRICTED;
        private static final Type[] ya;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    public int id;
    private String mName;
    public int strength;
    private static final boolean xD;
    public static final int xE;
    public static final int xF;
    public static final int xG;
    public static final int xH;
    public static final int xI;
    public static final int xJ;
    public static final int xK;
    public static final int xL;
    private static int xM;
    private static int xN;
    private static int xO;
    private static int xP;
    private static int xQ;
    int xR;
    public float xS;
    static final int xT;
    float[] xU;
    Type xV;
    ArrayRow[] xW;
    int xX;
    public int xY;

    static {
    }

    public SolverVariable(Type solverVariable$Type0, String s) {
    }

    public SolverVariable(String s, Type solverVariable$Type0) {
        this.id = -1;
        this.xR = -1;
        this.strength = 0;
        this.xU = new float[7];
        this.xW = new ArrayRow[8];
        this.xX = 0;
        this.xY = 0;
        this.mName = s;
        this.xV = solverVariable$Type0;
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayRow arrayRow0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type solverVariable$Type0, String s) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type solverVariable$Type0, String s) {
    }

    static void bH() {
        ++SolverVariable.xN;
    }

    void bI() {
    }

    String bJ() {
        String s = this + "[";
        int v1 = 0;
        int v2 = 1;
        for(int v = 0; v < this.xU.length; ++v) {
            String s1 = s + this.xU[v];
            float[] arr_f = this.xU;
            if((arr_f[v] > 0.0f)) {
                v1 = 0;
            }
            else if((arr_f[v] < 0.0f)) {
                v1 = 1;
            }
            if(this.xU[v] != 0.0f) {
                v2 = 0;
            }
            s = v >= this.xU.length - 1 ? s1 + "] " : s1 + ", ";
        }
        if(v1 != 0) {
            s = s + " (-)";
        }
        return v2 == 0 ? s : s + " (*)";
    }

    public String getName() {
    }

    public void reset() {
    }

    public void setName(String s) {
        this.mName = s;
    }

    @Override
    public String toString() {
    }

    class androidx.constraintlayout.solver.SolverVariable.1 {
        static final int[] xZ;

        static {
        }
    }

}

