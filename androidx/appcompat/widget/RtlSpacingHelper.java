package androidx.appcompat.widget;

class RtlSpacingHelper {
    public static final int UNDEFINED;
    private int pX;
    private int pY;
    private int pZ;
    private int qa;
    private int qb;
    private int qc;
    private boolean qe;
    private boolean qf;

    RtlSpacingHelper() {
        this.pX = 0;
        this.pY = 0;
        this.pZ = 0x80000000;
        this.qa = 0x80000000;
        this.qb = 0;
        this.qc = 0;
        this.qe = false;
        this.qf = false;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkk(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        this.pZ = v;
        this.qa = v1;
        this.qf = true;
        if(this.qe) {
            if(v1 != 0x80000000) {
                this.pX = v1;
            }
            if(v != 0x80000000) {
                this.pY = v;
                return;
            }
        }
        else {
            if(v != 0x80000000) {
                this.pX = v;
            }
            if(v1 != 0x80000000) {
                this.pY = v1;
            }
        }
    }

    public int getEnd() {
    }

    public int getLeft() {
        return this.pX;
    }

    public int getRight() {
    }

    public int getStart() {
    }
}

