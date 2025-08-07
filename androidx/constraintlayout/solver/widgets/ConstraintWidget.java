package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

public class ConstraintWidget {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ContentAlignment extends Enum {
        public static final enum ContentAlignment BEGIN;
        public static final enum ContentAlignment BOTTOM;
        private static final ContentAlignment[] Bh;
        public static final enum ContentAlignment END;
        public static final enum ContentAlignment LEFT;
        public static final enum ContentAlignment MIDDLE;
        public static final enum ContentAlignment RIGHT;
        public static final enum ContentAlignment TOP;
        public static final enum ContentAlignment VERTICAL_MIDDLE;

        static {
        }

        private ContentAlignment(String s, int v) {
        }

        public static ContentAlignment valueOf(String s) {
        }

        public static ContentAlignment[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DimensionBehaviour extends Enum {
        private static final DimensionBehaviour[] Bi;
        public static final enum DimensionBehaviour FIXED;
        public static final enum DimensionBehaviour MATCH_CONSTRAINT;
        public static final enum DimensionBehaviour MATCH_PARENT;
        public static final enum DimensionBehaviour WRAP_CONTENT;

        static {
            DimensionBehaviour.FIXED = new DimensionBehaviour("FIXED", 0);
            DimensionBehaviour.WRAP_CONTENT = new DimensionBehaviour("WRAP_CONTENT", 1);
            DimensionBehaviour.MATCH_CONSTRAINT = new DimensionBehaviour("MATCH_CONSTRAINT", 2);
            DimensionBehaviour.MATCH_PARENT = new DimensionBehaviour("MATCH_PARENT", 3);
            DimensionBehaviour.Bi = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.WRAP_CONTENT, DimensionBehaviour.MATCH_CONSTRAINT, DimensionBehaviour.MATCH_PARENT};
        }

        private DimensionBehaviour(String s, int v) {
        }

        public static DimensionBehaviour valueOf(String s) {
        }

        public static DimensionBehaviour[] values() {
        }
    }

    private String AA;
    private String AB;
    int AD;
    int AE;
    int AH;
    int AI;
    boolean AJ;
    boolean AK;
    boolean AM;
    boolean AN;
    boolean AQ;
    boolean AR;
    boolean AT;
    boolean AU;
    boolean AW;
    int AX;
    int AY;
    boolean AZ;
    static final int Aa;
    static final int Ab;
    protected DimensionBehaviour[] Ac;
    ConstraintWidget Ad;
    protected float Ae;
    protected int Af;
    protected int Ag;
    protected int Ah;
    int Ai;
    int Aj;
    private int Ak;
    private int Al;
    private int Am;
    private int An;
    protected int Ao;
    protected int Ap;
    int Aq;
    protected int Ar;
    private int As;
    private int At;
    public static float Au;
    float Av;
    float Aw;
    private Object Ax;
    private int Ay;
    private int Az;
    boolean Ba;
    float[] Bb;
    protected ConstraintWidget[] Bc;
    protected ConstraintWidget[] Bd;
    ConstraintWidget Be;
    ConstraintWidget Bf;
    public static final int GONE;
    public static final int HORIZONTAL;
    public static final int INVISIBLE;
    public static final int UNKNOWN;
    public static final int VERTICAL;
    public static final int VISIBLE;
    protected int hq;
    int mHeight;
    int mWidth;
    float zA;
    int zB;
    int zC;
    float zD;
    boolean zE;
    boolean zF;
    int zG;
    float zH;
    ConstraintWidgetGroup zI;
    private int[] zJ;
    private float zK;
    ConstraintAnchor zL;
    ConstraintAnchor zM;
    ConstraintAnchor zN;
    ConstraintAnchor zO;
    ConstraintAnchor zP;
    ConstraintAnchor zQ;
    ConstraintAnchor zR;
    ConstraintAnchor zS;
    protected static final int zT;
    protected static final int zU;
    protected static final int zV;
    protected static final int zW;
    protected static final int zX;
    protected ConstraintAnchor[] zY;
    protected ArrayList zZ;
    private static final boolean zd;
    protected static final int ze;
    protected static final int zf;
    public static final int zg;
    public static final int zi;
    public static final int zj;
    public static final int zk;
    public static final int zl;
    public static final int zm;
    public static final int zn;
    public static final int zo;
    public int zp;
    public int zq;
    private static final int zr;
    ResolutionDimension zt;
    ResolutionDimension zu;
    int zv;
    int zw;
    int[] zx;
    int zy;
    int zz;

