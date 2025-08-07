package androidx.media.app;

import android.app.Notification.DecoratedMediaCustomViewStyle;
import android.app.Notification.MediaStyle;
import android.app.Notification;
import android.app.PendingIntent;
import android.os.Build.VERSION;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.widget.RemoteViews;
import androidx.core.app.NotificationBuilderWithBuilderAccessor;
import androidx.core.app.NotificationCompat.Action;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.app.NotificationCompat.Style;
import androidx.media.R.id;
import androidx.media.R.integer;
import androidx.media.R.layout;

public class NotificationCompat {
    public static class DecoratedMediaCustomViewStyle extends MediaStyle {
        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            if(Build.VERSION.SDK_INT >= 24) {
                return null;
            }
            RemoteViews remoteViews0 = this.MS.fa() == null ? this.MS.eY() : this.MS.fa();
            if(remoteViews0 == null) {
                return null;
            }
            RemoteViews remoteViews1 = this.lu();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteViews1, remoteViews0);
            if(Build.VERSION.SDK_INT >= 21) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteViews1);
            }
            return remoteViews1;
        }

        @Override  // androidx.media.app.NotificationCompat$MediaStyle
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        @Override  // androidx.media.app.NotificationCompat$MediaStyle
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        @Override  // androidx.media.app.NotificationCompat$MediaStyle
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            if(Build.VERSION.SDK_INT >= 24) {
                notificationBuilderWithBuilderAccessor0.eN().setStyle(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Notification.DecoratedMediaCustomViewStyle()));
                return;
            }
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationBuilderWithBuilderAccessor0);
        }

        @Override  // androidx.media.app.NotificationCompat$MediaStyle
        int ao(int v) {
            return v > 3 ? layout.notification_template_big_media_custom : layout.notification_template_big_media_narrow_custom;
        }

        @Override  // androidx.media.app.NotificationCompat$MediaStyle
        int ls() {
        }
    }

    public static class MediaStyle extends Style {
        int[] avA;
        boolean avB;
        PendingIntent avC;
        private static final int avy;
        private static final int avz;
        Token mToken;

        public MediaStyle() {
        }

        public MediaStyle(Builder notificationCompat$Builder0) {
            this.avA = null;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationCompat$Builder0);
        }

        public MediaStyle O000000(boolean z) {
            if(Build.VERSION.SDK_INT < 21) {
                this.avB = z;
            }
            return this;
        }

        public static Token Wwwwwwwwwwww(Notification notification0) {
        }

        private RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
            RemoteViews remoteViews0 = new RemoteViews("com.dji.industry.pilot", layout.notification_media_action);
            remoteViews0.setImageViewResource(id.action0, notificationCompat$Action0.getIcon());
            if(notificationCompat$Action0.getActionIntent() != null) {
                remoteViews0.setOnClickPendingIntent(id.action0, notificationCompat$Action0.getActionIntent());
            }
            if(Build.VERSION.SDK_INT >= 15) {
                remoteViews0.setContentDescription(id.action0, notificationCompat$Action0.getTitle());
            }
            return remoteViews0;
        }

        public MediaStyle Wwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
            this.avA = arr_v;
            return this;
        }

        public MediaStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
            this.avC = pendingIntent0;
            return this;
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            return Build.VERSION.SDK_INT < 21 ? this.lu() : null;
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        public MediaStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Token mediaSessionCompat$Token0) {
        }

        Notification.MediaStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification.MediaStyle notification$MediaStyle0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            if(Build.VERSION.SDK_INT >= 21) {
                notificationBuilderWithBuilderAccessor0.eN().setStyle(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Notification.MediaStyle()));
                return;
            }
            if(this.avB) {
                notificationBuilderWithBuilderAccessor0.eN().setOngoing(true);
            }
        }

        int ao(int v) {
        }

        int ls() {
        }

        RemoteViews lt() {
            RemoteViews remoteViews0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, this.ls(), true);
            int v = this.MS.Li.size();
            int v1 = this.avA == null ? 0 : Math.min(this.avA.length, 3);
            remoteViews0.removeAllViews(id.media_actions);
            if(v1 > 0) {
                int v2 = 0;
                while(v2 < v1) {
                    if(v2 < v) {
                        RemoteViews remoteViews1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Action)this.MS.Li.get(this.avA[v2])));
                        remoteViews0.addView(id.media_actions, remoteViews1);
                        ++v2;
                        continue;
                    }
                    throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", v2, ((int)(v - 1))));
                }
            }
            if(this.avB) {
                remoteViews0.setViewVisibility(id.end_padder, 8);
                remoteViews0.setViewVisibility(id.cancel_action, 0);
                remoteViews0.setOnClickPendingIntent(id.cancel_action, this.avC);
                int v3 = this.MS.mContext.getResources().getInteger(integer.cancel_button_image_alpha);
                remoteViews0.setInt(id.cancel_action, "setAlpha", v3);
                return remoteViews0;
            }
            remoteViews0.setViewVisibility(id.end_padder, 0);
            remoteViews0.setViewVisibility(id.cancel_action, 8);
            return remoteViews0;
        }

        RemoteViews lu() {
        }
    }

}

