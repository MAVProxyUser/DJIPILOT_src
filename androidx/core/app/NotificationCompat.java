package androidx.core.app;

import android.app.Notification.Action;
import android.app.Notification.BubbleMetadata.Builder;
import android.app.Notification.BubbleMetadata;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput.Builder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes.Builder;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.style.TextAppearanceSpan;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.R.color;
import androidx.core.R.dimen;
import androidx.core.R.id;
import androidx.core.R.layout;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.List;

public class NotificationCompat {
    public static class Action {
        public static final class Builder {
            private boolean KE;
            private boolean KF;
            private int KG;
            private boolean KH;
            private final PendingIntent KI;
            private ArrayList KJ;
            private final IconCompat Kz;
            private final Bundle mExtras;
            private final CharSequence mTitle;

            public Builder(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
                this((v == 0 ? null : IconCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, "", v)), charSequence0, pendingIntent0, new Bundle(), null, true, 0, true, false);
            }

            public Builder(Action notificationCompat$Action0) {
            }

            public Builder(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0) {
                this(iconCompat0, charSequence0, pendingIntent0, new Bundle(), null, true, 0, true, false);
            }

            private Builder(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0, Bundle bundle0, RemoteInput[] arr_remoteInput, boolean z, int v, boolean z1, boolean z2) {
            }

            public Builder Kkkkkkkk(boolean z) {
            }

            public Builder Kkkkkkkkk(boolean z) {
            }

            public Builder Kkkkkkkkkk(boolean z) {
            }

            public Builder Ooo(int v) {
                this.KG = v;
                return this;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
                if(bundle0 != null) {
                    this.mExtras.putAll(bundle0);
                }
                return this;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Extender notificationCompat$Action$Extender0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteInput remoteInput0) {
                if(this.KJ == null) {
                    this.KJ = new ArrayList();
                }
                this.KJ.add(remoteInput0);
                return this;
            }

            private void eS() {
            }

            public Action eT() {
            }

            public Bundle getExtras() {
                return this.mExtras;
            }
        }

