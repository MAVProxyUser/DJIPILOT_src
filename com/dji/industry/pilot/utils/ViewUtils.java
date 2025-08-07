package com.dji.industry.pilot.utils;

import android.util.SparseLongArray;
import android.view.View;

public class ViewUtils {
    private static final int gGi;
    private static SparseLongArray gGj;

    static {
    }

    public static void Illllllllllllllllllllllllllll(View view0, int v) {
    }

    public static boolean av(int v, int v1) {
        long v2 = System.currentTimeMillis();
        boolean z = v2 - ViewUtils.gGj.get(v) < ((long)v1);
        if(!z) {
            ViewUtils.gGj.put(v, v2);
        }
        return z;
    }

    public static boolean xs(int v) {
    }
}

