package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.app.INotificationSideChannel.Stub;

public abstract class NotificationCompatSideChannelService extends Service {
    class NotificationSideChannelStub extends Stub {
        final NotificationCompatSideChannelService Ok;

        @Override  // android.support.v4.app.INotificationSideChannel
        public void cancel(String s, int v, String s1) throws RemoteException {
        }

        @Override  // android.support.v4.app.INotificationSideChannel
        public void cancelAll(String s) {
        }

        @Override  // android.support.v4.app.INotificationSideChannel
        public void notify(String s, int v, String s1, Notification notification0) throws RemoteException {
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    public abstract void cancel(String arg1, int arg2, String arg3);

    public abstract void cancelAll(String arg1);

    public abstract void notify(String arg1, int arg2, String arg3, Notification arg4);

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        if(intent0.getAction().equals("android.support.BIND_NOTIFICATION_SIDE_CHANNEL")) {
            return Build.VERSION.SDK_INT > 19 ? null : new NotificationSideChannelStub(this);
        }
        return null;
    }
}

