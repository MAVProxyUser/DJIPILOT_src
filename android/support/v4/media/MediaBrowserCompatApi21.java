package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser.ConnectionCallback;
import android.media.browse.MediaBrowser.SubscriptionCallback;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import java.util.List;

class MediaBrowserCompatApi21 {
    interface ConnectionCallback {
        void onConnected();

        void onConnectionFailed();

        void onConnectionSuspended();
    }

    static class ConnectionCallbackProxy extends MediaBrowser.ConnectionCallback {
        protected final ConnectionCallback mConnectionCallback;

        public ConnectionCallbackProxy(ConnectionCallback mediaBrowserCompatApi21$ConnectionCallback0) {
            this.mConnectionCallback = mediaBrowserCompatApi21$ConnectionCallback0;
        }

        @Override  // android.media.browse.MediaBrowser$ConnectionCallback
        public void onConnected() {
        }

        @Override  // android.media.browse.MediaBrowser$ConnectionCallback
        public void onConnectionFailed() {
        }

        @Override  // android.media.browse.MediaBrowser$ConnectionCallback
        public void onConnectionSuspended() {
        }
    }

    static class MediaItem {
        public static Object getDescription(Object object0) {
        }

        public static int getFlags(Object object0) {
        }
    }

    interface SubscriptionCallback {
        void onChildrenLoaded(String arg1, List arg2);

        void onError(String arg1);
    }

    static class SubscriptionCallbackProxy extends MediaBrowser.SubscriptionCallback {
        protected final SubscriptionCallback mSubscriptionCallback;

        public SubscriptionCallbackProxy(SubscriptionCallback mediaBrowserCompatApi21$SubscriptionCallback0) {
        }

        @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
        public void onChildrenLoaded(String s, List list0) {
        }

        @Override  // android.media.browse.MediaBrowser$SubscriptionCallback
        public void onError(String s) {
        }
    }

    static final String NULL_MEDIA_ITEM_ID;

    public static void connect(Object object0) {
    }

    public static Object createBrowser(Context context0, ComponentName componentName0, Object object0, Bundle bundle0) {
        return new MediaBrowser(context0, componentName0, ((MediaBrowser.ConnectionCallback)object0), bundle0);
    }

    public static Object createConnectionCallback(ConnectionCallback mediaBrowserCompatApi21$ConnectionCallback0) {
    }

    public static Object createSubscriptionCallback(SubscriptionCallback mediaBrowserCompatApi21$SubscriptionCallback0) {
    }

    public static void disconnect(Object object0) {
    }

    public static Bundle getExtras(Object object0) {
    }

    public static String getRoot(Object object0) {
    }

    public static ComponentName getServiceComponent(Object object0) {
    }

    public static Object getSessionToken(Object object0) {
    }

    public static boolean isConnected(Object object0) {
        return ((MediaBrowser)object0).isConnected();
    }

    public static void subscribe(Object object0, String s, Object object1) {
    }

    public static void unsubscribe(Object object0, String s) {
    }
}

