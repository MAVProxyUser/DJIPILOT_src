package androidx.core.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build.VERSION;

public final class AlarmManagerCompat {
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlarmManager alarmManager0, int v, long v1, PendingIntent pendingIntent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlarmManager alarmManager0, int v, long v1, PendingIntent pendingIntent0) {
        if(Build.VERSION.SDK_INT >= 19) {
            alarmManager0.setExact(v, v1, pendingIntent0);
            return;
        }
        alarmManager0.set(v, v1, pendingIntent0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlarmManager alarmManager0, int v, long v1, PendingIntent pendingIntent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlarmManager alarmManager0, long v, PendingIntent pendingIntent0, PendingIntent pendingIntent1) {
    }
}

