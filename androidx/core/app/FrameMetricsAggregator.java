package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window.OnFrameMetricsAvailableListener;
import android.view.Window;
import java.util.ArrayList;

public class FrameMetricsAggregator {
    static class FrameMetricsApi24Impl extends FrameMetricsBaseImpl {
        private static final int JP;
        private static final int JQ;
        int JR;
        SparseIntArray[] JS;
        private static HandlerThread JT;
        private static Handler JU;
        Window.OnFrameMetricsAvailableListener JV;
        private ArrayList mActivities;

        static {
        }

        FrameMetricsApi24Impl(int v) {
        }

        @Override  // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        public SparseIntArray[] Wwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SparseIntArray sparseIntArray0, long v) {
        }

        @Override  // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        public void add(Activity activity0) {
        }

        @Override  // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        public SparseIntArray[] eB() {
        }

        @Override  // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        public SparseIntArray[] eC() {
        }

        @Override  // androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl
        public SparseIntArray[] eD() {
            return this.JS;
        }

        class androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1 implements Window.OnFrameMetricsAvailableListener {
            final FrameMetricsApi24Impl JW;

            androidx.core.app.FrameMetricsAggregator.FrameMetricsApi24Impl.1(FrameMetricsApi24Impl frameMetricsAggregator$FrameMetricsApi24Impl0) {
            }

            @Override  // android.view.Window$OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window0, FrameMetrics frameMetrics0, int v) {
            }
        }

    }

    static class FrameMetricsBaseImpl {
        public SparseIntArray[] Wwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
        }

        public void add(Activity activity0) {
        }

        public SparseIntArray[] eB() {
        }

        public SparseIntArray[] eC() {
            return null;
        }

        public SparseIntArray[] eD() {
        }
    }

    public @interface MetricType {
    }

    public static final int ANIMATION_DURATION;
    public static final int DRAW_DURATION;
    public static final int JB;
    public static final int JC;
    public static final int JD;
    public static final int JE;
    public static final int JF;
    public static final int JG;
    public static final int JH;
    private static final int JI;
    public static final int JJ;
    public static final int JK;
    public static final int JL;
    public static final int JM;
    public static final int JN;
    private FrameMetricsBaseImpl JO;
    public static final int Jy;
    public static final int Jz;
    public static final int LAYOUT_MEASURE_DURATION;
    public static final int SYNC_DURATION;
    public static final int TOTAL_DURATION;

    public FrameMetricsAggregator() {
    }

    public FrameMetricsAggregator(int v) {
    }

    public SparseIntArray[] Wwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
        return this.JO.Wwwwwwwwwwwwwwwwwwwwwwww(activity0);
    }

    public void add(Activity activity0) {
    }

    public SparseIntArray[] eB() {
    }

    public SparseIntArray[] eC() {
    }

    public SparseIntArray[] eD() {
    }
}

