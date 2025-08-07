package com.zhy.autolayout.attr;

import android.view.View;
import android.widget.TextView;

public class TextSizeAttr extends AutoAttr {
    public TextSizeAttr(int v, int v1, int v2) {
    }

    @Override  // com.zhy.autolayout.attr.AutoAttr
    protected void Illllllllllllllllllll(View view0, int v) {
        if(!(view0 instanceof TextView)) {
            return;
        }
        ((TextView)view0).setIncludeFontPadding(false);
        ((TextView)view0).setTextSize(0, ((float)v));
    }

    public static TextSizeAttr bU(int v, int v1) {
        switch(v1) {
            case 1: {
                return new TextSizeAttr(v, 4, 0);
            }
            case 2: {
                return new TextSizeAttr(v, 0, 4);
            }
            case 3: {
                return new TextSizeAttr(v, 0, 0);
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
    }
}

