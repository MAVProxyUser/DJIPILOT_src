package com.yalantis.ucrop.util;

import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

public class SelectedStateListDrawable extends StateListDrawable {
    private int iOP;

    public SelectedStateListDrawable(Drawable drawable0, int v) {
    }

    @Override  // android.graphics.drawable.StateListDrawable
    public boolean isStateful() {
    }

    @Override  // android.graphics.drawable.StateListDrawable
    protected boolean onStateChange(int[] arr_v) {
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            if(arr_v[v] == 0x10100A1) {
                v1 = 1;
            }
        }
        if(v1 != 0) {
            super.setColorFilter(this.iOP, PorterDuff.Mode.SRC_ATOP);
            return super.onStateChange(arr_v);
        }
        super.clearColorFilter();
        return super.onStateChange(arr_v);
    }
}

