package com.bumptech.glide.load.engine.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

public class MemorySizeCalculator {
    static class DisplayMetricsScreenDimensions implements ScreenDimensions {
        private final DisplayMetrics bwR;

        public DisplayMetricsScreenDimensions(DisplayMetrics displayMetrics0) {
        }

        @Override  // com.bumptech.glide.load.engine.cache.MemorySizeCalculator$ScreenDimensions
        public int Ce() {
        }

        @Override  // com.bumptech.glide.load.engine.cache.MemorySizeCalculator$ScreenDimensions
        public int Cf() {
        }
    }

    interface ScreenDimensions {
        int Ce();

        int Cf();
    }

    private static final String TAG;
    static final int bwK;
    static final int bwL;
    static final int bwM;
    static final float bwN;
    static final float bwO;
    private final int bwP;
    private final int bwQ;
    private final Context context;

    public MemorySizeCalculator(Context context0) {
    }

    MemorySizeCalculator(Context context0, ActivityManager activityManager0, ScreenDimensions memorySizeCalculator$ScreenDimensions0) {
        this.context = context0;
        int v = MemorySizeCalculator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityManager0);
        int v1 = memorySizeCalculator$ScreenDimensions0.Ce() * memorySizeCalculator$ScreenDimensions0.Cf() * 4;
        int v2 = v1 * 2 + v1 * 4;
        if(v2 <= v) {
            this.bwQ = v1 * 2;
            this.bwP = v1 * 4;
        }
        else {
            int v3 = Math.round(((float)v) / 6.0f);
            this.bwQ = v3 * 2;
            this.bwP = v3 * 4;
        }
        if(Log.isLoggable("MemorySizeCalculator", 3)) {
            Log.d("MemorySizeCalculator", "Calculated memory cache size: " + this.ea(this.bwQ) + " pool size: " + this.ea(this.bwP) + " memory class limited? " + (v2 > v) + " max size: " + this.ea(v) + " memoryClass: " + activityManager0.getMemoryClass() + " isLowMemoryDevice: " + MemorySizeCalculator.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityManager0));
        }
    }

    public int Cb() {
    }

    public int Cd() {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityManager activityManager0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityManager activityManager0) {
    }

    private String ea(int v) {
        return Formatter.formatFileSize(this.context, ((long)v));
    }
}

