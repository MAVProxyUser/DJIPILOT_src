package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Strength;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintLayout extends ViewGroup {
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        static class Table {
            public static final int FA;
            public static final int FB;
            public static final int FC;
            public static final int FD;
            public static final int FE;
            public static final int FF;
            public static final int FG;
            public static final int FH;
            public static final int FI;
            public static final int FJ;
            public static final int FL;
            public static final int FM;
            public static final int FN;
            public static final int FO;
            public static final int FP;
            public static final int FQ;
            public static final int FT;
            public static final int FU;
            public static final int FV;
            public static final int FW;
            public static final int FX;
            public static final int FY;
            public static final int FZ;
            public static final int Fh;
            public static final int Fi;
            public static final int Fj;
            public static final int Fk;
            public static final int Fl;
            public static final int Fm;
            public static final int Fn;
            public static final int Fo;
            public static final int Fp;
            public static final int Fq;
            public static final int Fr;
            public static final int Fs;
            public static final int Ft;
            public static final int Fu;
            public static final int Fv;
            public static final int Fw;
            public static final int Fx;
            public static final int Fy;
            public static final int Fz;
            public static final int Ga;
            public static final int Gb;
            public static final int Gc;
            public static final int Gd;
            public static final int Ge;
            public static final int Gf;
            public static final int Gg;
            public static final int Gh;
            public static final SparseIntArray Gi;
            public static final int UNUSED;

            static {
            }
        }

        public static final int BOTTOM;
        public static final int DK;
        public static final int DN;
        public static final int DQ;
        public int DR;
        public int DS;
        public float DU;
        public int DV;
        public int DW;
        public int DX;
        public int DY;
        public int DZ;
        public int EA;
        public int EB;
        public int ED;
        public int EE;
        public float EF;
        public float EG;
        public int EH;
        public int EJ;
        public boolean EK;
        public boolean EM;
        public static final int END;
        boolean EO;
        boolean EP;
        boolean EQ;
        boolean ER;
        boolean ES;
        boolean ET;
        int EU;
        int EW;
        int EX;
        int EY;
        int EZ;
        public int Ea;
        public int Eb;
        public int Ec;
        public int Ed;
        public int Ee;
        public int Ef;
        public float Eg;
        public int Eh;
        public int Ei;
        public int Ej;
        public int Ek;
        public int El;
        public int Em;
        public int En;
        public int Eo;
        public int Ep;
        public int Eq;
        public float Er;
        public float Es;
        public String Et;
        float Eu;
        int Ev;
        public int Ew;
        public int Ex;
        public int Ey;
        public int Ez;
        int Fa;
        float Fb;
        int Fc;
        int Fd;
        float Fe;
        ConstraintWidget Ff;
        public boolean Fg;
        public static final int HORIZONTAL;
        public static final int LEFT;
        public static final int RIGHT;
        public static final int START;
        public static final int TOP;
        public static final int UNSET;
        public static final int VERTICAL;
        public float horizontalWeight;
        public int orientation;
        public float verticalWeight;
        public static final int zg;
        public static final int zi;
        public static final int zj;
        public static final int zm;
        public static final int zn;
        public static final int zo;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            int v5;
            this.DR = -1;
            this.DS = -1;
            this.DU = -1.0f;
            this.DV = -1;
            this.DW = -1;
            this.DX = -1;
            this.DY = -1;
            this.DZ = -1;
            this.Ea = -1;
            this.Eb = -1;
            this.Ec = -1;
            this.Ed = -1;
            this.Ee = -1;
            this.Ef = 0;
            this.Eg = 0.0f;
            this.Eh = -1;
            this.Ei = -1;
            this.Ej = -1;
            this.Ek = -1;
            this.El = -1;
            this.Em = -1;
            this.En = -1;
            this.Eo = -1;
            this.Ep = -1;
            this.Eq = -1;
            this.Er = 0.5f;
            this.Es = 0.5f;
            this.Et = null;
            this.Eu = 0.0f;
            this.Ev = 1;
            this.horizontalWeight = -1.0f;
            this.verticalWeight = -1.0f;
            this.Ew = 0;
            this.Ex = 0;
            this.Ey = 0;
            this.Ez = 0;
            this.EA = 0;
            this.EB = 0;
            this.ED = 0;
            this.EE = 0;
            this.EF = 1.0f;
            this.EG = 1.0f;
            this.EH = -1;
            this.EJ = -1;
            this.orientation = -1;
            this.EK = false;
            this.EM = false;
            this.EO = true;
            this.EP = true;
            this.EQ = false;
            this.ER = false;
            this.ES = false;
            this.ET = false;
            this.EU = -1;
            this.EW = -1;
            this.EX = -1;
            this.EY = -1;
            this.EZ = -1;
            this.Fa = -1;
            this.Fb = 0.5f;
            this.Ff = new ConstraintWidget();
            this.Fg = false;
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.ConstraintLayout_Layout);
            int v = typedArray0.getIndexCount();
            int v1 = 0;
            while(v1 < v) {
                int v2 = typedArray0.getIndex(v1);
                switch(Table.Gi.get(v2)) {
                    case 1: {
                        this.orientation = typedArray0.getInt(v2, this.orientation);
                        break;
                    }
                    case 2: {
                        this.Ee = typedArray0.getResourceId(v2, this.Ee);
                        if(this.Ee == -1) {
                            this.Ee = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 3: {
                        this.Ef = typedArray0.getDimensionPixelSize(v2, this.Ef);
                        break;
                    }
                    case 4: {
                        this.Eg = typedArray0.getFloat(v2, this.Eg) % 360.0f;
                        float f = this.Eg;
                        if((f < 0.0f)) {
                            this.Eg = (360.0f - f) % 360.0f;
                        }
                        break;
                    }
                    case 5: {
                        this.DR = typedArray0.getDimensionPixelOffset(v2, this.DR);
                        break;
                    }
                    case 6: {
                        this.DS = typedArray0.getDimensionPixelOffset(v2, this.DS);
                        break;
                    }
                    case 7: {
                        this.DU = typedArray0.getFloat(v2, this.DU);
                        break;
                    }
                    case 8: {
                        this.DV = typedArray0.getResourceId(v2, this.DV);
                        if(this.DV == -1) {
                            this.DV = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 9: {
                        this.DW = typedArray0.getResourceId(v2, this.DW);
                        if(this.DW == -1) {
                            this.DW = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 10: {
                        this.DX = typedArray0.getResourceId(v2, this.DX);
                        if(this.DX == -1) {
                            this.DX = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 11: {
                        this.DY = typedArray0.getResourceId(v2, this.DY);
                        if(this.DY == -1) {
                            this.DY = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 12: {
                        this.DZ = typedArray0.getResourceId(v2, this.DZ);
                        if(this.DZ == -1) {
                            this.DZ = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 13: {
                        this.Ea = typedArray0.getResourceId(v2, this.Ea);
                        if(this.Ea == -1) {
                            this.Ea = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 14: {
                        this.Eb = typedArray0.getResourceId(v2, this.Eb);
                        if(this.Eb == -1) {
                            this.Eb = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 15: {
                        this.Ec = typedArray0.getResourceId(v2, this.Ec);
                        if(this.Ec == -1) {
                            this.Ec = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 16: {
                        this.Ed = typedArray0.getResourceId(v2, this.Ed);
                        if(this.Ed == -1) {
                            this.Ed = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 17: {
                        this.Eh = typedArray0.getResourceId(v2, this.Eh);
                        if(this.Eh == -1) {
                            this.Eh = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 18: {
                        this.Ei = typedArray0.getResourceId(v2, this.Ei);
                        if(this.Ei == -1) {
                            this.Ei = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 19: {
                        this.Ej = typedArray0.getResourceId(v2, this.Ej);
                        if(this.Ej == -1) {
                            this.Ej = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 20: {
                        this.Ek = typedArray0.getResourceId(v2, this.Ek);
                        if(this.Ek == -1) {
                            this.Ek = typedArray0.getInt(v2, -1);
                        }
                        break;
                    }
                    case 21: {
                        this.El = typedArray0.getDimensionPixelSize(v2, this.El);
                        break;
                    }
                    case 22: {
                        this.Em = typedArray0.getDimensionPixelSize(v2, this.Em);
                        break;
                    }
                    case 23: {
                        this.En = typedArray0.getDimensionPixelSize(v2, this.En);
                        break;
                    }
                    case 24: {
                        this.Eo = typedArray0.getDimensionPixelSize(v2, this.Eo);
                        break;
                    }
                    case 25: {
                        this.Ep = typedArray0.getDimensionPixelSize(v2, this.Ep);
                        break;
                    }
                    case 26: {
                        this.Eq = typedArray0.getDimensionPixelSize(v2, this.Eq);
                        break;
                    }
                    case 27: {
                        this.EK = typedArray0.getBoolean(v2, this.EK);
                        break;
                    }
                    case 28: {
                        this.EM = typedArray0.getBoolean(v2, this.EM);
                        break;
                    }
                    case 29: {
                        this.Er = typedArray0.getFloat(v2, this.Er);
                        break;
                    }
                    case 30: {
                        this.Es = typedArray0.getFloat(v2, this.Es);
                        break;
                    }
                    case 0x1F: {
                        this.Ey = typedArray0.getInt(v2, 0);
                        if(this.Ey == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    }
                    case 0x20: {
                        this.Ez = typedArray0.getInt(v2, 0);
                        if(this.Ez == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    }
                    case 33: {
                        try {
                            this.EA = typedArray0.getDimensionPixelSize(v2, this.EA);
                        }
                        catch(Exception unused_ex) {
                            if(typedArray0.getInt(v2, this.EA) == -2) {
                                this.EA = -2;
                            }
                        }
                        break;
                    }
                    case 34: {
                        try {
                            this.ED = typedArray0.getDimensionPixelSize(v2, this.ED);
                        }
                        catch(Exception unused_ex) {
                            if(typedArray0.getInt(v2, this.ED) == -2) {
                                this.ED = -2;
                            }
                        }
                        break;
                    }
                    case 35: {
                        this.EF = Math.max(0.0f, typedArray0.getFloat(v2, this.EF));
                        break;
                    }
                    case 36: {
                        try {
                            this.EB = typedArray0.getDimensionPixelSize(v2, this.EB);
                        }
                        catch(Exception unused_ex) {
                            if(typedArray0.getInt(v2, this.EB) == -2) {
                                this.EB = -2;
                            }
                        }
                        break;
                    }
                    case 37: {
                        try {
                            this.EE = typedArray0.getDimensionPixelSize(v2, this.EE);
                        }
                        catch(Exception unused_ex) {
                            if(typedArray0.getInt(v2, this.EE) == -2) {
                                this.EE = -2;
                            }
                        }
                        break;
                    }
                    case 38: {
                        this.EG = Math.max(0.0f, typedArray0.getFloat(v2, this.EG));
                        break;
                    }
                    case 44: {
                        this.Et = typedArray0.getString(v2);
                        this.Eu = NaNf;
                        this.Ev = -1;
                        String s = this.Et;
                        if(s != null) {
                            int v3 = s.length();
                            int v4 = this.Et.indexOf(44);
                            if(v4 > 0 && v4 < v3 - 1) {
                                String s1 = this.Et.substring(0, v4);
                                if(s1.equalsIgnoreCase("W")) {
                                    this.Ev = 0;
                                }
                                else if(s1.equalsIgnoreCase("H")) {
                                    this.Ev = 1;
                                }
                                v5 = v4 + 1;
                            }
                            else {
                                v5 = 0;
                            }
                            int v6 = this.Et.indexOf(58);
                            if(v6 >= 0 && v6 < v3 - 1) {
                                String s2 = this.Et.substring(v5, v6);
                                String s3 = this.Et.substring(v6 + 1);
                                if(s2.length() > 0 && s3.length() > 0) {
                                    try {
                                        float f1 = Float.parseFloat(s2);
                                        float f2 = Float.parseFloat(s3);
                                        if(((f1 > 0.0f)) && ((f2 > 0.0f))) {
                                            if(this.Ev == 1) {
                                                this.Eu = Math.abs(f2 / f1);
                                            }
                                            else {
                                                this.Eu = Math.abs(f1 / f2);
                                                break;
                                            label_227:
                                                String s4 = this.Et.substring(v5);
                                                if(s4.length() > 0) {
                                                    this.Eu = Float.parseFloat(s4);
                                                }
                                            }
                                        }
                                    }
                                    catch(NumberFormatException unused_ex) {
                                    }
                                }
                            }
                            else {
                                goto label_227;
                            }
                        }
                        break;
                    }
                    case 45: {
                        this.horizontalWeight = typedArray0.getFloat(v2, this.horizontalWeight);
                        break;
                    }
                    case 46: {
                        this.verticalWeight = typedArray0.getFloat(v2, this.verticalWeight);
                        break;
                    }
                    case 0x2F: {
                        this.Ew = typedArray0.getInt(v2, 0);
                        break;
                    }
                    case 0x30: {
                        this.Ex = typedArray0.getInt(v2, 0);
                        break;
                    }
                    case 49: {
                        this.EH = typedArray0.getDimensionPixelOffset(v2, this.EH);
                        break;
                    }
                    case 50: {
                        this.EJ = typedArray0.getDimensionPixelOffset(v2, this.EJ);
                    }
                }
                ++v1;
            }
            typedArray0.recycle();
            this.validate();
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(LayoutParams constraintLayout$LayoutParams0) {
        }

        public void reset() {
            ConstraintWidget constraintWidget0 = this.Ff;
            if(constraintWidget0 != null) {
                constraintWidget0.reset();
            }
        }

        @Override  // android.view.ViewGroup$MarginLayoutParams
        public void resolveLayoutDirection(int v) {
        }

        public void validate() {
        }
    }

    private int Ar;
    private int BK;
    private int DA;
    private int DB;
    int DD;
    private static final boolean DEBUG;
    int DF;
    int DG;
    int DH;
    public static final int DI;
    private Metrics DJ;
    static final boolean Do;
    private static final boolean Dp;
    private static final boolean Dq;
    SparseArray Dr;
    private ArrayList Ds;
    private final ArrayList Dt;
    ConstraintWidgetContainer Du;
    private int Dv;
    private boolean Dw;
    private ConstraintSet Dx;
    private int Dy;
    private HashMap Dz;
    private static final String TAG;
    public static final String VERSION;
    private int hq;
    private int rf;

    public ConstraintLayout(Context context0) {
    }

    public ConstraintLayout(Context context0, AttributeSet attributeSet0) {
    }

    public ConstraintLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.Dr = new SparseArray();
        this.Ds = new ArrayList(4);
        this.Dt = new ArrayList(100);
        this.Du = new ConstraintWidgetContainer();
        this.hq = 0;
        this.Ar = 0;
        this.rf = 0x7FFFFFFF;
        this.Dv = 0x7FFFFFFF;
        this.Dw = true;
        this.BK = 7;
        this.Dx = null;
        this.Dy = -1;
        this.Dz = new HashMap();
        this.DA = -1;
        this.DB = -1;
        this.DD = -1;
        this.DF = -1;
        this.DG = 0;
        this.DH = 0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
    }

    public View Sssss(int v) {
    }

    private final ConstraintWidget Ssssss(int v) {
    }

    private void Wwww(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getSize(v);
        int v4 = View.MeasureSpec.getMode(v1);
        int v5 = View.MeasureSpec.getSize(v1);
        int v6 = this.getPaddingTop() + this.getPaddingBottom();
        int v7 = this.getPaddingLeft() + this.getPaddingRight();
        DimensionBehaviour constraintWidget$DimensionBehaviour0 = DimensionBehaviour.FIXED;
        DimensionBehaviour constraintWidget$DimensionBehaviour1 = DimensionBehaviour.FIXED;
        this.getLayoutParams();
        switch(v2) {
            case 0x80000000: {
                constraintWidget$DimensionBehaviour0 = DimensionBehaviour.WRAP_CONTENT;
                break;
            }
            case 0: {
                constraintWidget$DimensionBehaviour0 = DimensionBehaviour.WRAP_CONTENT;
                v3 = 0;
                break;
            }
            case 0x40000000: {
                v3 = Math.min(this.rf, v3) - v7;
                break;
            }
            default: {
                v3 = 0;
                break;
            }
        }
        switch(v4) {
            case 0x80000000: {
                constraintWidget$DimensionBehaviour1 = DimensionBehaviour.WRAP_CONTENT;
                goto label_29;
            }
            case 0: {
                constraintWidget$DimensionBehaviour1 = DimensionBehaviour.WRAP_CONTENT;
                v5 = 0;
                goto label_29;
            }
            case 0x40000000: {
                v5 = Math.min(this.Dv, v5) - v6;
            label_29:
                this.Du.setMinWidth(0);
                this.Du.setMinHeight(0);
                this.Du.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget$DimensionBehaviour0);
                this.Du.setWidth(v3);
                this.Du.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget$DimensionBehaviour1);
                this.Du.setHeight(v5);
                this.Du.setMinWidth(this.hq - this.getPaddingLeft() - this.getPaddingRight());
                this.Du.setMinHeight(this.Ar - this.getPaddingTop() - this.getPaddingBottom());
                return;
            }
            default: {
                v5 = 0;
                goto label_29;
            }
        }
    }

    private void Wwwww(int v, int v1) {
    }

    private void Wwwwww(int v, int v1) {
    }

    public final ConstraintWidget Wwwwwwwwwwwwww(View view0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        return new LayoutParams(this.getContext(), attributeSet0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0, Object object1) {
        if(v == 0 && ((object0 instanceof String)) && ((object1 instanceof Integer))) {
            if(this.Dz == null) {
                this.Dz = new HashMap();
            }
            String s = (String)object0;
            int v1 = s.indexOf("/");
            if(v1 != -1) {
                s = s.substring(v1 + 1);
            }
            this.Dz.put(s, Integer.valueOf(((Integer)object1).intValue()));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Metrics metrics0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.view.ViewGroup
    public void dispatchDraw(Canvas canvas0) {
    }

    private void ed() {
    }

    private void ee() {
        int v25;
        int v24;
        float f2;
        int v23;
        int v22;
        int v21;
        boolean z = this.isInEditMode();
        int v = this.getChildCount();
        if(z) {
            for(int v1 = 0; v1 < v; ++v1) {
                View view0 = this.getChildAt(v1);
                try {
                    String s = this.getResources().getResourceName(view0.getId());
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, s, Integer.valueOf(view0.getId()));
                    int v2 = s.indexOf(0x2F);
                    if(v2 != -1) {
                        s = s.substring(v2 + 1);
                    }
                    this.Ssssss(view0.getId()).Wwwwwwwwwwwwwwwwwwwwwwwwwww(s);
                }
                catch(Resources.NotFoundException unused_ex) {
                }
            }
        }
        for(int v3 = 0; v3 < v; ++v3) {
            ConstraintWidget constraintWidget0 = this.Wwwwwwwwwwwwww(this.getChildAt(v3));
            if(constraintWidget0 != null) {
                constraintWidget0.reset();
            }
        }
        if(this.Dy != -1) {
            for(int v4 = 0; v4 < v; ++v4) {
                View view1 = this.getChildAt(v4);
                if(view1.getId() == this.Dy && ((view1 instanceof Constraints))) {
                    this.Dx = ((Constraints)view1).getConstraintSet();
                }
            }
        }
        ConstraintSet constraintSet0 = this.Dx;
        if(constraintSet0 != null) {
            constraintSet0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        this.Du.eb();
        int v5 = this.Ds.size();
        if(v5 > 0) {
            for(int v6 = 0; v6 < v5; ++v6) {
                ((ConstraintHelper)this.Ds.get(v6)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }
        for(int v7 = 0; v7 < v; ++v7) {
            View view2 = this.getChildAt(v7);
            if((view2 instanceof Placeholder)) {
                ((Placeholder)view2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
        }
        for(int v8 = 0; v8 < v; ++v8) {
            View view3 = this.getChildAt(v8);
            ConstraintWidget constraintWidget1 = this.Wwwwwwwwwwwwww(view3);
            if(constraintWidget1 != null) {
                LayoutParams constraintLayout$LayoutParams0 = (LayoutParams)view3.getLayoutParams();
                constraintLayout$LayoutParams0.validate();
                if(constraintLayout$LayoutParams0.Fg) {
                    constraintLayout$LayoutParams0.Fg = false;
                }
                else if(z) {
                    try {
                        String s1 = this.getResources().getResourceName(view3.getId());
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, s1, Integer.valueOf(view3.getId()));
                        this.Ssssss(view3.getId()).Wwwwwwwwwwwwwwwwwwwwwwwwwww(s1.substring(s1.indexOf("id/") + 3));
                    }
                    catch(Resources.NotFoundException unused_ex) {
                    }
                }
                constraintWidget1.setVisibility(view3.getVisibility());
                if(constraintLayout$LayoutParams0.ET) {
                    constraintWidget1.setVisibility(8);
                }
                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwww(view3);
                this.Du.Wwwwwwwwwwwwwwwwwwwwwwww(constraintWidget1);
                if(!constraintLayout$LayoutParams0.EP || !constraintLayout$LayoutParams0.EO) {
                    this.Dt.add(constraintWidget1);
                }
                if(constraintLayout$LayoutParams0.ER) {
                    int v9 = constraintLayout$LayoutParams0.Fc;
                    int v10 = constraintLayout$LayoutParams0.Fd;
                    float f = constraintLayout$LayoutParams0.Fe;
                    if(Build.VERSION.SDK_INT < 17) {
                        v9 = constraintLayout$LayoutParams0.DR;
                        v10 = constraintLayout$LayoutParams0.DS;
                        f = constraintLayout$LayoutParams0.DU;
                    }
                    if(f != -1.0f) {
                        ((Guideline)constraintWidget1).Wwwwwwwwwwwwwwwwwwwwww(f);
                    }
                    else if(v9 != -1) {
                        ((Guideline)constraintWidget1).Ssssssssss(v9);
                    }
                    else if(v10 != -1) {
                        ((Guideline)constraintWidget1).Sssssssss(v10);
                    }
                }
                else if(constraintLayout$LayoutParams0.DV != -1 || constraintLayout$LayoutParams0.DW != -1 || constraintLayout$LayoutParams0.DX != -1 || constraintLayout$LayoutParams0.DY != -1 || constraintLayout$LayoutParams0.Ei != -1 || constraintLayout$LayoutParams0.Eh != -1 || constraintLayout$LayoutParams0.Ej != -1 || constraintLayout$LayoutParams0.Ek != -1 || constraintLayout$LayoutParams0.DZ != -1 || constraintLayout$LayoutParams0.Ea != -1 || constraintLayout$LayoutParams0.Eb != -1 || constraintLayout$LayoutParams0.Ec != -1 || constraintLayout$LayoutParams0.Ed != -1 || constraintLayout$LayoutParams0.EH != -1 || constraintLayout$LayoutParams0.EJ != -1 || constraintLayout$LayoutParams0.Ee != -1 || constraintLayout$LayoutParams0.width == -1 || constraintLayout$LayoutParams0.height == -1) {
                    int v11 = constraintLayout$LayoutParams0.EU;
                    int v12 = constraintLayout$LayoutParams0.EW;
                    int v13 = constraintLayout$LayoutParams0.EX;
                    int v14 = constraintLayout$LayoutParams0.EY;
                    int v15 = constraintLayout$LayoutParams0.EZ;
                    int v16 = constraintLayout$LayoutParams0.Fa;
                    float f1 = constraintLayout$LayoutParams0.Fb;
                    if(Build.VERSION.SDK_INT < 17) {
                        int v17 = constraintLayout$LayoutParams0.DV;
                        int v18 = constraintLayout$LayoutParams0.DW;
                        v13 = constraintLayout$LayoutParams0.DX;
                        v14 = constraintLayout$LayoutParams0.DY;
                        int v19 = constraintLayout$LayoutParams0.El;
                        int v20 = constraintLayout$LayoutParams0.En;
                        f1 = constraintLayout$LayoutParams0.Er;
                        if(v17 == -1 && v18 == -1) {
                            if(constraintLayout$LayoutParams0.Ei != -1) {
                                v17 = constraintLayout$LayoutParams0.Ei;
                            }
                            else if(constraintLayout$LayoutParams0.Eh != -1) {
                                v18 = constraintLayout$LayoutParams0.Eh;
                            }
                        }
                        v11 = v17;
                        v21 = v18;
                        if(v13 == -1 && v14 == -1) {
                            if(constraintLayout$LayoutParams0.Ej != -1) {
                                v13 = constraintLayout$LayoutParams0.Ej;
                            }
                            else if(constraintLayout$LayoutParams0.Ek != -1) {
                                v14 = constraintLayout$LayoutParams0.Ek;
                            }
                        }
                        v22 = v19;
                        v23 = v20;
                    }
                    else {
                        v21 = v12;
                        v23 = v16;
                        v22 = v15;
                    }
                    if(constraintLayout$LayoutParams0.Ee == -1) {
                        if(v11 == -1) {
                            f2 = f1;
                            v25 = v14;
                            if(v21 != -1) {
                                ConstraintWidget constraintWidget4 = this.Ssssss(v21);
                                if(constraintWidget4 != null) {
                                    constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT, constraintWidget4, Type.RIGHT, constraintLayout$LayoutParams0.leftMargin, v22);
                                }
                            }
                        }
                        else {
                            ConstraintWidget constraintWidget3 = this.Ssssss(v11);
                            if(constraintWidget3 == null) {
                                f2 = f1;
                                v24 = v14;
                            }
                            else {
                                f2 = f1;
                                v24 = v14;
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT, constraintWidget3, Type.LEFT, constraintLayout$LayoutParams0.leftMargin, v22);
                            }
                            v25 = v24;
                        }
                        if(v13 != -1) {
                            ConstraintWidget constraintWidget5 = this.Ssssss(v13);
                            if(constraintWidget5 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT, constraintWidget5, Type.LEFT, constraintLayout$LayoutParams0.rightMargin, v23);
                            }
                        }
                        else if(v25 != -1) {
                            ConstraintWidget constraintWidget6 = this.Ssssss(v25);
                            if(constraintWidget6 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT, constraintWidget6, Type.RIGHT, constraintLayout$LayoutParams0.rightMargin, v23);
                            }
                        }
                        if(constraintLayout$LayoutParams0.DZ != -1) {
                            ConstraintWidget constraintWidget7 = this.Ssssss(constraintLayout$LayoutParams0.DZ);
                            if(constraintWidget7 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP, constraintWidget7, Type.TOP, constraintLayout$LayoutParams0.topMargin, constraintLayout$LayoutParams0.Em);
                            }
                        }
                        else if(constraintLayout$LayoutParams0.Ea != -1) {
                            ConstraintWidget constraintWidget8 = this.Ssssss(constraintLayout$LayoutParams0.Ea);
                            if(constraintWidget8 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP, constraintWidget8, Type.BOTTOM, constraintLayout$LayoutParams0.topMargin, constraintLayout$LayoutParams0.Em);
                            }
                        }
                        if(constraintLayout$LayoutParams0.Eb != -1) {
                            ConstraintWidget constraintWidget9 = this.Ssssss(constraintLayout$LayoutParams0.Eb);
                            if(constraintWidget9 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM, constraintWidget9, Type.TOP, constraintLayout$LayoutParams0.bottomMargin, constraintLayout$LayoutParams0.Eo);
                            }
                        }
                        else if(constraintLayout$LayoutParams0.Ec != -1) {
                            ConstraintWidget constraintWidget10 = this.Ssssss(constraintLayout$LayoutParams0.Ec);
                            if(constraintWidget10 != null) {
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM, constraintWidget10, Type.BOTTOM, constraintLayout$LayoutParams0.bottomMargin, constraintLayout$LayoutParams0.Eo);
                            }
                        }
                        if(constraintLayout$LayoutParams0.Ed != -1) {
                            View view4 = (View)this.Dr.get(constraintLayout$LayoutParams0.Ed);
                            ConstraintWidget constraintWidget11 = this.Ssssss(constraintLayout$LayoutParams0.Ed);
                            if(constraintWidget11 != null && view4 != null && ((view4.getLayoutParams() instanceof LayoutParams))) {
                                LayoutParams constraintLayout$LayoutParams1 = (LayoutParams)view4.getLayoutParams();
                                constraintLayout$LayoutParams0.EQ = true;
                                constraintLayout$LayoutParams1.EQ = true;
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BASELINE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget11.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BASELINE), 0, -1, Strength.STRONG, 0, true);
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP).reset();
                                constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM).reset();
                            }
                        }
                        if(((f2 >= 0.0f)) && f2 != 0.5f) {
                            constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwww(f2);
                        }
                        if(((constraintLayout$LayoutParams0.Es >= 0.0f)) && constraintLayout$LayoutParams0.Es != 0.5f) {
                            constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.Es);
                        }
                    }
                    else {
                        ConstraintWidget constraintWidget2 = this.Ssssss(constraintLayout$LayoutParams0.Ee);
                        if(constraintWidget2 != null) {
                            constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintWidget2, constraintLayout$LayoutParams0.Eg, constraintLayout$LayoutParams0.Ef);
                        }
                    }
                    if((z) && (constraintLayout$LayoutParams0.EH != -1 || constraintLayout$LayoutParams0.EJ != -1)) {
                        constraintWidget1.Wwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.EH, constraintLayout$LayoutParams0.EJ);
                    }
                    if(constraintLayout$LayoutParams0.EO) {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.FIXED);
                        constraintWidget1.setWidth(constraintLayout$LayoutParams0.width);
                    }
                    else if(constraintLayout$LayoutParams0.width == -1) {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.MATCH_PARENT);
                        ConstraintAnchor constraintAnchor0 = constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.LEFT);
                        constraintAnchor0.yC = constraintLayout$LayoutParams0.leftMargin;
                        ConstraintAnchor constraintAnchor1 = constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.RIGHT);
                        constraintAnchor1.yC = constraintLayout$LayoutParams0.rightMargin;
                    }
                    else {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.MATCH_CONSTRAINT);
                        constraintWidget1.setWidth(0);
                    }
                    if(constraintLayout$LayoutParams0.EP) {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.FIXED);
                        constraintWidget1.setHeight(constraintLayout$LayoutParams0.height);
                    }
                    else if(constraintLayout$LayoutParams0.height == -1) {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.MATCH_PARENT);
                        ConstraintAnchor constraintAnchor2 = constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.TOP);
                        constraintAnchor2.yC = constraintLayout$LayoutParams0.topMargin;
                        ConstraintAnchor constraintAnchor3 = constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type.BOTTOM);
                        constraintAnchor3.yC = constraintLayout$LayoutParams0.bottomMargin;
                    }
                    else {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DimensionBehaviour.MATCH_CONSTRAINT);
                        constraintWidget1.setHeight(0);
                    }
                    if(constraintLayout$LayoutParams0.Et != null) {
                        constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.Et);
                    }
                    constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.horizontalWeight);
                    constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.verticalWeight);
                    constraintWidget1.QQOOOOOOOOO(constraintLayout$LayoutParams0.Ew);
                    constraintWidget1.QQOOOOOOOO(constraintLayout$LayoutParams0.Ex);
                    constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.Ey, constraintLayout$LayoutParams0.EA, constraintLayout$LayoutParams0.ED, constraintLayout$LayoutParams0.EF);
                    constraintWidget1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintLayout$LayoutParams0.Ez, constraintLayout$LayoutParams0.EB, constraintLayout$LayoutParams0.EE, constraintLayout$LayoutParams0.EG);
                }
            }
        }
    }

    private void ef() {
    }

    protected LayoutParams eg() {
        return new LayoutParams(-2, -2);
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public int getMaxHeight() {
    }

    public int getMaxWidth() {
    }

    public int getMinHeight() {
    }

    public int getMinWidth() {
    }

    public int getOptimizationLevel() {
        return this.Du.getOptimizationLevel();
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.ViewGroup
    public void onViewAdded(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void onViewRemoved(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void removeView(View view0) {
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    public void setConstraintSet(ConstraintSet constraintSet0) {
    }

    @Override  // android.view.View
    public void setId(int v) {
    }

    public void setMaxHeight(int v) {
        if(v == this.Dv) {
            return;
        }
        this.Dv = v;
        this.requestLayout();
    }

    public void setMaxWidth(int v) {
    }

    public void setMinHeight(int v) {
    }

    public void setMinWidth(int v) {
        if(v == this.hq) {
            return;
        }
        this.hq = v;
        this.requestLayout();
    }

    public void setOptimizationLevel(int v) {
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
    }
}

