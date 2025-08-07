package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

public final class TaskStackBuilder implements Iterable {
    public interface SupportParentable {
        Intent getSupportParentActivityIntent();
    }

    private final ArrayList Pw;
    private final Context Px;
    private static final String TAG;

    private TaskStackBuilder(Context context0) {
    }

    public TaskStackBuilder Wwwwwwwwwwwwwwww(Activity activity0) {
    }

    public static TaskStackBuilder Wwwwwwwwwwwwwwwww(Context context0) {
    }

    public static TaskStackBuilder Wwwwwwwwwwwwwwwwww(Context context0) {
    }

    public TaskStackBuilder Wwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        ComponentName componentName0 = intent0.getComponent();
        if(componentName0 == null) {
            componentName0 = intent0.resolveActivity(this.Px.getPackageManager());
        }
        if(componentName0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(componentName0);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(intent0);
        return this;
    }

    public TaskStackBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    public TaskStackBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0) {
    }

    public TaskStackBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) {
    }

    public Intent Xxxxxxxxxxx(int v) {
    }

    public Intent editIntentAt(int v) {
    }

    public int getIntentCount() {
    }

    public Intent[] getIntents() {
    }

    public PendingIntent getPendingIntent(int v, int v1) {
        return this.getPendingIntent(v, v1, null);
    }

    public PendingIntent getPendingIntent(int v, int v1, Bundle bundle0) {
    }

    @Override
    public Iterator iterator() {
    }

    public void startActivities() {
    }

    public void startActivities(Bundle bundle0) {
    }
}

