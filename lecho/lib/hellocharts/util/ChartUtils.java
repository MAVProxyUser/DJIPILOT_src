package lecho.lib.hellocharts.util;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;

public abstract class ChartUtils {
    public static final int[] aKy;
    public static final int nIA;
    public static final int nIB;
    public static final int nIC;
    public static final int nID;
    public static final int nIE;
    public static final int nIF;
    private static final float nIG;
    private static final float nIH;
    private static int nII;
    public static final int nIz;

    static {
        ChartUtils.nIz = Color.parseColor("#DFDFDF");
        ChartUtils.nIA = Color.parseColor("#DDDDDD");
        ChartUtils.nIB = Color.parseColor("#33B5E5");
        ChartUtils.nIC = Color.parseColor("#AA66CC");
        ChartUtils.nID = Color.parseColor("#99CC00");
        ChartUtils.nIE = Color.parseColor("#FFBB33");
        ChartUtils.nIF = Color.parseColor("#FF4444");
        ChartUtils.aKy = new int[]{ChartUtils.nIB, ChartUtils.nIC, ChartUtils.nID, ChartUtils.nIE, ChartUtils.nIF};
        ChartUtils.nII = 0;
    }

    public static int Illl(Context context0, int v) {
        return (int)(TypedValue.applyDimension(5, ((float)v), context0.getResources().getDisplayMetrics()) + 0.5f);
    }

    public static int Wwwwwwwwwwww(float f, int v) {
        return (int)Math.ceil(((float)v) / f);
    }

    public static int Wwwwwwwwwwwww(float f, int v) {
        return v == 0 ? 0 : ((int)(((float)v) * f + 0.5f));
    }

    public static int Wwwwwwwwwwwwww(float f, int v) {
    }

    public static int Wwwwwwwwwwwwwww(float f, int v) {
    }

    public static int aaf(int v) {
    }

    public static final int ewq() {
        return ChartUtils.aKy[((int)Math.round(Math.random() * ((double)(ChartUtils.aKy.length - 1))))];
    }

    public static final int ewr() {
    }
}

