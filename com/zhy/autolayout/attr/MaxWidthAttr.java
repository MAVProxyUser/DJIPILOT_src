package com.zhy.autolayout.attr;

import android.view.View;

public class MaxWidthAttr extends AutoAttr {
    public MaxWidthAttr(int v, int v1, int v2) {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected void Illllllllllllllllllll(View view0, int v) {
        try {
            view0.getClass().getMethod("setMaxWidth", Integer.TYPE).invoke(view0, v);
        }
        catch(Exception unused_ex) {
        }
    }

    public static MaxWidthAttr bN(int v, int v1) {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected int cMy() {
        return 0x4000;
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected boolean cMz() {
    }

    public static int cf(View view0) {
    }
}

