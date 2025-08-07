package androidx.core.app;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View;
import androidx.core.util.Pair;

public class ActivityOptionsCompat {
    static class ActivityOptionsCompatImpl extends ActivityOptionsCompat {
        private final ActivityOptions Jg;

        ActivityOptionsCompatImpl(ActivityOptions activityOptions0) {
            this.Jg = activityOptions0;
        }

        @Override  // androidx.core.app.ActivityOptionsCompat
        public ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
        }

        @Override  // androidx.core.app.ActivityOptionsCompat
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityOptionsCompat activityOptionsCompat0) {
        }

        @Override  // androidx.core.app.ActivityOptionsCompat
        public Rect getLaunchBounds() {
        }

        @Override  // androidx.core.app.ActivityOptionsCompat
        public void requestUsageTimeReport(PendingIntent pendingIntent0) {
        }

        @Override  // androidx.core.app.ActivityOptionsCompat
        public Bundle toBundle() {
        }
    }

    public static final String EXTRA_USAGE_TIME_REPORT;
    public static final String EXTRA_USAGE_TIME_REPORT_PACKAGES;

    public ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, View view0, String s) {
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, Pair[] arr_pair) {
        if(Build.VERSION.SDK_INT >= 21) {
            android.util.Pair[] arr_pair1 = null;
            if(arr_pair != null) {
                arr_pair1 = new android.util.Pair[arr_pair.length];
                for(int v = 0; v < arr_pair.length; ++v) {
                    arr_pair1[v] = android.util.Pair.create(arr_pair[v].first, arr_pair[v].second);
                }
            }
            return new ActivityOptionsCompatImpl(ActivityOptions.makeSceneTransitionAnimation(activity0, arr_pair1));
        }
        return new ActivityOptionsCompat();
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    public static ActivityOptionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Bitmap bitmap0, int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityOptionsCompat activityOptionsCompat0) {
    }

    public static ActivityOptionsCompat eu() {
    }

    public static ActivityOptionsCompat ev() {
    }

    public Rect getLaunchBounds() {
    }

    public void requestUsageTimeReport(PendingIntent pendingIntent0) {
    }

    public Bundle toBundle() {
    }
}