    static {
    }

    public ConstraintWidget() {
    }

    public ConstraintWidget(int v, int v1) {
    }

    public ConstraintWidget(int v, int v1, int v2, int v3) {
    }

    public void IIl(int v) {
    }

    public void Kkkkkkkkkkkkkkkk(boolean z) {
    }

    public void Kkkkkkkkkkkkkkkkk(boolean z) {
    }

    public float O0(int v) {
    }

    public int O00(int v) {
        if(v == 0) {
            return this.getWidth();
        }
        return v == 1 ? this.getHeight() : 0;
    }

    public void OO0(int v) {
    }

    public void OO00(int v) {
    }

    int OO000(int v) {
    }

    public void OO0000(int v) {
    }

    public void OO00000(int v) {
    }

    public void OO000000(int v) {
    }

    public void OO0000000(int v) {
        this.Am = v;
    }

    public void OO00000000(int v) {
    }

    public void OO000000000(int v) {
    }

    private boolean QQOOOOO(int v) {
    }

    public DimensionBehaviour QQOOOOOO(int v) {
        if(v == 0) {
            return this.dq();
        }
        return v == 1 ? this.dr() : null;
    }

    public void QQOOOOOOO(int v) {
    }

    public void QQOOOOOOOO(int v) {
    }

    public void QQOOOOOOOOO(int v) {
    }

    void Wwwwwwwww(int v, int v1) {
        if(v1 == 0) {
            this.Ai = v;
            return;
        }
        if(v1 == 1) {
            this.Aj = v;
        }
    }

    public void Wwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwww(int v, int v1) {
        this.Ao = v;
        this.Ap = v1;
    }

