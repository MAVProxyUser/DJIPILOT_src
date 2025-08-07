package com.zhy.autolayout.attr;

import android.view.View;

public class WidthAttr extends AutoAttr {
    public WidthAttr(int v, int v1, int v2) {
        super(v, v1, v2);
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected void Illllllllllllllllllll(View view0, int v) {
    }

    public static WidthAttr bV(int v, int v1) {
        switch(v1) {
            case 1: {
                return new WidthAttr(v, 1, 0);
            }
            case 2: {
                return new WidthAttr(v, 0, 1);
            }
            case 3: {
                return new WidthAttr(v, 0, 0);
            }
            default: {
                return null;
            }
        }
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected int cMy() {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected boolean cMz() {
        return true;
    }
}

