package androidx.core.app;

import android.app.Notification.Builder;
import android.app.Notification;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.RemoteViews;
import java.util.List;

class NotificationCompatBuilder implements NotificationBuilderWithBuilderAccessor {
    private RemoteViews LP;
    private RemoteViews LQ;
    private RemoteViews LR;
    private int LY;
    private final Builder NE;
    private final List NF;
    private final Notification.Builder mBuilder;
    private final Bundle mExtras;

    NotificationCompatBuilder(Builder notificationCompat$Builder0) {
    }

    private void Wwwwwwwwwwwwwww(Notification notification0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
    }

    public Notification build() {
    }

    @Override  // androidx.core.app.NotificationBuilderWithBuilderAccessor
    public Notification.Builder eN() {
    }

    protected Notification fo() {
        if(Build.VERSION.SDK_INT >= 26) {
            return this.mBuilder.build();
        }
        if(Build.VERSION.SDK_INT >= 24) {
            Notification notification0 = this.mBuilder.build();
            if(this.LY != 0) {
                if(notification0.getGroup() != null && (notification0.flags & 0x200) != 0 && this.LY == 2) {
                    this.Wwwwwwwwwwwwwww(notification0);
                }
                if(notification0.getGroup() != null && (notification0.flags & 0x200) == 0 && this.LY == 1) {
                    this.Wwwwwwwwwwwwwww(notification0);
                }
            }
            return notification0;
        }
        if(Build.VERSION.SDK_INT >= 21) {
            this.mBuilder.setExtras(this.mExtras);
            Notification notification1 = this.mBuilder.build();
            RemoteViews remoteViews0 = this.LP;
            if(remoteViews0 != null) {
                notification1.contentView = remoteViews0;
            }
            RemoteViews remoteViews1 = this.LQ;
            if(remoteViews1 != null) {
                notification1.bigContentView = remoteViews1;
            }
            RemoteViews remoteViews2 = this.LR;
            if(remoteViews2 != null) {
                notification1.headsUpContentView = remoteViews2;
            }
            if(this.LY != 0) {
                if(notification1.getGroup() != null && (notification1.flags & 0x200) != 0 && this.LY == 2) {
                    this.Wwwwwwwwwwwwwww(notification1);
                }
                if(notification1.getGroup() != null && (notification1.flags & 0x200) == 0 && this.LY == 1) {
                    this.Wwwwwwwwwwwwwww(notification1);
                }
            }
            return notification1;
        }
        if(Build.VERSION.SDK_INT >= 20) {
            this.mBuilder.setExtras(this.mExtras);
            Notification notification2 = this.mBuilder.build();
            RemoteViews remoteViews3 = this.LP;
            if(remoteViews3 != null) {
                notification2.contentView = remoteViews3;
            }
            RemoteViews remoteViews4 = this.LQ;
            if(remoteViews4 != null) {
                notification2.bigContentView = remoteViews4;
            }
            if(this.LY != 0) {
                if(notification2.getGroup() != null && (notification2.flags & 0x200) != 0 && this.LY == 2) {
                    this.Wwwwwwwwwwwwwww(notification2);
                }
                if(notification2.getGroup() != null && (notification2.flags & 0x200) == 0 && this.LY == 1) {
                    this.Wwwwwwwwwwwwwww(notification2);
                }
            }
            return notification2;
        }
        if(Build.VERSION.SDK_INT >= 19) {
            SparseArray sparseArray0 = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.NF);
            if(sparseArray0 != null) {
                this.mExtras.putSparseParcelableArray("android.support.actionExtras", sparseArray0);
            }
            this.mBuilder.setExtras(this.mExtras);
            Notification notification3 = this.mBuilder.build();
            RemoteViews remoteViews5 = this.LP;
            if(remoteViews5 != null) {
                notification3.contentView = remoteViews5;
            }
            RemoteViews remoteViews6 = this.LQ;
            if(remoteViews6 != null) {
                notification3.bigContentView = remoteViews6;
            }
            return notification3;
        }
        if(Build.VERSION.SDK_INT >= 16) {
            Notification notification4 = this.mBuilder.build();
            Bundle bundle0 = NotificationCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification4);
            Bundle bundle1 = new Bundle(this.mExtras);
            for(Object object0: this.mExtras.keySet()) {
                String s = (String)object0;
                if(!bundle0.containsKey(s)) {
                    continue;
                }
                bundle1.remove(s);
            }
            bundle0.putAll(bundle1);
            SparseArray sparseArray1 = NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.NF);
            if(sparseArray1 != null) {
                NotificationCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification4).putSparseParcelableArray("android.support.actionExtras", sparseArray1);
            }
            RemoteViews remoteViews7 = this.LP;
            if(remoteViews7 != null) {
                notification4.contentView = remoteViews7;
            }
            RemoteViews remoteViews8 = this.LQ;
            if(remoteViews8 != null) {
                notification4.bigContentView = remoteViews8;
            }
            return notification4;
        }
        return this.mBuilder.getNotification();
    }
}

