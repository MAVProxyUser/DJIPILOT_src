package androidx.media.session;

import android.app.PendingIntent;
import android.content.BroadcastReceiver.PendingResult;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat.ConnectionCallback;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.util.List;

public class MediaButtonReceiver extends BroadcastReceiver {
    static class MediaButtonConnectionCallback extends ConnectionCallback {
        private final BroadcastReceiver.PendingResult avD;
        private MediaBrowserCompat avE;
        private final Context mContext;
        private final Intent mIntent;

        MediaButtonConnectionCallback(Context context0, Intent intent0, BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0) {
            this.mContext = context0;
            this.mIntent = intent0;
            this.avD = broadcastReceiver$PendingResult0;
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaBrowserCompat mediaBrowserCompat0) {
            this.avE = mediaBrowserCompat0;
        }

        private void finish() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback
        public void onConnected() {
            try {
                Token mediaSessionCompat$Token0 = this.avE.getSessionToken();
                new MediaControllerCompat(this.mContext, mediaSessionCompat$Token0).dispatchMediaButtonEvent(((KeyEvent)this.mIntent.getParcelableExtra("android.intent.extra.KEY_EVENT")));
            }
            catch(RemoteException remoteException0) {
                Log.e("MediaButtonReceiver", "Failed to create a media controller", remoteException0);
            }
            this.finish();
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback
        public void onConnectionFailed() {
            this.finish();
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback
        public void onConnectionSuspended() {
        }
    }

    private static final String TAG;

    public static ComponentName Kkkkkkkkkkk(Context context0) {
        Intent intent0 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent0.setPackage("com.dji.industry.pilot");
        List list0 = context0.getPackageManager().queryBroadcastReceivers(intent0, 0);
        if(list0.size() == 1) {
            ResolveInfo resolveInfo0 = (ResolveInfo)list0.get(0);
            return new ComponentName(resolveInfo0.activityInfo.packageName, resolveInfo0.activityInfo.name);
        }
        if(list0.size() > 1) {
            Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
        }
        return null;
    }

    private static ComponentName Wwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
        PackageManager packageManager0 = context0.getPackageManager();
        Intent intent0 = new Intent(s);
        intent0.setPackage("com.dji.industry.pilot");
        List list0 = packageManager0.queryIntentServices(intent0, 0);
        if(list0.size() == 1) {
            ResolveInfo resolveInfo0 = (ResolveInfo)list0.get(0);
            return new ComponentName(resolveInfo0.serviceInfo.packageName, resolveInfo0.serviceInfo.name);
        }
        if(list0.isEmpty()) {
            return null;
        }
        throw new IllegalStateException("Expected 1 service that handles " + s + ", found " + list0.size());
    }

    public static PendingIntent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Intent intent0) {
    }

    public static PendingIntent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ComponentName componentName0, long v) {
    }

    public static KeyEvent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaSessionCompat mediaSessionCompat0, Intent intent0) {
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
    }
}

