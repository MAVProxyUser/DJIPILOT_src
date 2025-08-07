package com.zhy.autolayout.attr;

import android.view.View;

public abstract class AutoAttr {
    public static final int iQQ;
    public static final int iQR;
    public static final int iQS;
    protected int iQT;
    protected int iQU;
    protected int iQV;

    public AutoAttr(int v, int v1, int v2) {
    }

    protected abstract void Illllllllllllllllllll(View arg1, int arg2);

    public void af(View view0) {
    }

    protected int cMu() {
    }

    protected int cMv() {
    }

    protected boolean cMw() {
        return this.contains(this.iQU, this.cMy());
    }

    protected boolean cMx() {
    }

    protected abstract int cMy();

    protected abstract boolean cMz();

    protected boolean contains(int v, int v1) {
    }

    @Override
    public String toString() {
        return "AutoAttr{pxVal=" + this.iQT + ", baseWidth=" + this.cMw() + ", defaultBaseWidth=" + this.cMz() + '}';
    }
}

