package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.DeadObjectException;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings.Secure;
import android.support.v4.app.INotificationSideChannel.Stub;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class NotificationManagerCompat {
    static class CancelTask implements Task {
        final boolean Oy;
        final int id;
        final String packageName;
        final String tag;

        CancelTask(String s) {
        }

        CancelTask(String s, int v, String s1) {
        }

        @Override  // androidx.core.app.NotificationManagerCompat$Task
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INotificationSideChannel iNotificationSideChannel0) throws RemoteException {
            if(this.Oy) {
                iNotificationSideChannel0.cancelAll(this.packageName);
                return;
            }
            iNotificationSideChannel0.cancel(this.packageName, this.id, this.tag);
        }

        @Override
        public String toString() {
        }
    }

    static class NotifyTask implements Task {
        final Notification Oz;
        final int id;
        final String packageName;
        final String tag;

        NotifyTask(String s, int v, String s1, Notification notification0) {
        }

        @Override  // androidx.core.app.NotificationManagerCompat$Task
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INotificationSideChannel iNotificationSideChannel0) throws RemoteException {
        }

        @Override
        public String toString() {
        }
    }

    static class ServiceConnectedEvent {
        final ComponentName OA;
        final IBinder OB;

        ServiceConnectedEvent(ComponentName componentName0, IBinder iBinder0) {
        }
    }

    static class SideChannelManager implements ServiceConnection, Handler.Callback {
        static class ListenerRecord {
            final ComponentName OA;
            boolean OI;
            INotificationSideChannel OJ;
            ArrayDeque OL;
            int retryCount;

            ListenerRecord(ComponentName componentName0) {
                this.OI = false;
                this.OL = new ArrayDeque();
                this.retryCount = 0;
                this.OA = componentName0;
            }
        }

        private static final int OC;
        private static final int OD;
        private static final int OE;
        private static final int OF;
        private final Map OG;
        private Set OH;
        private final Context mContext;
        private final Handler mHandler;
        private final HandlerThread mHandlerThread;

        SideChannelManager(Context context0) {
            this.OG = new HashMap();
            this.OH = new HashSet();
            this.mContext = context0;
            this.mHandlerThread = new HandlerThread("NotificationManagerCompat");
            this.mHandlerThread.start();
            this.mHandler = new Handler(this.mHandlerThread.getLooper(), this);
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0) {
            if(Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + notificationManagerCompat$SideChannelManager$ListenerRecord0.OA + ", " + notificationManagerCompat$SideChannelManager$ListenerRecord0.OL.size() + " queued tasks");
            }
            if(notificationManagerCompat$SideChannelManager$ListenerRecord0.OL.isEmpty()) {
                return;
            }
            if((this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0)) && notificationManagerCompat$SideChannelManager$ListenerRecord0.OJ != null) {
                while(true) {
                    Task notificationManagerCompat$Task0 = (Task)notificationManagerCompat$SideChannelManager$ListenerRecord0.OL.peek();
                    if(notificationManagerCompat$Task0 == null) {
                        break;
                    }
                    try {
                        if(Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Sending task " + notificationManagerCompat$Task0);
                        }
                        notificationManagerCompat$Task0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0.OJ);
                        notificationManagerCompat$SideChannelManager$ListenerRecord0.OL.remove();
                    }
                    catch(DeadObjectException unused_ex) {
                        if(Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Remote service has died: " + notificationManagerCompat$SideChannelManager$ListenerRecord0.OA);
                        }
                        break;
                    }
                    catch(RemoteException remoteException0) {
                        Log.w("NotifManCompat", "RemoteException communicating with " + notificationManagerCompat$SideChannelManager$ListenerRecord0.OA, remoteException0);
                        break;
                    }
                }
                if(!notificationManagerCompat$SideChannelManager$ListenerRecord0.OL.isEmpty()) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0);
                }
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0);
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0) {
            ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0 = (ListenerRecord)this.OG.get(componentName0);
            if(notificationManagerCompat$SideChannelManager$ListenerRecord0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0);
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Task notificationManagerCompat$Task0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0) {
            ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0 = (ListenerRecord)this.OG.get(componentName0);
            if(notificationManagerCompat$SideChannelManager$ListenerRecord0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0);
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Task notificationManagerCompat$Task0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentName componentName0, IBinder iBinder0) {
            ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0 = (ListenerRecord)this.OG.get(componentName0);
            if(notificationManagerCompat$SideChannelManager$ListenerRecord0 != null) {
                notificationManagerCompat$SideChannelManager$ListenerRecord0.OJ = Stub.asInterface(iBinder0);
                notificationManagerCompat$SideChannelManager$ListenerRecord0.retryCount = 0;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationManagerCompat$SideChannelManager$ListenerRecord0);
            }
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListenerRecord notificationManagerCompat$SideChannelManager$ListenerRecord0) {
        }

        private void fq() {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }

        @Override  // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        }

        @Override  // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName0) {
            if(Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName0);
            }
            this.mHandler.obtainMessage(2, componentName0).sendToTarget();
        }
    }

    interface Task {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(INotificationSideChannel arg1) throws RemoteException;
    }

    public static final int IMPORTANCE_DEFAULT;
    public static final int IMPORTANCE_HIGH;
    public static final int IMPORTANCE_LOW;
    public static final int IMPORTANCE_MAX;
    public static final int IMPORTANCE_MIN;
    public static final int IMPORTANCE_NONE;
    public static final int IMPORTANCE_UNSPECIFIED;
    private static final String Ol;
    private static final String Om;
    public static final String Oo;
    public static final String Op;
    static final int Oq;
    private static final int Or;
    private static final int Os;
    private static final String Ot;
    private static final Object Ou;
    private static String Ov;
    private static Set Ow;
    private static SideChannelManager Ox;
    private static final String TAG;
    private final Context mContext;
    private final NotificationManager mNotificationManager;
    private static final Object sLock;

    static {
        NotificationManagerCompat.Ou = new Object();
        NotificationManagerCompat.Ow = new HashSet();
        NotificationManagerCompat.sLock = new Object();
    }

    private NotificationManagerCompat(Context context0) {
    }

    private static boolean Wwwwwwwwwwwww(Notification notification0) {
    }

    public static Set Wwwwwwwwwwwwwwwwwww(Context context0) {
        String s = Settings.Secure.getString(context0.getContentResolver(), "enabled_notification_listeners");
        Object object0 = NotificationManagerCompat.Ou;
        __monitor_enter(object0);
        if(s != null) {
            try {
                if(!s.equals(NotificationManagerCompat.Ov)) {
                    String[] arr_s = s.split(":", -1);
                    HashSet hashSet0 = new HashSet(arr_s.length);
                    for(int v = 0; v < arr_s.length; ++v) {
                        ComponentName componentName0 = ComponentName.unflattenFromString(arr_s[v]);
                        if(componentName0 != null) {
                            hashSet0.add(componentName0.getPackageName());
                        }
                    }
                    NotificationManagerCompat.Ow = hashSet0;
                    NotificationManagerCompat.Ov = s;
                }
            label_16:
                __monitor_exit(object0);
                return NotificationManagerCompat.Ow;
            label_19:
                __monitor_exit(object0);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_19;
            }
        }
        goto label_16;
    }

    public static NotificationManagerCompat Wwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Task notificationManagerCompat$Task0) {
    }

    public boolean areNotificationsEnabled() {
        if(Build.VERSION.SDK_INT >= 24) {
            return this.mNotificationManager.areNotificationsEnabled();
        }
        if(Build.VERSION.SDK_INT >= 19) {
            AppOpsManager appOpsManager0 = (AppOpsManager)this.mContext.getSystemService("appops");
            int v = this.mContext.getApplicationInfo().uid;
            try {
                Class class0 = Class.forName(AppOpsManager.class.getName());
                int v1 = (int)(((Integer)class0.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager0, ((int)(((Integer)class0.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)))), v, "com.dji.industry.pilot")));
                return v1 == 0;
            }
            catch(ClassNotFoundException | NoSuchMethodException | NoSuchFieldException | InvocationTargetException | IllegalAccessException | RuntimeException unused_ex) {
                return true;
            }
        }
        return true;
    }

    public void cancel(int v) {
        this.cancel(null, v);
    }

    public void cancel(String s, int v) {
        this.mNotificationManager.cancel(s, v);
        if(Build.VERSION.SDK_INT <= 19) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CancelTask("com.dji.industry.pilot", v, s));
        }
    }

    public void cancelAll() {
    }

    public void createNotificationChannel(NotificationChannel notificationChannel0) {
    }

    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup0) {
    }

    public void createNotificationChannelGroups(List list0) {
        if(Build.VERSION.SDK_INT >= 26) {
            this.mNotificationManager.createNotificationChannelGroups(list0);
        }
    }

    public void createNotificationChannels(List list0) {
    }

    public void deleteNotificationChannel(String s) {
    }

    public void deleteNotificationChannelGroup(String s) {
    }

    public int getImportance() {
        return Build.VERSION.SDK_INT < 24 ? -1000 : this.mNotificationManager.getImportance();
    }

    public NotificationChannel getNotificationChannel(String s) {
    }

    public NotificationChannelGroup getNotificationChannelGroup(String s) {
    }

    public List getNotificationChannelGroups() {
        return Build.VERSION.SDK_INT < 26 ? Collections.emptyList() : this.mNotificationManager.getNotificationChannelGroups();
    }

    public List getNotificationChannels() {
        return Build.VERSION.SDK_INT < 26 ? Collections.emptyList() : this.mNotificationManager.getNotificationChannels();
    }

    public void notify(int v, Notification notification0) {
    }

    public void notify(String s, int v, Notification notification0) {
    }
}

