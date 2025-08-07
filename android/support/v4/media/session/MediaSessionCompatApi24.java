package android.support.v4.media.session;

import android.net.Uri;
import android.os.Bundle;

class MediaSessionCompatApi24 {
    public interface Callback extends android.support.v4.media.session.MediaSessionCompatApi23.Callback {
        void onPrepare();

        void onPrepareFromMediaId(String arg1, Bundle arg2);

        void onPrepareFromSearch(String arg1, Bundle arg2);

        void onPrepareFromUri(Uri arg1, Bundle arg2);
    }

    static class CallbackProxy extends android.support.v4.media.session.MediaSessionCompatApi23.CallbackProxy {
        public CallbackProxy(Callback mediaSessionCompatApi24$Callback0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPrepare() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPrepareFromMediaId(String s, Bundle bundle0) {
            MediaSessionCompat.ensureClassLoader(bundle0);
            ((Callback)this.mCallback).onPrepareFromMediaId(s, bundle0);
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPrepareFromSearch(String s, Bundle bundle0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPrepareFromUri(Uri uri0, Bundle bundle0) {
        }
    }

    private static final String TAG;

    public static Object createCallback(Callback mediaSessionCompatApi24$Callback0) {
    }

    public static String getCallingPackage(Object object0) {
    }
}

