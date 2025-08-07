package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager.RemoteUserInfo;

public final class MediaSessionManager {
    interface MediaSessionManagerImpl {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl arg1);

        Context getContext();
    }

    public static final class RemoteUserInfo {
        public static final String avk;
        RemoteUserInfoImpl avl;

        public RemoteUserInfo(MediaSessionManager.RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
            this.avl = new RemoteUserInfoImplApi28(mediaSessionManager$RemoteUserInfo0);
        }

        public RemoteUserInfo(String s, int v, int v1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        public String getPackageName() {
        }

        public int getPid() {
        }

        public int getUid() {
        }

        @Override
        public int hashCode() {
        }
    }

    interface RemoteUserInfoImpl {
        String getPackageName();

        int getPid();

        int getUid();
    }

    static final boolean DEBUG;
    static final String TAG;
    private static volatile MediaSessionManager avi;
    MediaSessionManagerImpl avj;
    private static final Object sLock;

    static {
    }

    private MediaSessionManager(Context context0) {
    }

    public static MediaSessionManager Kkkkkkkkkkkk(Context context0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
    }

    Context getContext() {
        return this.avj.getContext();
    }
}

