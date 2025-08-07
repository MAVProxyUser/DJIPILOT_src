package androidx.recyclerview.widget;

import android.view.View;

class ViewBoundsCheck {
    static class BoundFlags {
        int aJl;
        int aJm;
        int aJn;
        int aJo;
        int aJp;

        BoundFlags() {
            this.aJl = 0;
        }

        void addFlags(int v) {
        }

        int compare(int v, int v1) {
        }

        void pK() {
        }

        boolean pL() {
            if((this.aJl & 7) != 0 && (this.aJl & this.compare(this.aJo, this.aJm)) == 0) {
                return false;
            }
            if((this.aJl & 0x70) != 0 && (this.aJl & this.compare(this.aJo, this.aJn) << 4) == 0) {
                return false;
            }
            return (this.aJl & 0x700) != 0 && (this.aJl & this.compare(this.aJp, this.aJm) << 8) == 0 ? false : (this.aJl & 0x7000) == 0 || (this.aJl & this.compare(this.aJp, this.aJn) << 12) != 0;
        }

        void setBounds(int v, int v1, int v2, int v3) {
            this.aJm = v;
            this.aJn = v1;
            this.aJo = v2;
            this.aJp = v3;
        }

        void setFlags(int v, int v1) {
        }
    }

    interface Callback {
        int Zzz(View arg1);

        int Zzzz(View arg1);

        View getChildAt(int arg1);

        int getChildCount();

        View ox();

        int oy();

        int oz();
    }

    public @interface ViewBounds {
    }

    static final int MASK;
    static final int aIQ;
    static final int aIR;
    static final int aIS;
    static final int aIT;
    static final int aIU;
    static final int aIV;
    static final int aIW;
    static final int aIX;
    static final int aIY;
    static final int aIZ;
    static final int aJa;
    static final int aJb;
    static final int aJc;
    static final int aJd;
    static final int aJe;
    static final int aJf;
    static final int aJg;
    static final int aJh;
    static final int aJi;
    final Callback aJj;
    BoundFlags aJk;

    ViewBoundsCheck(Callback viewBoundsCheck$Callback0) {
    }

    boolean Kkkkkkkkkkkkkkkkkkkk(View view0, int v) {
        this.aJk.setBounds(this.aJj.oy(), this.aJj.oz(), this.aJj.Zzzz(view0), this.aJj.Zzz(view0));
        if(v != 0) {
            this.aJk.pK();
            this.aJk.addFlags(v);
            return this.aJk.pL();
        }
        return false;
    }

    View Wwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }
}

