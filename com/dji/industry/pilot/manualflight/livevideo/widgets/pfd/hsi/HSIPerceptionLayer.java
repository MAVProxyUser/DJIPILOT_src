package com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataOsdGetPushCommon.RcModeChannel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

public class HSIPerceptionLayer implements HSILayer {
    static class ArcShape extends Shape {
        int fqP;

        public ArcShape(int v) {
        }

        @Override
        public String toString() {
        }
    }

    static class PathShape extends Shape {
        Path fr;

        public PathShape(int v) {
        }

        @Override
        public String toString() {
        }
    }

    static class Shape {
        int fqQ;
        int mColor;

        public Shape(int v) {
        }
    }

    private CompositeDisposable cCd;
    private boolean drZ;
    private final DJIKey dsi;
    private final DJIKey dsj;
    private final DJIKey dsq;
    private final DJIKey dsu;
    private final DJIKey dtv;
    private final RectF eCO;
    private DJIKey eSJ;
    private final DJIKey ehQ;
    private final DJIKey ehT;
    private final boolean[] ehZ;
    private RcModeChannel fcx;
    private static final int fnq;
    private HSIContainer fpx;
    private final int fqA;
    private final int fqB;
    private final DJIKey fqC;
    private final DJIKey fqD;
    private final DJIKey fqE;
    private float fqF;
    private float fqG;
    private int fqH;
    private boolean fqI;
    private boolean fqJ;
    private boolean fqK;
    private boolean fqL;
    private final List fqM;
    private final List fqN;
    private final boolean[] fqO;
    private static final String fqj;
    private static final String fqk;
    private static final int fql;
    private static final int fqm;
    private static final int fqn;
    private static final int fqo;
    private static final int fqp;
    private final int[] fqq;
    private final int[] fqr;
    private final GradientDrawable fqs;
    private final PublishSubject fqt;
    private final BehaviorSubject fqu;
    private final PublishSubject fqv;
    private final int fqw;
    private final int fqx;
    private final int fqy;
    private final int fqz;
    private final Path fr;

    public HSIPerceptionLayer(Context context0, AttributeSet attributeSet0, HSIContainer hSIContract$HSIContainer0) {
    }

    private List Wwwwwwww(int[] arr_v) throws Exception {
    }

    private List Wwwwwwwww(int[] arr_v) {
    }

    private List Wwwwwwwwww(int[] arr_v) {
    }

    private int[] Wwwwwwwwwww(int[] arr_v) {
        if(arr_v.length == 0) {
            return arr_v;
        }
        int v = arr_v.length / 36;
        int[] arr_v1 = new int[v];
        for(int v1 = 0; v1 < 36; ++v1) {
            int v2 = v * v1;
            System.arraycopy(arr_v, v2, arr_v1, 0, v);
            float f = 0.0f;
            for(int v3 = 0; v3 < v; ++v3) {
                f += (float)arr_v1[v3];
            }
            float f1 = f / ((float)v);
            float f2 = 0.0f;
            for(int v4 = 0; v4 < v; ++v4) {
                f2 += (((float)arr_v1[v4]) - f1) * (((float)arr_v1[v4]) - f1);
            }
            double f3 = Math.sqrt(f2 / ((float)v));
            int v5 = 0;
            int v6 = 0;
            float f4 = 0.0f;
            while(v5 < v) {
                if(((((double)arr_v1[v5]) <= ((double)f1) + f3)) && ((((double)arr_v1[v5]) >= ((double)f1) - f3))) {
                    f4 += (float)arr_v1[v5];
                    ++v6;
                }
                ++v5;
                v1 = v1;
            }
            if(v6 >= 2) {
                while(v2 < (v1 + 1) * v) {
                    arr_v[v2] = (int)(f4 / ((float)v6));
                    ++v2;
                }
            }
        }
        return arr_v;
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int[] arr_v1) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Paint paint0, int v) {
        this.fqH = v;
        canvas0.save();
        canvas0.translate(0.0f, ((float)v) / 2.0f);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, paint0, v);
        canvas0.restore();
    }

    public static int[] lambda$2nI_8gDDq1GJubM82795SLNJblo(HSIPerceptionLayer hSIPerceptionLayer0, int[] arr_v, int[] arr_v1) {
    }

    public static List lambda$7gg1GGy9oZvXovq0SZ76N7xiUrY(HSIPerceptionLayer hSIPerceptionLayer0, int[] arr_v) {
    }

    public static void lambda$A37kS4q4UQnjY47dxCWUn8YCJrA(HSIPerceptionLayer hSIPerceptionLayer0, List list0) {
    }

    public static void lambda$J0si__Yk5gUkQFXEXgE_W2OFGHU(HSIPerceptionLayer hSIPerceptionLayer0, List list0) {
        hSIPerceptionLayer0.v(list0);
    }

    public static List lambda$qlwxGgkv0fLqD7mUUER01i5cjzo(HSIPerceptionLayer hSIPerceptionLayer0, int[] arr_v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.pfd.hsi.HSIContract$HSILayer
    public void onStop() {
    }

    private void u(List list0) throws Exception {
    }

    private void v(List list0) throws Exception {
    }
}

