package com.zhy.autolayout.attr;

import android.view.View;

public class HeightAttr extends AutoAttr {
    public HeightAttr(int v, int v1, int v2) {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected void Illllllllllllllllllll(View view0, int v) {
    }

    public static HeightAttr bH(int v, int v1) {
        switch(v1) {
            case 1: {
                return new HeightAttr(v, 2, 0);
            }
            case 2: {
                return new HeightAttr(v, 0, 2);
            }
            default: {
                return v1 == 3 ? new HeightAttr(v, 0, 0) : null;
            }
        }
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected int cMy() {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected boolean cMz() {
    }
}

