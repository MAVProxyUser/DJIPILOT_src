package com.zhy.autolayout.utils;

import android.content.Context;
import android.content.res.Resources.NotFoundException;

public class ScreenUtils {
    public static int O0(Context context0) {
        try {
            int v = context0.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if(v > 0) {
                return context0.getResources().getDimensionPixelSize(v);
            }
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            resources$NotFoundException0.printStackTrace();
        }
        return 0;
    }

    public static int[] Wwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }
}

