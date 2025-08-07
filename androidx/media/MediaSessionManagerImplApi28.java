package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager.RemoteUserInfo;
import android.media.session.MediaSessionManager;

class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {
    static final class RemoteUserInfoImplApi28 implements RemoteUserInfoImpl {
        final MediaSessionManager.RemoteUserInfo avn;

        RemoteUserInfoImplApi28(MediaSessionManager.RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
            this.avn = mediaSessionManager$RemoteUserInfo0;
        }

        RemoteUserInfoImplApi28(String s, int v, int v1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public String getPackageName() {
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public int getPid() {
            return this.avn.getPid();
        }

        @Override  // androidx.media.MediaSessionManager$RemoteUserInfoImpl
        public int getUid() {
        }

        @Override
        public int hashCode() {
        }
    }

    MediaSessionManager avm;

    MediaSessionManagerImplApi28(Context context0) {
        super(context0);
        this.avm = (MediaSessionManager)context0.getSystemService("media_session");
    }

    @Override  // androidx.media.MediaSessionManagerImplApi21
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfoImpl mediaSessionManager$RemoteUserInfoImpl0) {
    }
}