        public interface Extender {
            Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder arg1);
        }

        public @interface SemanticAction {
        }

        public static final class WearableExtender implements Extender {
            private static final String KK;
            private static final String KL;
            private static final String KM;
            private static final String KN;
            private static final String KQ;
            private static final int KR;
            private static final int KS;
            private static final int KT;
            private static final int KU;
            private CharSequence KV;
            private CharSequence KW;
            private CharSequence KX;
            private int mFlags;

            public WearableExtender() {
            }

            public WearableExtender(Action notificationCompat$Action0) {
            }

            public WearableExtender Kkkkk(boolean z) {
            }

            public WearableExtender Kkkkkk(boolean z) {
            }

            public WearableExtender Kkkkkkk(boolean z) {
            }

            public WearableExtender Wwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
            }

            public WearableExtender Wwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
            }

            public WearableExtender Wwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
            }

            @Override  // androidx.core.app.NotificationCompat$Action$Extender
            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder notificationCompat$Action$Builder0) {
                Bundle bundle0 = new Bundle();
                int v = this.mFlags;
                if(v != 1) {
                    bundle0.putInt("flags", v);
                }
                CharSequence charSequence0 = this.KV;
                if(charSequence0 != null) {
                    bundle0.putCharSequence("inProgressLabel", charSequence0);
                }
                CharSequence charSequence1 = this.KW;
                if(charSequence1 != null) {
                    bundle0.putCharSequence("confirmLabel", charSequence1);
                }
                CharSequence charSequence2 = this.KX;
                if(charSequence2 != null) {
                    bundle0.putCharSequence("cancelLabel", charSequence2);
                }
                notificationCompat$Action$Builder0.getExtras().putBundle("android.wearable.EXTENSIONS", bundle0);
                return notificationCompat$Action$Builder0;
            }

            @Override
            public Object clone() throws CloneNotSupportedException {
            }

            public WearableExtender eU() {
                WearableExtender notificationCompat$Action$WearableExtender0 = new WearableExtender();
                notificationCompat$Action$WearableExtender0.mFlags = this.mFlags;
                notificationCompat$Action$WearableExtender0.KV = this.KV;
                notificationCompat$Action$WearableExtender0.KW = this.KW;
                notificationCompat$Action$WearableExtender0.KX = this.KX;
                return notificationCompat$Action$WearableExtender0;
            }

            @Deprecated
            public CharSequence getCancelLabel() {
                return this.KX;
            }

            public CharSequence getConfirmLabel() {
            }

            public boolean getHintDisplayActionInline() {
            }

            public boolean getHintLaunchesActivity() {
            }

            @Deprecated
            public CharSequence getInProgressLabel() {
                return this.KV;
            }

            public boolean isAvailableOffline() {
            }

            private void setFlag(int v, boolean z) {
            }
        }

        private final RemoteInput[] KA;
        private final RemoteInput[] KD;
        private boolean KE;
        boolean KF;
        private final int KG;
        private final boolean KH;
        static final String Kx;
        static final String Ky;
        private IconCompat Kz;
        public static final int SEMANTIC_ACTION_ARCHIVE;
        public static final int SEMANTIC_ACTION_CALL;
        public static final int SEMANTIC_ACTION_DELETE;
        public static final int SEMANTIC_ACTION_MARK_AS_READ;
        public static final int SEMANTIC_ACTION_MARK_AS_UNREAD;
        public static final int SEMANTIC_ACTION_MUTE;
        public static final int SEMANTIC_ACTION_NONE;
        public static final int SEMANTIC_ACTION_REPLY;
        public static final int SEMANTIC_ACTION_THUMBS_DOWN;
        public static final int SEMANTIC_ACTION_THUMBS_UP;
        public static final int SEMANTIC_ACTION_UNMUTE;
        public PendingIntent actionIntent;
        public int icon;
        final Bundle mExtras;
        public CharSequence title;

        public Action(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
        }

        Action(int v, CharSequence charSequence0, PendingIntent pendingIntent0, Bundle bundle0, RemoteInput[] arr_remoteInput, RemoteInput[] arr_remoteInput1, boolean z, int v1, boolean z1, boolean z2) {
        }

        public Action(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0) {
        }

        Action(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0, Bundle bundle0, RemoteInput[] arr_remoteInput, RemoteInput[] arr_remoteInput1, boolean z, int v, boolean z1, boolean z2) {
        }

        public IconCompat eO() {
        }

        public RemoteInput[] eP() {
        }

        public RemoteInput[] eQ() {
        }

        public boolean eR() {
        }

        public PendingIntent getActionIntent() {
            return this.actionIntent;
        }

        public boolean getAllowGeneratedReplies() {
        }

        public Bundle getExtras() {
        }

        public int getIcon() {
        }

        public int getSemanticAction() {
        }

        public CharSequence getTitle() {
        }

        public boolean isContextual() {
            return this.KH;
        }
    }

    public @interface BadgeIconType {
    }

    public static class BigPictureStyle extends Style {
        private Bitmap KY;
        private Bitmap KZ;
        private boolean La;

        public BigPictureStyle() {
        }

        public BigPictureStyle(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
        }

        public BigPictureStyle Wwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public BigPictureStyle Wwwwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public BigPictureStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        }

        public BigPictureStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }
    }

    public static class BigTextStyle extends Style {
        private CharSequence Lb;

        public BigTextStyle() {
        }

        public BigTextStyle(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationCompat$Builder0);
        }

        public BigTextStyle Wwwwwwwwwwwwww(CharSequence charSequence0) {
            this.Lb = androidx.core.app.NotificationCompat.Builder.Wwwwwwww(charSequence0);
            return this;
        }

        public BigTextStyle Wwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public BigTextStyle Wwwwwwwwwwwwwwww(CharSequence charSequence0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }
    }

    public static final class BubbleMetadata {
        public static final class androidx.core.app.NotificationCompat.BubbleMetadata.Builder {
            private IconCompat Kz;
            private PendingIntent Lc;
            private int Ld;
            private int Le;
            private int mFlags;
            private PendingIntent mPendingIntent;

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Kkk(boolean z) {
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Kkkk(boolean z) {
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Lllllllllll(int v) {
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Llllllllllll(int v) {
            }

            private androidx.core.app.NotificationCompat.BubbleMetadata.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
                this.Lc = pendingIntent0;
                return this;
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
                if(pendingIntent0 != null) {
                    this.mPendingIntent = pendingIntent0;
                    return this;
                }
                throw new IllegalArgumentException("Bubble requires non-null pending intent");
            }

            public androidx.core.app.NotificationCompat.BubbleMetadata.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat iconCompat0) {
            }

            public BubbleMetadata eW() {
                PendingIntent pendingIntent0 = this.mPendingIntent;
                if(pendingIntent0 != null) {
                    IconCompat iconCompat0 = this.Kz;
                    if(iconCompat0 != null) {
                        return new BubbleMetadata(pendingIntent0, this.Lc, iconCompat0, this.Ld, this.Le, this.mFlags, null);
                    }
                    throw new IllegalStateException("Must supply an icon for the bubble");
                }
                throw new IllegalStateException("Must supply pending intent to bubble");
            }
        }

        private IconCompat Kz;
        private PendingIntent Lc;
        private int Ld;
        private int Le;
        private static final int Lf;
        private static final int Lg;
        private int mFlags;
        private PendingIntent mPendingIntent;

        private BubbleMetadata(PendingIntent pendingIntent0, PendingIntent pendingIntent1, IconCompat iconCompat0, int v, int v1, int v2) {
        }

        BubbleMetadata(PendingIntent pendingIntent0, PendingIntent pendingIntent1, IconCompat iconCompat0, int v, int v1, int v2, androidx.core.app.NotificationCompat.1 notificationCompat$10) {
        }

        public static Notification.BubbleMetadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleMetadata notificationCompat$BubbleMetadata0) {
            if(notificationCompat$BubbleMetadata0 == null) {
                return null;
            }
            Notification.BubbleMetadata.Builder notification$BubbleMetadata$Builder0 = new Notification.BubbleMetadata.Builder().setAutoExpandBubble(notificationCompat$BubbleMetadata0.getAutoExpandBubble()).setDeleteIntent(notificationCompat$BubbleMetadata0.getDeleteIntent()).setIcon(notificationCompat$BubbleMetadata0.eV().gm()).setIntent(notificationCompat$BubbleMetadata0.getIntent()).setSuppressNotification(notificationCompat$BubbleMetadata0.isNotificationSuppressed());
            if(notificationCompat$BubbleMetadata0.getDesiredHeight() != 0) {
                notification$BubbleMetadata$Builder0.setDesiredHeight(notificationCompat$BubbleMetadata0.getDesiredHeight());
            }
            if(notificationCompat$BubbleMetadata0.getDesiredHeightResId() != 0) {
                notification$BubbleMetadata$Builder0.setDesiredHeightResId(notificationCompat$BubbleMetadata0.getDesiredHeightResId());
            }
            return notification$BubbleMetadata$Builder0.build();
        }

        public static BubbleMetadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification.BubbleMetadata notification$BubbleMetadata0) {
        }

        public IconCompat eV() {
        }

        public boolean getAutoExpandBubble() {
            return (this.mFlags & 1) != 0;
        }

        public PendingIntent getDeleteIntent() {
        }

        public int getDesiredHeight() {
        }

        public int getDesiredHeightResId() {
        }

        public PendingIntent getIntent() {
        }

        public boolean isNotificationSuppressed() {
            return (this.mFlags & 2) != 0;
        }
    }

    public static class androidx.core.app.NotificationCompat.Builder {
        int Az;
        int LA;
        int LC;
        boolean LE;
        String LG;
        boolean LH;
        String LI;
        boolean LJ;
        boolean LK;
        boolean LM;
        String LN;
        Notification LO;
        RemoteViews LP;
        RemoteViews LQ;
        RemoteViews LR;
        String LT;
        int LU;
        String LV;
        long LX;
        int LY;
        boolean LZ;
        private static final int Lh;
        public ArrayList Li;
        ArrayList Lj;
        CharSequence Lk;
        CharSequence Lm;
        PendingIntent Ln;
        RemoteViews Lo;
        Bitmap Lp;
        CharSequence Lq;
        int Lr;
        int Ls;
        boolean Lt;
        boolean Lv;
        boolean Lw;
        Style Lx;
        CharSequence Ly;
        CharSequence[] Lz;
        BubbleMetadata Ma;
        boolean Mb;
        public ArrayList Mc;
        int mColor;
        PendingIntent mContentIntent;
        public Context mContext;
        Bundle mExtras;
        Notification mNotification;

        public androidx.core.app.NotificationCompat.Builder(Context context0) {
        }

        public androidx.core.app.NotificationCompat.Builder(Context context0, String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Illllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illlllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illlllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illllllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illlllllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illllllllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illlllllllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Illllllllllllllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Kk(boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Kkkkkkkkk(int v, int v1) {
            this.mNotification.icon = v;
            this.mNotification.iconLevel = v1;
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Lll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Llll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Lllll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Llllll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Lllllll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Llllllll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Lllllllll(int v) {
        }

        public androidx.core.app.NotificationCompat.Builder Llllllllll(int v) {
        }

        protected static CharSequence Wwwwwwww(CharSequence charSequence0) {
            if(charSequence0 == null) {
                return null;
            }
            return charSequence0.length() <= 0x1400 ? charSequence0 : charSequence0.subSequence(0, 0x1400);
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwww(CharSequence charSequence0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwww(CharSequence charSequence0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwww(CharSequence charSequence0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwww(CharSequence charSequence0) {
            this.Lm = androidx.core.app.NotificationCompat.Builder.Wwwwwwww(charSequence0);
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwww(CharSequence charSequence0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwww(Notification notification0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwww(String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwww(String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwww(String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwww(String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwww(String s) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwww(String s) {
            this.LN = s;
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
        }

        private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
            if(bitmap0 != null && Build.VERSION.SDK_INT < 27) {
                Resources resources0 = this.mContext.getResources();
                int v = resources0.getDimensionPixelSize(dimen.compat_notification_large_icon_max_width);
                int v1 = resources0.getDimensionPixelSize(dimen.compat_notification_large_icon_max_height);
                if(bitmap0.getWidth() <= v && bitmap0.getHeight() <= v1) {
                    return bitmap0;
                }
                double f = Math.min(((double)v) / ((double)Math.max(1, bitmap0.getWidth())), ((double)v1) / ((double)Math.max(1, bitmap0.getHeight())));
                return Bitmap.createScaledBitmap(bitmap0, ((int)Math.ceil(((double)bitmap0.getWidth()) * f)), ((int)Math.ceil(((double)bitmap0.getHeight()) * f)), true);
            }
            return bitmap0;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
            this.Lp = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmap0);
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0) {
            this.mNotification.sound = uri0;
            this.mNotification.audioStreamType = -1;
            if(Build.VERSION.SDK_INT >= 21) {
                Notification notification0 = this.mNotification;
                notification0.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
            this.LA = v;
            this.LC = v1;
            this.LE = z;
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
            if(bundle0 != null) {
                Bundle bundle1 = this.mExtras;
                if(bundle1 == null) {
                    this.mExtras = new Bundle(bundle0);
                    return this;
                }
                bundle1.putAll(bundle0);
            }
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
            this.Lj.add(notificationCompat$Action0);
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BubbleMetadata notificationCompat$BubbleMetadata0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CharSequence charSequence0, PendingIntent pendingIntent0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0, boolean z) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, int v) {
            this.mNotification.sound = uri0;
            this.mNotification.audioStreamType = v;
            if(Build.VERSION.SDK_INT >= 21) {
                Notification notification0 = this.mNotification;
                notification0.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(v).build();
            }
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.core.app.NotificationCompat.Extender notificationCompat$Extender0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style notificationCompat$Style0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, RemoteViews remoteViews0) {
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v) {
            this.mNotification.vibrate = arr_v;
            return this;
        }

        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence[] arr_charSequence) {
            this.Lz = arr_charSequence;
            return this;
        }

        public Notification build() {
        }

        public androidx.core.app.NotificationCompat.Builder eX() {
            this.Mb = true;
            return this;
        }

        public RemoteViews eY() {
        }

        public RemoteViews eZ() {
        }

        public RemoteViews fa() {
        }

        public long fb() {
        }

        public BubbleMetadata fc() {
        }

        public int getColor() {
        }

        public Bundle getExtras() {
        }

        public Notification getNotification() {
        }

        public int getPriority() {
        }

        private void setFlag(int v, boolean z) {
            if(z) {
                this.mNotification.flags |= v;
                return;
            }
            this.mNotification.flags &= ~v;
        }
    }

    public static final class CarExtender implements androidx.core.app.NotificationCompat.Extender {
        public static class UnreadConversation {
            public static class androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder {
                private RemoteInput Ms;
                private PendingIntent Mt;
                private PendingIntent Mu;
                private long Mw;
                private final List Mx;
                private final String My;

                public androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder(String s) {
                }

                public androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder Wwwwwwwwwwwwwwwww(String s) {
                }

                public androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
                }

                public androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v) {
                }

                public androidx.core.app.NotificationCompat.CarExtender.UnreadConversation.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0, RemoteInput remoteInput0) {
                }

                public UnreadConversation ff() {
                    RemoteInput remoteInput0 = this.Ms;
                    PendingIntent pendingIntent0 = this.Mt;
                    PendingIntent pendingIntent1 = this.Mu;
                    long v = this.Mw;
                    return new UnreadConversation(((String[])this.Mx.toArray(new String[this.Mx.size()])), remoteInput0, pendingIntent0, pendingIntent1, new String[]{this.My}, v);
                }
            }

            private final String[] Mr;
            private final RemoteInput Ms;
            private final PendingIntent Mt;
            private final PendingIntent Mu;
            private final String[] Mv;
            private final long Mw;

            UnreadConversation(String[] arr_s, RemoteInput remoteInput0, PendingIntent pendingIntent0, PendingIntent pendingIntent1, String[] arr_s1, long v) {
            }

            public RemoteInput fe() {
            }

            public long getLatestTimestamp() {
            }

            public String[] getMessages() {
            }

            public String getParticipant() {
            }

            public String[] getParticipants() {
            }

            public PendingIntent getReadPendingIntent() {
            }

            public PendingIntent getReplyPendingIntent() {
            }
        }

        private static final String EXTRA_LARGE_ICON;
        private Bitmap Lp;
        static final String Md;
        private static final String Me;
        private static final String Mf;
        static final String Mg;
        private static final String Mh;
        private static final String Mi;
        private static final String Mj;
        private static final String Mk;
        private static final String Ml;
        private static final String Mn;
        private static final String Mo;
        private static final String Mp;
        private UnreadConversation Mq;
        private int mColor;

        public CarExtender() {
        }

        public CarExtender(Notification notification0) {
        }

        public CarExtender Ll(int v) {
        }

        public CarExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        }

        private static UnreadConversation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        @Deprecated
        public CarExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnreadConversation notificationCompat$CarExtender$UnreadConversation0) {
            this.Mq = notificationCompat$CarExtender$UnreadConversation0;
            return this;
        }

        private static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UnreadConversation notificationCompat$CarExtender$UnreadConversation0) {
            Bundle bundle0 = new Bundle();
            String s = notificationCompat$CarExtender$UnreadConversation0.getParticipants() == null || notificationCompat$CarExtender$UnreadConversation0.getParticipants().length <= 1 ? null : notificationCompat$CarExtender$UnreadConversation0.getParticipants()[0];
            Parcelable[] arr_parcelable = new Parcelable[notificationCompat$CarExtender$UnreadConversation0.getMessages().length];
            for(int v = 0; v < arr_parcelable.length; ++v) {
                Bundle bundle1 = new Bundle();
                bundle1.putString("text", notificationCompat$CarExtender$UnreadConversation0.getMessages()[v]);
                bundle1.putString("author", s);
                arr_parcelable[v] = bundle1;
            }
            bundle0.putParcelableArray("messages", arr_parcelable);
            RemoteInput remoteInput0 = notificationCompat$CarExtender$UnreadConversation0.fe();
            if(remoteInput0 != null) {
                bundle0.putParcelable("remote_input", new RemoteInput.Builder(remoteInput0.getResultKey()).setLabel(remoteInput0.getLabel()).setChoices(remoteInput0.getChoices()).setAllowFreeFormInput(remoteInput0.getAllowFreeFormInput()).addExtras(remoteInput0.getExtras()).build());
            }
            bundle0.putParcelable("on_reply", notificationCompat$CarExtender$UnreadConversation0.getReplyPendingIntent());
            bundle0.putParcelable("on_read", notificationCompat$CarExtender$UnreadConversation0.getReadPendingIntent());
            bundle0.putStringArray("participants", notificationCompat$CarExtender$UnreadConversation0.getParticipants());
            bundle0.putLong("timestamp", notificationCompat$CarExtender$UnreadConversation0.getLatestTimestamp());
            return bundle0;
        }

        @Override  // androidx.core.app.NotificationCompat$Extender
        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
        }

        public UnreadConversation fd() {
        }

        public int getColor() {
        }

        public Bitmap getLargeIcon() {
        }
    }

    public static class DecoratedCustomViewStyle extends Style {
        private static final int Mz;

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        private RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
            int v = notificationCompat$Action0.actionIntent == null ? 1 : 0;
            RemoteViews remoteViews0 = new RemoteViews("com.dji.industry.pilot", (v == 0 ? layout.notification_action : layout.notification_action_tombstone));
            Bitmap bitmap0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notificationCompat$Action0.eO(), this.MS.mContext.getResources().getColor(color.notification_action_color_filter));
            remoteViews0.setImageViewBitmap(id.action_image, bitmap0);
            remoteViews0.setTextViewText(id.action_text, notificationCompat$Action0.title);
            if(v == 0) {
                remoteViews0.setOnClickPendingIntent(id.action_container, notificationCompat$Action0.actionIntent);
            }
            if(Build.VERSION.SDK_INT >= 15) {
                remoteViews0.setContentDescription(id.action_container, notificationCompat$Action0.title);
            }
            return remoteViews0;
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        private RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0, boolean z) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }
    }

    public interface androidx.core.app.NotificationCompat.Extender {
        androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.core.app.NotificationCompat.Builder arg1);
    }

    public @interface GroupAlertBehavior {
    }

    public static class InboxStyle extends Style {
        private ArrayList MA;

        public InboxStyle() {
        }

        public InboxStyle(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
        }

        public InboxStyle Wwwww(CharSequence charSequence0) {
        }

        public InboxStyle Wwwwww(CharSequence charSequence0) {
        }

        public InboxStyle Wwwwwww(CharSequence charSequence0) {
            this.MT = androidx.core.app.NotificationCompat.Builder.Wwwwwwww(charSequence0);
            return this;
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }
    }

    public static class MessagingStyle extends Style {
        public static final class Message {
            static final String MH;
            static final String MI;
            static final String MJ;
            static final String MK;
            static final String MM;
            static final String MN;
            private final long MO;
            private final Person MP;
            private String MQ;
            private Uri MR;
            static final String Mi;
            static final String Mp;
            private final CharSequence dI;
            private Bundle mExtras;

            public Message(CharSequence charSequence0, long v, Person person0) {
            }

            public Message(CharSequence charSequence0, long v, CharSequence charSequence1) {
            }

            static Message Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
                Person person0;
                try {
                    if((bundle0.containsKey("text")) && (bundle0.containsKey("time"))) {
                        if(bundle0.containsKey("person")) {
                            person0 = Person.Wwwwwwwwwwwwwwwwwwwwwwwww(bundle0.getBundle("person"));
                        }
                        else if((bundle0.containsKey("sender_person")) && Build.VERSION.SDK_INT >= 28) {
                            person0 = Person.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((android.app.Person)bundle0.getParcelable("sender_person")));
                        }
                        else {
                            person0 = bundle0.containsKey("sender") ? new androidx.core.app.Person.Builder().Www(bundle0.getCharSequence("sender")).fu() : null;
                        }
                        Message notificationCompat$MessagingStyle$Message0 = new Message(bundle0.getCharSequence("text"), bundle0.getLong("time"), person0);
                        if((bundle0.containsKey("type")) && (bundle0.containsKey("uri"))) {
                            notificationCompat$MessagingStyle$Message0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle0.getString("type"), ((Uri)bundle0.getParcelable("uri")));
                        }
                        if(bundle0.containsKey("extras")) {
                            notificationCompat$MessagingStyle$Message0.getExtras().putAll(bundle0.getBundle("extras"));
                        }
                        return notificationCompat$MessagingStyle$Message0;
                    }
                }
                catch(ClassCastException unused_ex) {
                }
                return null;
            }

            static Bundle[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0) {
            }

            static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable[] arr_parcelable) {
                List list0 = new ArrayList(arr_parcelable.length);
                for(int v = 0; v < arr_parcelable.length; ++v) {
                    if((arr_parcelable[v] instanceof Bundle)) {
                        Message notificationCompat$MessagingStyle$Message0 = Message.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bundle)arr_parcelable[v]));
                        if(notificationCompat$MessagingStyle$Message0 != null) {
                            list0.add(notificationCompat$MessagingStyle$Message0);
                        }
                    }
                }
                return list0;
            }

            public Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Uri uri0) {
            }

            public Person fj() {
            }

            public String getDataMimeType() {
            }

            public Uri getDataUri() {
            }

            public Bundle getExtras() {
            }

            public CharSequence getSender() {
            }

            public CharSequence getText() {
            }

            public long getTimestamp() {
                return this.MO;
            }

            private Bundle toBundle() {
                Bundle bundle0 = new Bundle();
                CharSequence charSequence0 = this.dI;
                if(charSequence0 != null) {
                    bundle0.putCharSequence("text", charSequence0);
                }
                bundle0.putLong("time", this.MO);
                Person person0 = this.MP;
                if(person0 != null) {
                    bundle0.putCharSequence("sender", person0.getName());
                    if(Build.VERSION.SDK_INT >= 28) {
                        bundle0.putParcelable("sender_person", this.MP.ft());
                    }
                    else {
                        bundle0.putBundle("person", this.MP.toBundle());
                    }
                }
                String s = this.MQ;
                if(s != null) {
                    bundle0.putString("type", s);
                }
                Uri uri0 = this.MR;
                if(uri0 != null) {
                    bundle0.putParcelable("uri", uri0);
                }
                Bundle bundle1 = this.mExtras;
                if(bundle1 != null) {
                    bundle0.putBundle("extras", bundle1);
                }
                return bundle0;
            }
        }

        public static final int MAXIMUM_RETAINED_MESSAGES;
        private Person MD;
        private CharSequence ME;
        private Boolean MG;
        private final List Mx;

        private MessagingStyle() {
        }

        public MessagingStyle(Person person0) {
        }

        public MessagingStyle(CharSequence charSequence0) {
        }

        public MessagingStyle Illlllllllllllllllll(boolean z) {
            this.MG = Boolean.valueOf(z);
            return this;
        }

        private TextAppearanceSpan Uuuuuuuuuuuu(int v) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(v), null);
        }

        public MessagingStyle Wwww(CharSequence charSequence0) {
        }

        public static MessagingStyle Wwwwwwwwwwwwwwwww(Notification notification0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        private CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message notificationCompat$MessagingStyle$Message0) {
        }

        public MessagingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message notificationCompat$MessagingStyle$Message0) {
        }

        public MessagingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, long v, Person person0) {
        }

        public MessagingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, long v, CharSequence charSequence1) {
        }

        @Override  // androidx.core.app.NotificationCompat$Style
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        public Person fg() {
            return this.MD;
        }

        private Message fh() {
        }

        private boolean fi() {
        }

        public CharSequence getConversationTitle() {
        }

        public List getMessages() {
        }

        @Deprecated
        public CharSequence getUserDisplayName() {
            return this.MD.getName();
        }

        public boolean isGroupConversation() {
        }
    }

    public @interface NotificationVisibility {
    }

    public @interface StreamType {
    }

    public static abstract class Style {
        protected androidx.core.app.NotificationCompat.Builder MS;
        CharSequence MT;
        CharSequence MU;
        boolean MV;

        public Bitmap Kkkkkkkk(int v, int v1) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, 0);
        }

        private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat.Wwwwwwwwwwwwwww(this.MS.mContext, v), v1, v2);
        }

        private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
        }

        protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            return null;
        }

        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        }

        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
            return null;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
        }

        private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat iconCompat0, int v, int v1) {
        }

        Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconCompat iconCompat0, int v) {
        }

        public RemoteViews Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, boolean z1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteViews remoteViews0, RemoteViews remoteViews1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NotificationBuilderWithBuilderAccessor notificationBuilderWithBuilderAccessor0) {
        }

        public Notification build() {
        }

        private int fk() {
        }
    }

    public static final class androidx.core.app.NotificationCompat.WearableExtender implements androidx.core.app.NotificationCompat.Extender {
        private static final String KK;
        private static final String KL;
        private static final int KU;
        private ArrayList Li;
        private static final String MW;
        private static final String MX;
        private static final String MY;
        private static final String MZ;
        private int NB;
        private String NC;
        private String ND;
        private static final String Na;
        private static final String Nb;
        private static final String Nc;
        private static final String Nd;
        private static final String Ne;
        private static final String Nf;
        private static final String Ng;
        private static final String Nh;
        private static final String Ni;
        private static final int Nj;
        private static final int Nk;
        private static final int Nl;
        private static final int Nm;
        private static final int Nn;
        private static final int No;
        private static final int Np;
        private static final int Nq;
        private static final int Nr;
        private PendingIntent Ns;
        private ArrayList Nt;
        private Bitmap Nu;
        private int Nv;
        private int Nw;
        private int Nx;
        private int Ny;
        private int Nz;
        public static final int SCREEN_TIMEOUT_LONG;
        public static final int SCREEN_TIMEOUT_SHORT;
        public static final int SIZE_DEFAULT;
        public static final int SIZE_FULL_SCREEN;
        public static final int SIZE_LARGE;
        public static final int SIZE_MEDIUM;
        public static final int SIZE_SMALL;
        public static final int SIZE_XSMALL;
        public static final int UNSET_ACTION_INDEX;
        private int mFlags;
        private int mGravity;

        public androidx.core.app.NotificationCompat.WearableExtender() {
        }

        public androidx.core.app.NotificationCompat.WearableExtender(Notification notification0) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Illllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Illlllllllllll(boolean z) {
        }

        @Deprecated
        public androidx.core.app.NotificationCompat.WearableExtender Illllllllllllll(boolean z) {
            this.setFlag(16, z);
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Illlllllllllllll(boolean z) {
        }

        @Deprecated
        public androidx.core.app.NotificationCompat.WearableExtender Illllllllllllllll(boolean z) {
            this.setFlag(2, z);
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Illlllllllllllllll(boolean z) {
            this.setFlag(1, z);
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Illllllllllllllllll(boolean z) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuu(int v) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuu(int v) {
        }

        @Deprecated
        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuuu(int v) {
            this.Ny = v;
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuuuu(int v) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuuuuu(int v) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuuuuuu(int v) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Uuuuuuuuuuu(int v) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwww(String s) {
            this.ND = s;
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwww(Notification notification0) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwww(String s) {
            this.NC = s;
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PendingIntent pendingIntent0) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
            this.Li.add(notificationCompat$Action0);
            return this;
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0) {
        }

        private static Notification.Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action notificationCompat$Action0) {
        }

        public androidx.core.app.NotificationCompat.WearableExtender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0) {
        }

        @Override  // androidx.core.app.NotificationCompat$Extender
        public androidx.core.app.NotificationCompat.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.core.app.NotificationCompat.Builder notificationCompat$Builder0) {
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
        }

        public androidx.core.app.NotificationCompat.WearableExtender fl() {
            androidx.core.app.NotificationCompat.WearableExtender notificationCompat$WearableExtender0 = new androidx.core.app.NotificationCompat.WearableExtender();
            notificationCompat$WearableExtender0.Li = new ArrayList(this.Li);
            notificationCompat$WearableExtender0.mFlags = this.mFlags;
            notificationCompat$WearableExtender0.Ns = this.Ns;
            notificationCompat$WearableExtender0.Nt = new ArrayList(this.Nt);
            notificationCompat$WearableExtender0.Nu = this.Nu;
            notificationCompat$WearableExtender0.Nv = this.Nv;
            notificationCompat$WearableExtender0.Nw = this.Nw;
            notificationCompat$WearableExtender0.Nx = this.Nx;
            notificationCompat$WearableExtender0.Ny = this.Ny;
            notificationCompat$WearableExtender0.Nz = this.Nz;
            notificationCompat$WearableExtender0.mGravity = this.mGravity;
            notificationCompat$WearableExtender0.NB = this.NB;
            notificationCompat$WearableExtender0.NC = this.NC;
            notificationCompat$WearableExtender0.ND = this.ND;
            return notificationCompat$WearableExtender0;
        }

        public androidx.core.app.NotificationCompat.WearableExtender fm() {
        }

        @Deprecated
        public androidx.core.app.NotificationCompat.WearableExtender fn() {
            this.Nt.clear();
            return this;
        }

        public List getActions() {
            return this.Li;
        }

        public Bitmap getBackground() {
        }

        public String getBridgeTag() {
        }

        public int getContentAction() {
        }

        public int getContentIcon() {
        }

        public int getContentIconGravity() {
        }

        public boolean getContentIntentAvailableOffline() {
        }

        public int getCustomContentHeight() {
        }

        @Deprecated
        public int getCustomSizePreset() {
            return this.Ny;
        }

        public String getDismissalId() {
        }

        public PendingIntent getDisplayIntent() {
        }

        public int getGravity() {
        }

        public boolean getHintAmbientBigPicture() {
        }

        public boolean getHintAvoidBackgroundClipping() {
        }

        public boolean getHintContentIntentLaunchesActivity() {
        }

        public boolean getHintHideIcon() {
        }

        public int getHintScreenTimeout() {
        }

        @Deprecated
        public boolean getHintShowBackgroundOnly() {
            return (this.mFlags & 4) != 0;
        }

        public List getPages() {
        }

        public boolean getStartScrollBottom() {
            return (this.mFlags & 8) != 0;
        }

        private void setFlag(int v, boolean z) {
        }
    }

    public static final int BADGE_ICON_LARGE;
    public static final int BADGE_ICON_NONE;
    public static final int BADGE_ICON_SMALL;
    public static final String CATEGORY_ALARM;
    public static final String CATEGORY_CALL;
    public static final String CATEGORY_EMAIL;
    public static final String CATEGORY_ERROR;
    public static final String CATEGORY_EVENT;
    public static final String CATEGORY_MESSAGE;
    public static final String CATEGORY_NAVIGATION;
    public static final String CATEGORY_PROGRESS;
    public static final String CATEGORY_PROMO;
    public static final String CATEGORY_RECOMMENDATION;
    public static final String CATEGORY_REMINDER;
    public static final String CATEGORY_SERVICE;
    public static final String CATEGORY_SOCIAL;
    public static final String CATEGORY_STATUS;
    public static final String CATEGORY_SYSTEM;
    public static final String CATEGORY_TRANSPORT;
    public static final int COLOR_DEFAULT;
    public static final int DEFAULT_ALL;
    public static final int DEFAULT_LIGHTS;
    public static final int DEFAULT_SOUND;
    public static final int DEFAULT_VIBRATE;
    public static final String EXTRA_AUDIO_CONTENTS_URI;
    public static final String EXTRA_BACKGROUND_IMAGE_URI;
    public static final String EXTRA_BIG_TEXT;
    public static final String EXTRA_CHRONOMETER_COUNT_DOWN;
    public static final String EXTRA_COMPACT_ACTIONS;
    public static final String EXTRA_CONVERSATION_TITLE;
    public static final String EXTRA_INFO_TEXT;
    public static final String EXTRA_IS_GROUP_CONVERSATION;
    public static final String EXTRA_LARGE_ICON;
    public static final String EXTRA_LARGE_ICON_BIG;
    public static final String EXTRA_MEDIA_SESSION;
    public static final String EXTRA_MESSAGES;
    public static final String EXTRA_PEOPLE;
    public static final String EXTRA_PICTURE;
    public static final String EXTRA_PROGRESS;
    public static final String EXTRA_PROGRESS_INDETERMINATE;
    public static final String EXTRA_PROGRESS_MAX;
    public static final String EXTRA_REMOTE_INPUT_HISTORY;
    public static final String EXTRA_SELF_DISPLAY_NAME;
    public static final String EXTRA_SHOW_CHRONOMETER;
    public static final String EXTRA_SHOW_WHEN;
    public static final String EXTRA_SMALL_ICON;
    public static final String EXTRA_SUB_TEXT;
    public static final String EXTRA_SUMMARY_TEXT;
    public static final String EXTRA_TEMPLATE;
    public static final String EXTRA_TEXT;
    public static final String EXTRA_TEXT_LINES;
    public static final String EXTRA_TITLE;
    public static final String EXTRA_TITLE_BIG;
    public static final int FLAG_AUTO_CANCEL;
    public static final int FLAG_BUBBLE;
    public static final int FLAG_FOREGROUND_SERVICE;
    public static final int FLAG_GROUP_SUMMARY;
    public static final int FLAG_HIGH_PRIORITY;
    public static final int FLAG_INSISTENT;
    public static final int FLAG_LOCAL_ONLY;
    public static final int FLAG_NO_CLEAR;
    public static final int FLAG_ONGOING_EVENT;
    public static final int FLAG_ONLY_ALERT_ONCE;
    public static final int FLAG_SHOW_LIGHTS;
    public static final int GROUP_ALERT_ALL;
    public static final int GROUP_ALERT_CHILDREN;
    public static final int GROUP_ALERT_SUMMARY;
    public static final String Ku;
    public static final String Kv;
    public static final String Kw;
    public static final int PRIORITY_DEFAULT;
    public static final int PRIORITY_HIGH;
    public static final int PRIORITY_LOW;
    public static final int PRIORITY_MAX;
    public static final int PRIORITY_MIN;
    public static final int STREAM_DEFAULT;
    public static final int VISIBILITY_PRIVATE;
    public static final int VISIBILITY_PUBLIC;
    public static final int VISIBILITY_SECRET;

    public static boolean Wwwwwwwwwwwwwwwwwww(Notification notification0) {
        return Build.VERSION.SDK_INT < 29 ? false : notification0.getAllowSystemGeneratedContextualActions();
    }

    public static int Wwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        return Build.VERSION.SDK_INT < 26 ? null : notification0.getShortcutId();
    }

    public static int Wwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static CharSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        return notification0.extras.getCharSequence("android.title");
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
        List list0 = new ArrayList();
        Bundle bundle0 = notification0.extras.getBundle("android.car.EXTENSIONS");
        if(bundle0 == null) {
            return list0;
        }
        Bundle bundle1 = bundle0.getBundle("invisible_actions");
        if(bundle1 != null) {
            for(int v = 0; v < bundle1.size(); ++v) {
                ((ArrayList)list0).add(NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwww(bundle1.getBundle(Integer.toString(v))));
            }
        }
        return list0;
    }

    public static BubbleMetadata Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    static Notification[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
    }

    public static Bundle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0) {
    }

    static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification.Action notification$Action0) {
    }

    public static Action Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Notification notification0, int v) {
        if(Build.VERSION.SDK_INT >= 20) {
            return NotificationCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification0.actions[v]);
        }
        Bundle bundle0 = null;
        if(Build.VERSION.SDK_INT >= 19) {
            Notification.Action notification$Action0 = notification0.actions[v];
            SparseArray sparseArray0 = notification0.extras.getSparseParcelableArray("android.support.actionExtras");
            if(sparseArray0 != null) {
                bundle0 = (Bundle)sparseArray0.get(v);
            }
            return NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification$Action0.icon, notification$Action0.title, notification$Action0.actionIntent, bundle0);
        }
        return Build.VERSION.SDK_INT < 16 ? null : NotificationCompatJellybean.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(notification0, v);
    }

    class androidx.core.app.NotificationCompat.1 {
    }

}

