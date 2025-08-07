package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.List;

public final class MediaBrowserCompat {
    static class CallbackHandler extends Handler {
        private final WeakReference mCallbackImplRef;
        private WeakReference mCallbacksMessengerRef;

        CallbackHandler(MediaBrowserServiceCallbackImpl mediaBrowserCompat$MediaBrowserServiceCallbackImpl0) {
            this.mCallbackImplRef = new WeakReference(mediaBrowserCompat$MediaBrowserServiceCallbackImpl0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }

        void setCallbacksMessenger(Messenger messenger0) {
            this.mCallbacksMessengerRef = new WeakReference(messenger0);
        }
    }

    public static class ConnectionCallback {
        interface ConnectionCallbackInternal {
            void onConnected();

            void onConnectionFailed();

            void onConnectionSuspended();
        }

        class StubApi21 implements android.support.v4.media.MediaBrowserCompatApi21.ConnectionCallback {
            StubApi21(ConnectionCallback mediaBrowserCompat$ConnectionCallback0) {
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi21$ConnectionCallback
            public void onConnected() {
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi21$ConnectionCallback
            public void onConnectionFailed() {
                if(ConnectionCallback.this.mConnectionCallbackInternal != null) {
                    ConnectionCallback.this.mConnectionCallbackInternal.onConnectionFailed();
                }
                ConnectionCallback.this.onConnectionFailed();
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi21$ConnectionCallback
            public void onConnectionSuspended() {
            }
        }

        ConnectionCallbackInternal mConnectionCallbackInternal;
        final Object mConnectionCallbackObj;

        public void onConnected() {
        }

        public void onConnectionFailed() {
        }

        public void onConnectionSuspended() {
        }

        void setInternalConnectionCallback(ConnectionCallbackInternal mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal0) {
        }
    }

    public static abstract class CustomActionCallback {
        public void onError(String s, Bundle bundle0, Bundle bundle1) {
        }

        public void onProgressUpdate(String s, Bundle bundle0, Bundle bundle1) {
        }

        public void onResult(String s, Bundle bundle0, Bundle bundle1) {
        }
    }

    static class CustomActionResultReceiver extends ResultReceiver {
        private final String mAction;
        private final CustomActionCallback mCallback;
        private final Bundle mExtras;

        CustomActionResultReceiver(String s, Bundle bundle0, CustomActionCallback mediaBrowserCompat$CustomActionCallback0, Handler handler0) {
        }

        @Override  // android.support.v4.os.ResultReceiver
        public void onReceiveResult(int v, Bundle bundle0) {
        }
    }

    public static abstract class ItemCallback {
        class StubApi23 implements android.support.v4.media.MediaBrowserCompatApi23.ItemCallback {
            @Override  // android.support.v4.media.MediaBrowserCompatApi23$ItemCallback
            public void onError(String s) {
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi23$ItemCallback
            public void onItemLoaded(Parcel parcel0) {
            }
        }

        final Object mItemCallbackObj;

        public void onError(String s) {
        }

        public void onItemLoaded(MediaItem mediaBrowserCompat$MediaItem0) {
        }
    }

    static class ItemReceiver extends ResultReceiver {
        private final ItemCallback mCallback;
        private final String mMediaId;

        ItemReceiver(String s, ItemCallback mediaBrowserCompat$ItemCallback0, Handler handler0) {
        }

        @Override  // android.support.v4.os.ResultReceiver
        public void onReceiveResult(int v, Bundle bundle0) {
        }
    }

    interface MediaBrowserImpl {
        void connect();

        void disconnect();

        Bundle getExtras();

        void getItem(String arg1, ItemCallback arg2);

        Bundle getNotifyChildrenChangedOptions();

        String getRoot();

        ComponentName getServiceComponent();

        Token getSessionToken();

        boolean isConnected();

        void search(String arg1, Bundle arg2, SearchCallback arg3);

        void sendCustomAction(String arg1, Bundle arg2, CustomActionCallback arg3);

        void subscribe(String arg1, Bundle arg2, SubscriptionCallback arg3);

        void unsubscribe(String arg1, SubscriptionCallback arg2);
    }

    static class MediaBrowserImplApi21 implements ConnectionCallbackInternal, MediaBrowserImpl, MediaBrowserServiceCallbackImpl {
        protected final Object mBrowserObj;
        protected Messenger mCallbacksMessenger;
        final Context mContext;
        protected final CallbackHandler mHandler;
        private Token mMediaSessionToken;
        private Bundle mNotifyChildrenChangedOptions;
        protected final Bundle mRootHints;
        protected ServiceBinderWrapper mServiceBinderWrapper;
        protected int mServiceVersion;
        private final ArrayMap mSubscriptions;

        MediaBrowserImplApi21(Context context0, ComponentName componentName0, ConnectionCallback mediaBrowserCompat$ConnectionCallback0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void connect() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void disconnect() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Bundle getExtras() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void getItem(String s, ItemCallback mediaBrowserCompat$ItemCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.1 implements Runnable {
                final ItemCallback val$cb;
                final String val$mediaId;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.1(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, ItemCallback mediaBrowserCompat$ItemCallback0, String s) {
                }

                @Override
                public void run() {
                }
            }


            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.2 implements Runnable {
                final ItemCallback val$cb;
                final String val$mediaId;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.2(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, ItemCallback mediaBrowserCompat$ItemCallback0, String s) {
                }

                @Override
                public void run() {
                }
            }


            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.3 implements Runnable {
                final ItemCallback val$cb;
                final String val$mediaId;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.3(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, ItemCallback mediaBrowserCompat$ItemCallback0, String s) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Bundle getNotifyChildrenChangedOptions() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public String getRoot() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public ComponentName getServiceComponent() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Token getSessionToken() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public boolean isConnected() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
        public void onConnected() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
        public void onConnectionFailed() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onConnectionFailed(Messenger messenger0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal
        public void onConnectionSuspended() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onLoadChildren(Messenger messenger0, String s, List list0, Bundle bundle0, Bundle bundle1) {
            if(this.mCallbacksMessenger != messenger0) {
                return;
            }
            Subscription mediaBrowserCompat$Subscription0 = (Subscription)this.mSubscriptions.get(s);
            if(mediaBrowserCompat$Subscription0 == null) {
                if(MediaBrowserCompat.DEBUG) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn\'t subscribed id=" + s);
                }
                return;
            }
            if(mediaBrowserCompat$Subscription0.getCallback(bundle0) != null) {
                if(bundle0 == null) {
                    if(list0 != null) {
                        this.mNotifyChildrenChangedOptions = bundle1;
                        this.mNotifyChildrenChangedOptions = null;
                        return;
                    }
                }
                else if(list0 != null) {
                    this.mNotifyChildrenChangedOptions = bundle1;
                    this.mNotifyChildrenChangedOptions = null;
                }
            }
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onServiceConnected(Messenger messenger0, String s, Token mediaSessionCompat$Token0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void search(String s, Bundle bundle0, SearchCallback mediaBrowserCompat$SearchCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.4 implements Runnable {
                final SearchCallback val$callback;
                final Bundle val$extras;
                final String val$query;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.4(SearchCallback mediaBrowserCompat$SearchCallback0, String s, Bundle bundle0) {
                    MediaBrowserImplApi21.this = mediaBrowserCompat$MediaBrowserImplApi210;
                    this.val$callback = mediaBrowserCompat$SearchCallback0;
                    this.val$query = s;
                    this.val$extras = bundle0;
                    super();
                }

                @Override
                public void run() {
                }
            }


            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.5 implements Runnable {
                final SearchCallback val$callback;
                final Bundle val$extras;
                final String val$query;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.5(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, SearchCallback mediaBrowserCompat$SearchCallback0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void sendCustomAction(String s, Bundle bundle0, CustomActionCallback mediaBrowserCompat$CustomActionCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.6 implements Runnable {
                final String val$action;
                final CustomActionCallback val$callback;
                final Bundle val$extras;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.6(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, CustomActionCallback mediaBrowserCompat$CustomActionCallback0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }


            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.7 implements Runnable {
                final String val$action;
                final CustomActionCallback val$callback;
                final Bundle val$extras;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplApi21.7(MediaBrowserImplApi21 mediaBrowserCompat$MediaBrowserImplApi210, CustomActionCallback mediaBrowserCompat$CustomActionCallback0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void subscribe(String s, Bundle bundle0, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void unsubscribe(String s, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }
    }

    static class MediaBrowserImplApi23 extends MediaBrowserImplApi21 {
        MediaBrowserImplApi23(Context context0, ComponentName componentName0, ConnectionCallback mediaBrowserCompat$ConnectionCallback0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21
        public void getItem(String s, ItemCallback mediaBrowserCompat$ItemCallback0) {
        }
    }

    static class MediaBrowserImplApi26 extends MediaBrowserImplApi23 {
        MediaBrowserImplApi26(Context context0, ComponentName componentName0, ConnectionCallback mediaBrowserCompat$ConnectionCallback0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21
        public void subscribe(String s, Bundle bundle0, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21
        public void unsubscribe(String s, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }
    }

    static class MediaBrowserImplBase implements MediaBrowserImpl, MediaBrowserServiceCallbackImpl {
        class MediaServiceConnection implements ServiceConnection {
            MediaServiceConnection(MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase0) {
            }

            boolean isCurrent(String s) {
            }

            @Override  // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
                this.postOrRun(new Runnable(componentName0, iBinder0) {
                    final IBinder val$binder;
                    final ComponentName val$name;

                    @Override
                    public void run() {
                    }
                });
            }

            @Override  // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName0) {
                this.postOrRun(new Runnable(componentName0) {
                    final ComponentName val$name;

                    {
                        MediaServiceConnection.this = mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection0;
                        this.val$name = componentName0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                });
            }

            private void postOrRun(Runnable runnable0) {
            }
        }

        static final int CONNECT_STATE_CONNECTED;
        static final int CONNECT_STATE_CONNECTING;
        static final int CONNECT_STATE_DISCONNECTED;
        static final int CONNECT_STATE_DISCONNECTING;
        static final int CONNECT_STATE_SUSPENDED;
        final ConnectionCallback mCallback;
        Messenger mCallbacksMessenger;
        final Context mContext;
        private Bundle mExtras;
        final CallbackHandler mHandler;
        private Token mMediaSessionToken;
        private Bundle mNotifyChildrenChangedOptions;
        final Bundle mRootHints;
        private String mRootId;
        ServiceBinderWrapper mServiceBinderWrapper;
        final ComponentName mServiceComponent;
        MediaServiceConnection mServiceConnection;
        int mState;
        private final ArrayMap mSubscriptions;

        public MediaBrowserImplBase(Context context0, ComponentName componentName0, ConnectionCallback mediaBrowserCompat$ConnectionCallback0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void connect() {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.1 implements Runnable {
                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.1() {
                    MediaBrowserImplBase.this = mediaBrowserCompat$MediaBrowserImplBase0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void disconnect() {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.2 implements Runnable {
                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.2() {
                    MediaBrowserImplBase.this = mediaBrowserCompat$MediaBrowserImplBase0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        void dump() {
        }

        void forceCloseConnection() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Bundle getExtras() {
            if(this.isConnected()) {
                return this.mExtras;
            }
            throw new IllegalStateException("getExtras() called while not connected (state=" + MediaBrowserImplBase.getStateLabel(this.mState) + ")");
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void getItem(String s, ItemCallback mediaBrowserCompat$ItemCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.3 implements Runnable {
                final ItemCallback val$cb;
                final String val$mediaId;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.3(MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase0, ItemCallback mediaBrowserCompat$ItemCallback0, String s) {
                }

                @Override
                public void run() {
                }
            }


            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.4 implements Runnable {
                final ItemCallback val$cb;
                final String val$mediaId;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.4(MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase0, ItemCallback mediaBrowserCompat$ItemCallback0, String s) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Bundle getNotifyChildrenChangedOptions() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public String getRoot() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public ComponentName getServiceComponent() {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public Token getSessionToken() {
            if(this.isConnected()) {
                return this.mMediaSessionToken;
            }
            throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.mState + ")");
        }

        private static String getStateLabel(int v) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public boolean isConnected() {
        }

        private boolean isCurrent(Messenger messenger0, String s) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onConnectionFailed(Messenger messenger0) {
            Log.e("MediaBrowserCompat", "onConnectFailed for " + this.mServiceComponent);
            if(!this.isCurrent(messenger0, "onConnectFailed")) {
                return;
            }
            if(this.mState != 2) {
                Log.w("MediaBrowserCompat", "onConnect from service while mState=" + MediaBrowserImplBase.getStateLabel(this.mState) + "... ignoring");
                return;
            }
            this.forceCloseConnection();
            this.mCallback.onConnectionFailed();
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onLoadChildren(Messenger messenger0, String s, List list0, Bundle bundle0, Bundle bundle1) {
            if(!this.isCurrent(messenger0, "onLoadChildren")) {
                return;
            }
            if(MediaBrowserCompat.DEBUG) {
                Log.d("MediaBrowserCompat", "onLoadChildren for " + this.mServiceComponent + " id=" + s);
            }
            Subscription mediaBrowserCompat$Subscription0 = (Subscription)this.mSubscriptions.get(s);
            if(mediaBrowserCompat$Subscription0 == null) {
                if(MediaBrowserCompat.DEBUG) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn\'t subscribed id=" + s);
                }
                return;
            }
            if(mediaBrowserCompat$Subscription0.getCallback(bundle0) != null) {
                if(bundle0 == null) {
                    if(list0 != null) {
                        this.mNotifyChildrenChangedOptions = bundle1;
                        this.mNotifyChildrenChangedOptions = null;
                        return;
                    }
                }
                else if(list0 != null) {
                    this.mNotifyChildrenChangedOptions = bundle1;
                    this.mNotifyChildrenChangedOptions = null;
                }
            }
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserServiceCallbackImpl
        public void onServiceConnected(Messenger messenger0, String s, Token mediaSessionCompat$Token0, Bundle bundle0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void search(String s, Bundle bundle0, SearchCallback mediaBrowserCompat$SearchCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.5 implements Runnable {
                final SearchCallback val$callback;
                final Bundle val$extras;
                final String val$query;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.5(SearchCallback mediaBrowserCompat$SearchCallback0, String s, Bundle bundle0) {
                    MediaBrowserImplBase.this = mediaBrowserCompat$MediaBrowserImplBase0;
                    this.val$callback = mediaBrowserCompat$SearchCallback0;
                    this.val$query = s;
                    this.val$extras = bundle0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void sendCustomAction(String s, Bundle bundle0, CustomActionCallback mediaBrowserCompat$CustomActionCallback0) {

            class android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.6 implements Runnable {
                final String val$action;
                final CustomActionCallback val$callback;
                final Bundle val$extras;

                android.support.v4.media.MediaBrowserCompat.MediaBrowserImplBase.6(MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase0, CustomActionCallback mediaBrowserCompat$CustomActionCallback0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void subscribe(String s, Bundle bundle0, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }

        @Override  // android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
        public void unsubscribe(String s, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }
    }

    interface MediaBrowserServiceCallbackImpl {
        void onConnectionFailed(Messenger arg1);

        void onLoadChildren(Messenger arg1, String arg2, List arg3, Bundle arg4, Bundle arg5);

        void onServiceConnected(Messenger arg1, String arg2, Token arg3, Bundle arg4);
    }

    public static class MediaItem implements Parcelable {
        public @interface Flags {
        }

        public static final Parcelable.Creator CREATOR;
        public static final int FLAG_BROWSABLE;
        public static final int FLAG_PLAYABLE;
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        static {
        }

        MediaItem(Parcel parcel0) {
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat0, int v) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        public static MediaItem fromMediaItem(Object object0) {
            if(object0 != null && Build.VERSION.SDK_INT >= 21) {
                int v = android.support.v4.media.MediaBrowserCompatApi21.MediaItem.getFlags(object0);
                return new MediaItem(MediaDescriptionCompat.fromMediaDescription(android.support.v4.media.MediaBrowserCompatApi21.MediaItem.getDescription(object0)), v);
            }
            return null;
        }

        public static List fromMediaItemList(List list0) {
        }

        public MediaDescriptionCompat getDescription() {
        }

        public int getFlags() {
            return this.mFlags;
        }

        public String getMediaId() {
            return this.mDescription.getMediaId();
        }

        public boolean isBrowsable() {
        }

        public boolean isPlayable() {
        }

        @Override
        public String toString() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class android.support.v4.media.MediaBrowserCompat.MediaItem.1 implements Parcelable.Creator {
            public MediaItem createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public MediaItem[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    public static abstract class SearchCallback {
        public void onError(String s, Bundle bundle0) {
        }

        public void onSearchResult(String s, Bundle bundle0, List list0) {
        }
    }

    static class SearchResultReceiver extends ResultReceiver {
        private final SearchCallback mCallback;
        private final Bundle mExtras;
        private final String mQuery;

        SearchResultReceiver(String s, Bundle bundle0, SearchCallback mediaBrowserCompat$SearchCallback0, Handler handler0) {
        }

        @Override  // android.support.v4.os.ResultReceiver
        public void onReceiveResult(int v, Bundle bundle0) {
        }
    }

    static class ServiceBinderWrapper {
        private Messenger mMessenger;
        private Bundle mRootHints;

        public ServiceBinderWrapper(IBinder iBinder0, Bundle bundle0) {
        }

        void addSubscription(String s, IBinder iBinder0, Bundle bundle0, Messenger messenger0) throws RemoteException {
        }

        void connect(Context context0, Messenger messenger0) throws RemoteException {
            Bundle bundle0 = new Bundle();
            bundle0.putString("data_package_name", "com.dji.industry.pilot");
            bundle0.putBundle("data_root_hints", this.mRootHints);
            this.sendRequest(1, bundle0, messenger0);
        }

        void disconnect(Messenger messenger0) throws RemoteException {
        }

        void getMediaItem(String s, ResultReceiver resultReceiver0, Messenger messenger0) throws RemoteException {
        }

        void registerCallbackMessenger(Context context0, Messenger messenger0) throws RemoteException {
        }

        void removeSubscription(String s, IBinder iBinder0, Messenger messenger0) throws RemoteException {
        }

        void search(String s, Bundle bundle0, ResultReceiver resultReceiver0, Messenger messenger0) throws RemoteException {
        }

        void sendCustomAction(String s, Bundle bundle0, ResultReceiver resultReceiver0, Messenger messenger0) throws RemoteException {
        }

        private void sendRequest(int v, Bundle bundle0, Messenger messenger0) throws RemoteException {
            Message message0 = Message.obtain();
            message0.what = v;
            message0.arg1 = 1;
            message0.setData(bundle0);
            message0.replyTo = messenger0;
            this.mMessenger.send(message0);
        }

        void unregisterCallbackMessenger(Messenger messenger0) throws RemoteException {
        }
    }

    static class Subscription {
        private final List mCallbacks;
        private final List mOptionsList;

        public SubscriptionCallback getCallback(Bundle bundle0) {
        }

        public List getCallbacks() {
        }

        public List getOptionsList() {
            return this.mOptionsList;
        }

        public boolean isEmpty() {
        }

        public void putCallback(Bundle bundle0, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        }
    }

    public static abstract class SubscriptionCallback {
        class android.support.v4.media.MediaBrowserCompat.SubscriptionCallback.StubApi21 implements android.support.v4.media.MediaBrowserCompatApi21.SubscriptionCallback {
            android.support.v4.media.MediaBrowserCompat.SubscriptionCallback.StubApi21(SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
            }

            List applyOptions(List list0, Bundle bundle0) {
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi21$SubscriptionCallback
            public void onChildrenLoaded(String s, List list0) {
                Subscription mediaBrowserCompat$Subscription0 = SubscriptionCallback.this.mSubscriptionRef == null ? null : ((Subscription)SubscriptionCallback.this.mSubscriptionRef.get());
                if(mediaBrowserCompat$Subscription0 == null) {
                    MediaItem.fromMediaItemList(list0);
                    return;
                }
                List list1 = MediaItem.fromMediaItemList(list0);
                List list2 = mediaBrowserCompat$Subscription0.getCallbacks();
                List list3 = mediaBrowserCompat$Subscription0.getOptionsList();
                for(int v = 0; v < list2.size(); ++v) {
                    Bundle bundle0 = (Bundle)list3.get(v);
                    if(bundle0 != null) {
                        this.applyOptions(list1, bundle0);
                    }
                }
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi21$SubscriptionCallback
            public void onError(String s) {
            }
        }

        class StubApi26 extends android.support.v4.media.MediaBrowserCompat.SubscriptionCallback.StubApi21 implements android.support.v4.media.MediaBrowserCompatApi26.SubscriptionCallback {
            StubApi26(SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi26$SubscriptionCallback
            public void onChildrenLoaded(String s, List list0, Bundle bundle0) {
                MediaItem.fromMediaItemList(list0);
            }

            @Override  // android.support.v4.media.MediaBrowserCompatApi26$SubscriptionCallback
            public void onError(String s, Bundle bundle0) {
            }
        }

        final Object mSubscriptionCallbackObj;
        WeakReference mSubscriptionRef;
        final IBinder mToken;

        public void onChildrenLoaded(String s, List list0) {
        }

        public void onChildrenLoaded(String s, List list0, Bundle bundle0) {
        }

        public void onError(String s) {
        }

        public void onError(String s, Bundle bundle0) {
        }

        void setSubscription(Subscription mediaBrowserCompat$Subscription0) {
        }
    }

    public static final String CUSTOM_ACTION_DOWNLOAD;
    public static final String CUSTOM_ACTION_REMOVE_DOWNLOADED_FILE;
    static final boolean DEBUG;
    public static final String EXTRA_DOWNLOAD_PROGRESS;
    public static final String EXTRA_MEDIA_ID;
    public static final String EXTRA_PAGE;
    public static final String EXTRA_PAGE_SIZE;
    static final String TAG;
    private final MediaBrowserImpl mImpl;

    static {
    }

    public MediaBrowserCompat(Context context0, ComponentName componentName0, ConnectionCallback mediaBrowserCompat$ConnectionCallback0, Bundle bundle0) {
        if(Build.VERSION.SDK_INT >= 26) {
            this.mImpl = new MediaBrowserImplApi26(context0, componentName0, mediaBrowserCompat$ConnectionCallback0, bundle0);
            return;
        }
        if(Build.VERSION.SDK_INT >= 23) {
            this.mImpl = new MediaBrowserImplApi23(context0, componentName0, mediaBrowserCompat$ConnectionCallback0, bundle0);
            return;
        }
        if(Build.VERSION.SDK_INT >= 21) {
            this.mImpl = new MediaBrowserImplApi21(context0, componentName0, mediaBrowserCompat$ConnectionCallback0, bundle0);
            return;
        }
        this.mImpl = new MediaBrowserImplBase(context0, componentName0, mediaBrowserCompat$ConnectionCallback0, bundle0);
    }

    public void connect() {
        this.mImpl.connect();
    }

    public void disconnect() {
    }

    public Bundle getExtras() {
    }

    public void getItem(String s, ItemCallback mediaBrowserCompat$ItemCallback0) {
    }

    public Bundle getNotifyChildrenChangedOptions() {
    }

    public String getRoot() {
    }

    public ComponentName getServiceComponent() {
        return this.mImpl.getServiceComponent();
    }

    public Token getSessionToken() {
        return this.mImpl.getSessionToken();
    }

    public boolean isConnected() {
    }

    public void search(String s, Bundle bundle0, SearchCallback mediaBrowserCompat$SearchCallback0) {
    }

    public void sendCustomAction(String s, Bundle bundle0, CustomActionCallback mediaBrowserCompat$CustomActionCallback0) {
    }

    public void subscribe(String s, Bundle bundle0, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
        if(!TextUtils.isEmpty(s)) {
            if(mediaBrowserCompat$SubscriptionCallback0 != null) {
                if(bundle0 != null) {
                    this.mImpl.subscribe(s, bundle0, mediaBrowserCompat$SubscriptionCallback0);
                    return;
                }
                throw new IllegalArgumentException("options are null");
            }
            throw new IllegalArgumentException("callback is null");
        }
        throw new IllegalArgumentException("parentId is empty");
    }

    public void subscribe(String s, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
    }

    public void unsubscribe(String s) {
        if(!TextUtils.isEmpty(s)) {
            this.mImpl.unsubscribe(s, null);
            return;
        }
        throw new IllegalArgumentException("parentId is empty");
    }

    public void unsubscribe(String s, SubscriptionCallback mediaBrowserCompat$SubscriptionCallback0) {
    }
}