    public void Wwwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0) {
        ConstraintWidget constraintWidget1;
        int v12;
        SolverVariable solverVariable11;
        LinearSystem linearSystem1;
        boolean z13;
        SolverVariable solverVariable10;
        SolverVariable solverVariable9;
        SolverVariable solverVariable8;
        SolverVariable solverVariable7;
        boolean z11;
        boolean z9;
        int v10;
        int v9;
        int v8;
        int v7;
        int v6;
        SolverVariable solverVariable5;
        boolean z6;
        boolean z5;
        boolean z4;
        boolean z3;
        boolean z2;
        boolean z;
        SolverVariable solverVariable0 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zL);
        SolverVariable solverVariable1 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zN);
        SolverVariable solverVariable2 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zM);
        SolverVariable solverVariable3 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zO);
        SolverVariable solverVariable4 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zP);
        ConstraintWidget constraintWidget0 = this.Ad;
        if(constraintWidget0 == null) {
            z = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        else {
            z = constraintWidget0.Ac[0] == DimensionBehaviour.WRAP_CONTENT;
            boolean z1 = this.Ad != null && this.Ad.Ac[1] == DimensionBehaviour.WRAP_CONTENT;
            if(this.QQOOOOO(0)) {
                ((ConstraintWidgetContainer)this.Ad).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 0);
                z2 = true;
            }
            else {
                z2 = this.ds();
            }
            if(this.QQOOOOO(1)) {
                ((ConstraintWidgetContainer)this.Ad).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, 1);
                z3 = true;
            }
            else {
                z3 = this.du();
            }
            if((z) && this.Az != 8 && this.zL.yB == null && this.zN.yB == null) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zN), solverVariable1, 0, 1);
            }
            if((z1) && this.Az != 8 && this.zM.yB == null && this.zO.yB == null && this.zP == null) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zO), solverVariable3, 0, 1);
            }
            z4 = z1;
            z5 = z2;
            z6 = z3;
        }
        int v = this.mWidth;
        int v1 = this.hq;
        if(v < v1) {
            v = v1;
        }
        int v2 = this.mHeight;
        int v3 = this.Ar;
        if(v2 < v3) {
            v2 = v3;
        }
        boolean z7 = this.Ac[0] != DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z8 = this.Ac[1] != DimensionBehaviour.MATCH_CONSTRAINT;
        this.zG = this.Af;
        this.zH = this.Ae;
        int v4 = this.zv;
        int v5 = this.zw;
        if(((this.Ae > 0.0f)) && this.Az != 8) {
            solverVariable5 = solverVariable4;
            if(this.Ac[0] == DimensionBehaviour.MATCH_CONSTRAINT && v4 == 0) {
                v4 = 3;
            }
            if(this.Ac[1] == DimensionBehaviour.MATCH_CONSTRAINT && v5 == 0) {
                v5 = 3;
            }
            if(this.Ac[0] == DimensionBehaviour.MATCH_CONSTRAINT && this.Ac[1] == DimensionBehaviour.MATCH_CONSTRAINT && v4 == 3 && v5 == 3) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, z4, z7, z8);
                goto label_78;
            }
            else {
                if(this.Ac[0] == DimensionBehaviour.MATCH_CONSTRAINT && v4 == 3) {
                    this.zG = 0;
                    v6 = (int)(this.zH * ((float)this.mHeight));
                    if(this.Ac[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
                        v7 = v2;
                        v8 = v5;
                        v9 = 4;
                        v10 = 0;
                        goto label_90;
                    }
                    v9 = 3;
                }
                else {
                    if(this.Ac[1] == DimensionBehaviour.MATCH_CONSTRAINT && v5 == 3) {
                        this.zG = 1;
                        if(this.Af == -1) {
                            this.zH = 1.0f / this.zH;
                        }
                        v7 = (int)(this.zH * ((float)this.mWidth));
                        v9 = v4;
                        v6 = v;
                        if(this.Ac[0] == DimensionBehaviour.MATCH_CONSTRAINT) {
                            goto label_81;
                        }
                        v8 = 4;
                        v10 = 0;
                        goto label_90;
                    }
                label_78:
                    v9 = v4;
                    v6 = v;
                }
                v7 = v2;
            label_81:
                v8 = v5;
                v10 = 1;
            }
        }
        else {
            solverVariable5 = solverVariable4;
            v9 = v4;
            v6 = v;
            v7 = v2;
            v8 = v5;
            v10 = 0;
        }
    label_90:
        int[] arr_v = this.zx;
        arr_v[0] = v9;
        arr_v[1] = v8;
        if(v10 == 0) {
            z9 = false;
        }
        else {
            switch(this.zG) {
                case -1: 
                case 0: {
                    z9 = true;
                    break;
                }
                default: {
                    z9 = false;
                }
            }
        }
        boolean z10 = this.Ac[0] == DimensionBehaviour.WRAP_CONTENT && ((this instanceof ConstraintWidgetContainer));
        int v11 = this.zS.isConnected() ^ 1;
        if(this.zp == 2) {
            solverVariable9 = solverVariable2;
            solverVariable10 = solverVariable1;
            z11 = z4;
            solverVariable7 = solverVariable5;
            solverVariable8 = solverVariable3;
        }
        else {
            SolverVariable solverVariable6 = this.Ad == null ? null : linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zN);
            z11 = z4;
            solverVariable7 = solverVariable5;
            solverVariable8 = solverVariable3;
            solverVariable9 = solverVariable2;
            solverVariable10 = solverVariable1;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0, z, (this.Ad == null ? null : linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zL)), solverVariable6, this.Ac[0], z10, this.zL, this.zN, this.Ag, v6, this.hq, this.zJ[0], this.Av, z9, z5, v9, this.zy, this.zz, this.zA, ((boolean)v11));
        }
        if(this.zq == 2) {
            return;
        }
        boolean z12 = this.Ac[1] == DimensionBehaviour.WRAP_CONTENT && ((this instanceof ConstraintWidgetContainer));
        if(v10 == 0) {
            z13 = false;
        }
        else {
            switch(this.zG) {
                case -1: 
                case 1: {
                    z13 = true;
                    break;
                }
                default: {
                    z13 = false;
                }
            }
        }
        if(this.Aq > 0) {
            if(this.zP.bX().state == 1) {
                linearSystem1 = linearSystem0;
                this.zP.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem1);
                goto label_143;
            }
            linearSystem1 = linearSystem0;
            solverVariable11 = solverVariable9;
            linearSystem1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable7, solverVariable11, this.de(), 6);
            if(this.zP.yB == null) {
                v12 = v11;
            }
            else {
                linearSystem1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable7, linearSystem1.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zP.yB), 0, 6);
                v12 = 0;
            }
        }
        else {
            linearSystem1 = linearSystem0;
        label_143:
            solverVariable11 = solverVariable9;
            v12 = v11;
        }
        SolverVariable solverVariable12 = this.Ad == null ? null : linearSystem1.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zO);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0, z11, (this.Ad == null ? null : linearSystem1.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.zM)), solverVariable12, this.Ac[1], z12, this.zM, this.zO, this.Ah, v7, this.Ar, this.zJ[1], this.Aw, z13, z6, v8, this.zB, this.zC, this.zD, ((boolean)v12));
        if(v10 == 0) {
            constraintWidget1 = this;
        }
        else {
            constraintWidget1 = this;
            if(constraintWidget1.zG == 1) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable8, solverVariable11, solverVariable10, solverVariable0, constraintWidget1.zH, 6);
            }
            else {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable10, solverVariable0, solverVariable8, solverVariable11, constraintWidget1.zH, 6);
            }
        }
        if(constraintWidget1.zS.isConnected()) {
            int v13 = constraintWidget1.zS.cb();
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget1, constraintWidget1.zS.cd().bZ(), ((float)Math.toRadians(constraintWidget1.zK + 90.0f)), v13);
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, float f) {
        this.zw = v;
        this.zB = v1;
        this.zC = v2;
        this.zD = f;
        if(((f < 1.0f)) && this.zw == 0) {
            this.zw = 2;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Cache cache0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour constraintWidget$DimensionBehaviour0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, boolean z, SolverVariable solverVariable0, SolverVariable solverVariable1, DimensionBehaviour constraintWidget$DimensionBehaviour0, boolean z1, ConstraintAnchor constraintAnchor0, ConstraintAnchor constraintAnchor1, int v, int v1, int v2, int v3, float f, boolean z2, boolean z3, int v4, int v5, int v6, float f1, boolean z4) {
        SolverVariable solverVariable10;
        int v29;
        int v28;
        boolean z11;
        SolverVariable solverVariable14;
        SolverVariable solverVariable13;
        SolverVariable solverVariable12;
        boolean z8;
        int v26;
        int v25;
        int v24;
        SolverVariable solverVariable11;
        int v23;
        int v22;
        int v21;
        SolverVariable solverVariable9;
        SolverVariable solverVariable8;
        int v20;
        int v19;
        int v18;
        int v17;
        int v16;
        SolverVariable solverVariable7;
        SolverVariable solverVariable6;
        int v15;
        int v14;
        int v13;
        int v12;
        int v11;
        int v10;
        SolverVariable solverVariable2 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor0);
        SolverVariable solverVariable3 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor1);
        SolverVariable solverVariable4 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor0.cd());
        SolverVariable solverVariable5 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor1.cd());
        if((linearSystem0.wN) && constraintAnchor0.bX().state == 1 && constraintAnchor1.bX().state == 1) {
            if(LinearSystem.bo() != null) {
                Metrics metrics0 = LinearSystem.bo();
                ++metrics0.xq;
            }
            constraintAnchor0.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
            constraintAnchor1.bX().Wwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0);
            if(!z3 && (z)) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, solverVariable3, 0, 6);
            }
            return;
        }
        if(LinearSystem.bo() != null) {
            Metrics metrics1 = LinearSystem.bo();
            ++metrics1.xA;
        }
        boolean z5 = constraintAnchor0.isConnected();
        boolean z6 = constraintAnchor1.isConnected();
        boolean z7 = this.zS.isConnected();
        int v7 = z5 ? 1 : 0;
        if(z6) {
            ++v7;
        }
        if(z7) {
            ++v7;
        }
        int v8 = z2 ? 3 : v4;
        int v9 = androidx.constraintlayout.solver.widgets.ConstraintWidget.1.Bg[constraintWidget$DimensionBehaviour0.ordinal()];
        switch(v9) {
            case 1: 
            case 2: {
                v10 = 0;
                break;
            }
            default: {
                if(v9 != 4) {
                    v10 = 0;
                }
                else if(v8 == 4) {
                    v10 = 0;
                }
                else {
                    v10 = 1;
                }
            }
        }
        if(this.Az == 8) {
            v11 = 0;
            v12 = 0;
        }
        else {
            v12 = v10;
            v11 = v1;
        }
        if(z4) {
            if(!z5 && !z6 && !z7) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, v);
            }
            else if((z5) && !z6) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable4, constraintAnchor0.cb(), 6);
            }
        }
        if(v12 == 0) {
            if(z1) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, 0, 3);
                if(v2 > 0) {
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v2, 6);
                }
                if(v3 < 0x7FFFFFFF) {
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v3, 6);
                }
            }
            else {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v11, 6);
            }
            v13 = v6;
            v14 = v8;
            v15 = v7;
            solverVariable6 = solverVariable5;
            solverVariable7 = solverVariable4;
            v16 = v5;
        }
        else {
            if(v5 == -2) {
                v13 = v6;
                v17 = v11;
            }
            else {
                v17 = v5;
                v13 = v6;
            }
            if(v13 == -2) {
                v13 = v11;
            }
            if(v17 > 0) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v17, 6);
                v11 = Math.max(v11, v17);
            }
            if(v13 > 0) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v13, 6);
                v11 = Math.min(v11, v13);
            }
            if(v8 == 1) {
                if(z) {
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v11, 6);
                    v14 = 1;
                    v15 = v7;
                    solverVariable6 = solverVariable5;
                    solverVariable7 = solverVariable4;
                    v18 = v12;
                    v19 = v11;
                    v20 = v17;
                    goto label_121;
                }
                if(z3) {
                    v18 = v12;
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v11, 4);
                }
                else {
                    v18 = v12;
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, v11, 1);
                }
                goto label_115;
            }
            else {
                v18 = v12;
                if(v8 == 2) {
                    if(constraintAnchor0.ca() != Type.TOP && constraintAnchor0.ca() != Type.BOTTOM) {
                        solverVariable8 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT));
                        solverVariable9 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT));
                    }
                    else {
                        solverVariable8 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP));
                        solverVariable9 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.Ad.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM));
                    }
                    v14 = 2;
                    solverVariable7 = solverVariable4;
                    v19 = v11;
                    v15 = v7;
                    v20 = v17;
                    solverVariable6 = solverVariable5;
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearSystem0.br().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, solverVariable9, solverVariable8, f1));
                    v21 = 0;
                    goto label_122;
                }
            label_115:
                v14 = v8;
                v15 = v7;
                v20 = v17;
                solverVariable6 = solverVariable5;
                solverVariable7 = solverVariable4;
                v19 = v11;
            label_121:
                v21 = v18;
            }
        label_122:
            if(v21 != 0 && v15 != 2 && !z2) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, (v13 <= 0 ? Math.max(v20, v19) : Math.min(v13, Math.max(v20, v19))), 6);
                v16 = v20;
                v12 = 0;
            }
            else {
                v16 = v20;
                v12 = v21;
            }
        }
        if((z4) && !z3) {
            if((z5) || (z6) || (z7)) {
                if(!z5 || (z6)) {
                    if(!z5 && (z6)) {
                        linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable6, -constraintAnchor1.cb(), 6);
                        if(z) {
                            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable0, 0, 5);
                        }
                        solverVariable10 = solverVariable3;
                    }
                    else if((z5) && (z6)) {
                        if(v12 == 0) {
                            solverVariable11 = solverVariable7;
                            v24 = 1;
                        label_191:
                            v26 = 5;
                            v25 = 0;
                        }
                        else {
                            if((z) && v2 == 0) {
                                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable2, 0, 6);
                            }
                            if(v14 == 0) {
                                if(v13 <= 0 && v16 <= 0) {
                                    v22 = 6;
                                    v23 = 0;
                                }
                                else {
                                    v22 = 4;
                                    v23 = 1;
                                }
                                solverVariable11 = solverVariable7;
                                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable11, constraintAnchor0.cb(), v22);
                                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable6, -constraintAnchor1.cb(), v22);
                                v24 = v13 > 0 || v16 > 0 ? 1 : 0;
                                v25 = v23;
                                v26 = 5;
                                goto label_193;
                            }
                            solverVariable11 = solverVariable7;
                            if(v14 == 1) {
                                v24 = 1;
                                v26 = 6;
                                v25 = 1;
                                goto label_193;
                            }
                            if(v14 == 3) {
                                int v27 = (z2) || this.zG == -1 || v13 > 0 ? 4 : 6;
                                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable11, constraintAnchor0.cb(), v27);
                                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable3, solverVariable6, -constraintAnchor1.cb(), v27);
                                v24 = 1;
                                v26 = 5;
                                v25 = 1;
                                goto label_193;
                            }
                            v24 = 0;
                            goto label_191;
                        }
                    label_193:
                        if(v24 == 0) {
                            solverVariable13 = solverVariable11;
                            solverVariable12 = solverVariable6;
                            solverVariable14 = solverVariable3;
                        label_216:
                            z11 = z;
                            z8 = z11;
                            v28 = 5;
                        }
                        else {
                            z8 = true;
                            solverVariable12 = solverVariable6;
                            solverVariable13 = solverVariable11;
                            solverVariable14 = solverVariable3;
                            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable11, constraintAnchor0.cb(), f, solverVariable6, solverVariable3, constraintAnchor1.cb(), v26);
                            boolean z9 = constraintAnchor0.yB.yz instanceof Barrier;
                            boolean z10 = constraintAnchor1.yB.yz instanceof Barrier;
                            if((z9) && !z10) {
                                z8 = z;
                                z11 = true;
                                v28 = 5;
                                v29 = 6;
                                goto label_220;
                            }
                            if((z9) || !z10) {
                                goto label_216;
                            }
                            z11 = z;
                            v28 = 6;
                        }
                        v29 = 5;
                    label_220:
                        if(v25 != 0) {
                            v28 = 6;
                            v29 = 6;
                        }
                        if(v12 == 0 && (z8) || v25 != 0) {
                            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable13, constraintAnchor0.cb(), v28);
                        }
                        if(v12 == 0 && (z11) || v25 != 0) {
                            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable14, solverVariable12, -constraintAnchor1.cb(), v29);
                        }
                        if(z) {
                            solverVariable10 = solverVariable14;
                            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable0, 0, 6);
                        }
                        else {
                            solverVariable10 = solverVariable14;
                        }
                    }
                    else {
                        solverVariable10 = solverVariable3;
                    }
                }
                else if(z) {
                    linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, solverVariable3, 0, 5);
                    solverVariable10 = solverVariable3;
                }
                else {
                    solverVariable10 = solverVariable3;
                }
            }
            else if(z) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, solverVariable3, 0, 5);
                solverVariable10 = solverVariable3;
            }
            else {
                solverVariable10 = solverVariable3;
            }
            if(z) {
                linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, solverVariable10, 0, 6);
            }
            return;
        }
        if(v15 < 2 && (z)) {
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable2, solverVariable0, 0, 6);
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(solverVariable1, solverVariable3, 0, 6);
        }
    }

    public ConstraintAnchor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearSystem linearSystem0, String s) {
        this.AA = s;
        SolverVariable solverVariable0 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zL);
        SolverVariable solverVariable1 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zM);
        SolverVariable solverVariable2 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zN);
        SolverVariable solverVariable3 = linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zO);
        solverVariable0.setName(s + ".left");
        solverVariable1.setName(s + ".top");
        solverVariable2.setName(s + ".right");
        solverVariable3.setName(s + ".bottom");
        if(this.Aq > 0) {
            linearSystem0.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.zP).setName(s + ".baseline");
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, int v) {
        switch(androidx.constraintlayout.solver.widgets.ConstraintWidget.1.yI[constraintAnchor$Type0.ordinal()]) {
            case 1: {
                this.zL.yD = v;
                return;
            }
            case 2: {
                this.zM.yD = v;
                return;
            }
            case 3: {
                this.zN.yD = v;
                return;
            }
            case 4: {
                this.zO.yD = v;
                return;
            }
            default: {
                return;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, ConstraintWidget constraintWidget0, Type constraintAnchor$Type1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, ConstraintWidget constraintWidget0, Type constraintAnchor$Type1, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, ConstraintWidget constraintWidget0, Type constraintAnchor$Type1, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, ConstraintWidget constraintWidget0, Type constraintAnchor$Type1, int v, Strength constraintAnchor$Strength0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type constraintAnchor$Type0, ConstraintWidget constraintWidget0, Type constraintAnchor$Type1, int v, Strength constraintAnchor$Strength0, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, ConstraintAnchor constraintAnchor1, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, ConstraintAnchor constraintAnchor1, int v, int v1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintAnchor0, constraintAnchor1, v, Strength.STRONG, v1);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintAnchor constraintAnchor0, ConstraintAnchor constraintAnchor1, int v, Strength constraintAnchor$Strength0, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour constraintWidget$DimensionBehaviour0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintWidget constraintWidget0, float f, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.CENTER, constraintWidget0, Type.CENTER, v, 0);
        this.zK = f;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2, boolean z3) {
    }

    public boolean bK() {
    }

    public void bM() {
    }

    public boolean cA() {
    }

    public ResolutionDimension cB() {
    }

    public ResolutionDimension cC() {
    }

    private void cD() {
        this.zZ.add(this.zL);
        this.zZ.add(this.zM);
        this.zZ.add(this.zN);
        this.zZ.add(this.zO);
        this.zZ.add(this.zQ);
        this.zZ.add(this.zR);
        this.zZ.add(this.zS);
        this.zZ.add(this.zP);
    }

    public boolean cE() {
    }

    public boolean cF() {
        ConstraintWidget constraintWidget0 = this.cH();
        if(constraintWidget0 == null) {
            return false;
        }
        while(constraintWidget0 != null) {
            if((constraintWidget0 instanceof ConstraintWidgetContainer)) {
                return true;
            }
            constraintWidget0 = constraintWidget0.cH();
        }
        return false;
    }

    public WidgetContainer cG() {
    }

    public ConstraintWidget cH() {
    }

    public boolean cI() {
    }

    public boolean cJ() {
    }

    public String cK() {
        return this.AA;
    }

    int cL() {
    }

    int cM() {
    }

    public int cN() {
        return this.Ak + this.Am;
    }

    public int cO() {
    }

    public int cP() {
    }

    public int cQ() {
        int v = this.mHeight;
        if(this.Ac[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            if(this.zw == 1) {
                v = Math.max(this.zB, v);
                return this.zC <= 0 || this.zC >= v ? v : this.zC;
            }
            v = this.zB;
            if(v > 0) {
                this.mHeight = v;
                return this.zC <= 0 || this.zC >= v ? v : this.zC;
            }
            return this.zC <= 0 || this.zC >= 0 ? 0 : this.zC;
        }
        return v;
    }

    public int cR() {
        return this.As;
    }

    public int cS() {
        return this.At;
    }

    public int cT() {
        return this.Ak + this.Ao;
    }

    public int cU() {
    }

    public int cV() {
    }

    public int cW() {
    }

    public int cX() {
        return this.cU() + this.An;
    }

    public int cY() {
    }

    protected int cZ() {
    }

    public boolean cx() {
    }

    public boolean cy() {
        return !(this.zw != 0 || this.Ae != 0.0f || this.zB != 0 || this.zC != 0) && this.Ac[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void cz() {
    }

    protected int da() {
        return this.Ah + this.Ap;
    }

    public float db() {
        return this.Av;
    }

    public float dc() {
    }

    public boolean dd() {
        return this.Aq > 0;
    }

    public int de() {
    }

    public Object df() {
    }

    public ArrayList dg() {
    }

    public void dh() {
    }

    public void di() {
    }

    public float dj() {
    }

    public int dk() {
    }

    public int dl() {
    }

    public int dm() {
    }

    public int dn() {
    }

    public void do() {
    }

    public void dp() {
    }

    public DimensionBehaviour dq() {
    }

    public DimensionBehaviour dr() {
        return this.Ac[1];
    }

    public boolean ds() {
        return this.zL.yB != null && this.zL.yB.yB == this.zL || this.zN.yB != null && this.zN.yB.yB == this.zN;
    }

    public ConstraintWidget dt() {
    }

    public boolean du() {
        return this.zM.yB != null && this.zM.yB.yB == this.zM || this.zO.yB != null && this.zO.yB.yB == this.zO;
    }

    public ConstraintWidget dv() {
    }

    public int getBottom() {
    }

    public int getHeight() {
        return this.Az == 8 ? 0 : this.mHeight;
    }

    public int getLeft() {
    }

    public int getMaxHeight() {
    }

    public int getMaxWidth() {
    }

    public int getMinHeight() {
    }

    public int getMinWidth() {
    }

    public int getRight() {
    }

    public int getTop() {
    }

    public String getType() {
    }

    public int getVisibility() {
    }

    public int getWidth() {
    }

    public int getX() {
    }

    public int getY() {
    }

    public boolean isRoot() {
    }

    public void reset() {
    }

    public void resolve() {
    }

    public void setHeight(int v) {
    }

    public void setMaxHeight(int v) {
    }

    public void setMaxWidth(int v) {
    }

    public void setMinHeight(int v) {
    }

    public void setMinWidth(int v) {
    }

    public void setType(String s) {
    }

    public void setVisibility(int v) {
        this.Az = v;
    }

    public void setWidth(int v) {
    }

    public void setX(int v) {
    }

    public void setY(int v) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = "";
        stringBuilder0.append((this.AB == null ? "" : "type: " + this.AB + " "));
        if(this.AA != null) {
            s = "id: " + this.AA + " ";
        }
        stringBuilder0.append(s);
        stringBuilder0.append("(");
        stringBuilder0.append(this.Ag);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.Ah);
        stringBuilder0.append(") - (");
        stringBuilder0.append(this.mWidth);
        stringBuilder0.append(" x ");
        stringBuilder0.append(this.mHeight);
        stringBuilder0.append(") wrap: (");
        stringBuilder0.append(this.As);
        stringBuilder0.append(" x ");
        stringBuilder0.append(this.At);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    class androidx.constraintlayout.solver.widgets.ConstraintWidget.1 {
        static final int[] Bg;
        static final int[] yI;

        static {
        }
    }

}

