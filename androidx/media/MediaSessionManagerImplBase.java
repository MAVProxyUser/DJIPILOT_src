package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.provider.Settings.Secure;
import android.util.Log;

class MediaSessionManagerImplBase implements MediaSessionManagerImpl {
    static class RemoteUserInfoImplBase implements RemoteUserInfoImpl {
        private int avr;
        private int avs;
        private String mPackageName;

        RemoteUserInfoImplBase(String s, int v, int v1) {
            this.mPackageName = s;
            this.avr = v;
            this.avs = v1;
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public String getPackageName() {
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public int getPid() {
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public int getUid() {
        }

        @Override
        public int hashCode() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private static final String avo;
    private static final String avp;
    private static final String avq;
    ContentResolver mContentResolver;
    Context mContext;

    static {
    }

    MediaSessionManagerImplBase(Context context0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0) {
        String s = Settings.Secure.getString(this.mContentResolver, "enabled_notification_listeners");
        if(s != null) {
            String[] arr_s = s.split(":");
            for(int v = 0; v < arr_s.length; ++v) {
                ComponentName componentName0 = ComponentName.unflattenFromString(arr_s[v]);
                if(componentName0 != null && (componentName0.getPackageName().equals(mediaSessionManager$RemoteUserInfoImpl0.getPackageName()))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0, String s) {
    }

    @Override  // androidx.media.MediaSessionManager$MediaSessionManagerImpl
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0) {
        try {
            ApplicationInfo applicationInfo0 = this.mContext.getPackageManager().getApplicationInfo(mediaSessionManager$RemoteUserInfoImpl0.getPackageName(), 0);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            if(MediaSessionManagerImplBase.DEBUG) {
                Log.d("MediaSessionManager", "Package " + mediaSessionManager$RemoteUserInfoImpl0.getPackageName() + " doesn\'t exist");
            }
            return false;
        }
        if(applicationInfo0.uid != mediaSessionManager$RemoteUserInfoImpl0.getUid()) {
            if(MediaSessionManagerImplBase.DEBUG) {
                Log.d("MediaSessionManager", "Package name " + mediaSessionManager$RemoteUserInfoImpl0.getPackageName() + " doesn\'t match with the uid " + mediaSessionManager$RemoteUserInfoImpl0.getUid());
            }
            return false;
        }
        return (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaSessionManager$RemoteUserInfoImpl0, "android.permission.STATUS_BAR_SERVICE")) || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaSessionManager$RemoteUserInfoImpl0, "android.permission.MEDIA_CONTENT_CONTROL")) || mediaSessionManager$RemoteUserInfoImpl0.getUid() == 1000 || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaSessionManager$RemoteUserInfoImpl0));
    }

    @Override  // androidx.media.MediaSessionManager$MediaSessionManagerImpl
    public Context getContext() {
    }
}

