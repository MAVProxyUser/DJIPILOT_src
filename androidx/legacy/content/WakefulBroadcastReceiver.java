package androidx.legacy.content;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;

public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {
    private static final String EXTRA_WAKE_LOCK_ID;
    private static int mNextId;
    private static final SparseArray sActiveWakeLocks;

    static {
    }

    public static boolean completeWakefulIntent(Intent intent0) {
    }

    public static ComponentName startWakefulService(Context context0, Intent intent0) {
    }
}

