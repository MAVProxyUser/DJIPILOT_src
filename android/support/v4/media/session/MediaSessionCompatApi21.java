package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession.Callback;
import android.media.session.MediaSession.QueueItem;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.List;

class MediaSessionCompatApi21 {
    interface Callback {
        void onCommand(String arg1, Bundle arg2, ResultReceiver arg3);

        void onCustomAction(String arg1, Bundle arg2);

        void onFastForward();

        boolean onMediaButtonEvent(Intent arg1);

        void onPause();

        void onPlay();

        void onPlayFromMediaId(String arg1, Bundle arg2);

        void onPlayFromSearch(String arg1, Bundle arg2);

        void onRewind();

        void onSeekTo(long arg1);

        void onSetRating(Object arg1);

        void onSetRating(Object arg1, Bundle arg2);

        void onSkipToNext();

        void onSkipToPrevious();

        void onSkipToQueueItem(long arg1);

        void onStop();
    }

    static class CallbackProxy extends MediaSession.Callback {
        protected final Callback mCallback;

        public CallbackProxy(Callback mediaSessionCompatApi21$Callback0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onCommand(String s, Bundle bundle0, ResultReceiver resultReceiver0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onCustomAction(String s, Bundle bundle0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onFastForward() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public boolean onMediaButtonEvent(Intent intent0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPause() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPlay() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPlayFromMediaId(String s, Bundle bundle0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onPlayFromSearch(String s, Bundle bundle0) {
            MediaSessionCompat.ensureClassLoader(bundle0);
            this.mCallback.onPlayFromSearch(s, bundle0);
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onRewind() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onSeekTo(long v) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onSetRating(Rating rating0) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onSkipToNext() {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onSkipToPrevious() {
            this.mCallback.onSkipToPrevious();
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onSkipToQueueItem(long v) {
        }

        @Override  // android.media.session.MediaSession$Callback
        public void onStop() {
        }
    }

    static class QueueItem {
        public static Object createItem(Object object0, long v) {
        }

        public static Object getDescription(Object object0) {
            return ((MediaSession.QueueItem)object0).getDescription();
        }

        public static long getQueueId(Object object0) {
        }
    }

    static final String TAG;

    public static Object createCallback(Callback mediaSessionCompatApi21$Callback0) {
    }

    public static Object createSession(Context context0, String s) {
    }

    public static Parcelable getSessionToken(Object object0) {
    }

    public static boolean hasCallback(Object object0) {
    }

    public static boolean isActive(Object object0) {
    }

    public static void release(Object object0) {
    }

    public static void sendSessionEvent(Object object0, String s, Bundle bundle0) {
    }

    public static void setActive(Object object0, boolean z) {
    }

    public static void setCallback(Object object0, Object object1, Handler handler0) {
        ((MediaSession)object0).setCallback(((MediaSession.Callback)object1), handler0);
    }

    public static void setExtras(Object object0, Bundle bundle0) {
    }

    public static void setFlags(Object object0, int v) {
    }

    public static void setMediaButtonReceiver(Object object0, PendingIntent pendingIntent0) {
    }

    public static void setMetadata(Object object0, Object object1) {
    }

    public static void setPlaybackState(Object object0, Object object1) {
    }

    public static void setPlaybackToLocal(Object object0, int v) {
    }

    public static void setPlaybackToRemote(Object object0, Object object1) {
    }

    public static void setQueue(Object object0, List list0) {
    }

    public static void setQueueTitle(Object object0, CharSequence charSequence0) {
    }

    public static void setSessionActivity(Object object0, PendingIntent pendingIntent0) {
        ((MediaSession)object0).setSessionActivity(pendingIntent0);
    }

    public static Object verifySession(Object object0) {
    }

    public static Object verifyToken(Object object0) {
    }
}

