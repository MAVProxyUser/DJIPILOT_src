package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback.OnSharedElementsReadyListener;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.content.IntentSender;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.DragEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.DragAndDropPermissionsCompat;
import java.util.List;
import java.util.Map;

public class ActivityCompat extends ContextCompat {
    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int arg1, String[] arg2, int[] arg3);
    }

    public interface PermissionCompatDelegate {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity arg1, String[] arg2, int arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity arg1, int arg2, int arg3, Intent arg4);
    }

    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int arg1);
    }

    static class SharedElementCallback21Impl extends SharedElementCallback {
        private final androidx.core.app.SharedElementCallback Jd;

        SharedElementCallback21Impl(androidx.core.app.SharedElementCallback sharedElementCallback0) {
            this.Jd = sharedElementCallback0;
        }

        @Override  // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view0, Matrix matrix0, RectF rectF0) {
            return this.Jd.onCaptureSharedElementSnapshot(view0, matrix0, rectF0);
        }

        @Override  // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context0, Parcelable parcelable0) {
            return this.Jd.onCreateSnapshotView(context0, parcelable0);
        }

        @Override  // android.app.SharedElementCallback
        public void onMapSharedElements(List list0, Map map0) {
        }

        @Override  // android.app.SharedElementCallback
        public void onRejectSharedElements(List list0) {
        }

        @Override  // android.app.SharedElementCallback
        public void onSharedElementEnd(List list0, List list1, List list2) {
        }

        @Override  // android.app.SharedElementCallback
        public void onSharedElementStart(List list0, List list1, List list2) {
        }

        @Override  // android.app.SharedElementCallback
        public void onSharedElementsArrived(List list0, List list1, SharedElementCallback.OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener0) {

            class androidx.core.app.ActivityCompat.SharedElementCallback21Impl.1 implements OnSharedElementsReadyListener {
                final SharedElementCallback.OnSharedElementsReadyListener Je;
                final SharedElementCallback21Impl Jf;

                androidx.core.app.ActivityCompat.SharedElementCallback21Impl.1(SharedElementCallback21Impl activityCompat$SharedElementCallback21Impl0, SharedElementCallback.OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener0) {
                }

                @Override  // androidx.core.app.SharedElementCallback$OnSharedElementsReadyListener
                public void onSharedElementsReady() {
                }
            }

        }
    }

    private static PermissionCompatDelegate Jb;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
        if(Build.VERSION.SDK_INT >= 21) {
            activity0.postponeEnterTransition();
        }
    }

    public static Uri Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, androidx.core.app.SharedElementCallback sharedElementCallback0) {
        if(Build.VERSION.SDK_INT >= 21) {
            activity0.setExitSharedElementCallback((sharedElementCallback0 == null ? null : new SharedElementCallback21Impl(sharedElementCallback0)));
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, int v) {
    }

    public static DragAndDropPermissionsCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, DragEvent dragEvent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, Intent intent0, int v, Bundle bundle0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
        if(Build.VERSION.SDK_INT >= 16) {
            activity0.startIntentSenderForResult(intentSender0, v, intent0, v1, v2, v3, bundle0);
            return;
        }
        activity0.startIntentSenderForResult(intentSender0, v, intent0, v1, v2, v3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, androidx.core.app.SharedElementCallback sharedElementCallback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String[] arr_s, int v) {

        class androidx.core.app.ActivityCompat.1 implements Runnable {
            final String[] Jc;
            final Activity val$activity;
            final int val$requestCode;

            androidx.core.app.ActivityCompat.1(String[] arr_s, Activity activity0, int v) {
            }

            @Override
            public void run() {
            }
        }

    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PermissionCompatDelegate activityCompat$PermissionCompatDelegate0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String s) {
    }

    public static PermissionCompatDelegate et() {
        return ActivityCompat.Jb;
    }
}

