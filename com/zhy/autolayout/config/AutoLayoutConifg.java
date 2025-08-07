package com.zhy.autolayout.config;

import android.content.Context;

public class AutoLayoutConifg {
    private static AutoLayoutConifg iQW;
    private static final String iQX;
    private static final String iQY;
    private int iQZ;
    private int iRa;
    private boolean iRb;
    public int mScreenHeight;
    public int mScreenWidth;

    static {
    }

    public int avK() {
    }

    public int avL() {
    }

    public AutoLayoutConifg cMA() {
    }

    public int cMB() {
    }

    public int cMC() {
        return this.iRa;
    }

    public void checkParams() {
        if(this.iRa > 0 && this.iQZ > 0) {
            return;
        }
        throw new RuntimeException("you must set design_width and design_height  in your manifest file.");
    }

    private void cp(Context context0) {
    }

    public static AutoLayoutConifg getInstance() {
    }

    public void init(Context context0) {
    }
}

