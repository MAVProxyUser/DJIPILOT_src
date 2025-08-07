package androidx.media;

import android.content.Context;

class MediaSessionManagerImplApi21 extends MediaSessionManagerImplBase {
    MediaSessionManagerImplApi21(Context context0) {
        super(context0);
        this.mContext = context0;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0) {
        return this.getContext().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", mediaSessionManager$RemoteUserInfoImpl0.getPid(), mediaSessionManager$RemoteUserInfoImpl0.getUid()) == 0;
    }

    @Override  // androidx.media.MediaSessionManagerImplBase
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0) {
    }
}

