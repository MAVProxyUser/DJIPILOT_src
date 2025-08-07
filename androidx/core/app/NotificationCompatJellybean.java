package androidx.core.app;

import android.app.Notification.Builder;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

class NotificationCompatJellybean {
    private static final String KEY_TITLE;
    static final String NL;
    static final String NM;
    private static final String NN;
    private static final String NP;
    private static final String NQ;
    private static final String NR;
    private static final String NT;
    private static final String NU;
    private static final String NV;
    private static final String NW;
    private static final String NX;
    private static final String NY;
    private static final String NZ;
    private static final String Oa;
    private static final Object Ob;
    private static Field Oc;
    private static boolean Od;
    private static final Object Oe;
    private static Field Of;
    private static Field Og;
    private static Field Oh;
    private static Field Oi;
    private static boolean Oj;
    public static final String TAG;

    static {
    }

    private static Object[] Wwwwwwwwwwwwww(Notification notification0) {
    }

    private static RemoteInput Wwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
    }

    static Action Wwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        Bundle bundle1 = bundle0.getBundle("extras");
        if(bundle1 != null) {
            boolean z = bundle1.getBoolean("android.support.allowGeneratedReplies", false);
            return new Action(bundle0.getInt("icon"), bundle0.getCharSequence("title"), ((PendingIntent)bundle0.getParcelable("actionIntent")), bundle0.getBundle("extras"), NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, "remoteInputs")), NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, "dataOnlyRemoteInputs")), z, bundle0.getInt("semanticAction"), bundle0.getBoolean("showsUserInterface"), false);
        }
        return new Action(bundle0.getInt("icon"), bundle0.getCharSequence("title"), ((PendingIntent)bundle0.getParcelable("actionIntent")), bundle0.getBundle("extras"), NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, "remoteInputs")), NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0, "dataOnlyRemoteInputs")), false, bundle0.getInt("semanticAction"), bundle0.getBoolean("showsUserInterface"), false);
    }

    static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
    }

    public static SparseArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0) {
    }

    private static Bundle[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    private static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput remoteInput0) {
    }

    public static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification.Builder notification$Builder0, Action notificationCompat$Action0) {
        IconCompat iconCompat0 = notificationCompat$Action0.eO();
        notification$Builder0.addAction((iconCompat0 == null ? 0 : iconCompat0.getResId()), notificationCompat$Action0.getTitle(), notificationCompat$Action0.getActionIntent());
        Bundle bundle0 = new Bundle(notificationCompat$Action0.getExtras());
        if(notificationCompat$Action0.eP() != null) {
            bundle0.putParcelableArray("android.support.remoteInputs", NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationCompat$Action0.eP()));
        }
        if(notificationCompat$Action0.eQ() != null) {
            bundle0.putParcelableArray("android.support.dataRemoteInputs", NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationCompat$Action0.eQ()));
        }
        bundle0.putBoolean("android.support.allowGeneratedReplies", notificationCompat$Action0.getAllowGeneratedReplies());
        return bundle0;
    }

    public static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, PendingIntent pendingIntent0, Bundle bundle0) {
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0, int v) {
        Action notificationCompat$Action0;
        Bundle bundle1;
        Object object0 = NotificationCompatJellybean.Oe;
        synchronized(object0) {
            try {
                Object[] arr_object = NotificationCompatJellybean.Wwwwwwwwwwwwww(notification0);
                if(arr_object == null) {
                    return null;
                }
                Object object1 = arr_object[v];
                Bundle bundle0 = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification0);
                if(bundle0 == null) {
                    bundle1 = null;
                }
                else {
                    SparseArray sparseArray0 = bundle0.getSparseParcelableArray("android.support.actionExtras");
                    if(sparseArray0 == null) {
                        bundle1 = null;
                        notificationCompat$Action0 = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Og.getInt(object1), ((CharSequence)NotificationCompatJellybean.Oh.get(object1)), ((PendingIntent)NotificationCompatJellybean.Oi.get(object1)), bundle1);
                        return notificationCompat$Action0;
                    }
                    bundle1 = (Bundle)sparseArray0.get(v);
                }
                notificationCompat$Action0 = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationCompatJellybean.Og.getInt(object1), ((CharSequence)NotificationCompatJellybean.Oh.get(object1)), ((PendingIntent)NotificationCompatJellybean.Oi.get(object1)), bundle1);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.e("NotificationCompat", "Unable to access notification actions", illegalAccessException0);
                NotificationCompatJellybean.Oj = true;
                return null;
            }
            return notificationCompat$Action0;
        }
    }

    private static Bundle[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput[] arr_remoteInput) {
        if(arr_remoteInput == null) {
            return null;
        }
        Bundle[] arr_bundle = new Bundle[arr_remoteInput.length];
        for(int v = 0; v < arr_remoteInput.length; ++v) {
            arr_bundle[v] = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_remoteInput[v]);
        }
        return arr_bundle;
    }

    private static RemoteInput[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle[] arr_bundle) {
        if(arr_bundle == null) {
            return null;
        }
        RemoteInput[] arr_remoteInput = new RemoteInput[arr_bundle.length];
        for(int v = 0; v < arr_bundle.length; ++v) {
            arr_remoteInput[v] = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwww(arr_bundle[v]);
        }
        return arr_remoteInput;
    }

    private static boolean fp() {
    }
}

