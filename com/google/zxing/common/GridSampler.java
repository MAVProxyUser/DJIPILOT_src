package com.google.zxing.common;

import com.google.zxing.NotFoundException;

public abstract class GridSampler {
    private static GridSampler gridSampler;

    static {
    }

    protected static void checkAndNudgePoints(BitMatrix bitMatrix0, float[] arr_f) throws NotFoundException {
    }

    public static GridSampler getInstance() {
    }

    public abstract BitMatrix sampleGrid(BitMatrix arg1, int arg2, int arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19) throws NotFoundException;

    public abstract BitMatrix sampleGrid(BitMatrix arg1, int arg2, int arg3, PerspectiveTransform arg4) throws NotFoundException;

    public static void setGridSampler(GridSampler gridSampler0) {
    }
}

