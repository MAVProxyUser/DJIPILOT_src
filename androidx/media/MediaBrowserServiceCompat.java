package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder.DeathRecipient;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat.MediaItem;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class MediaBrowserServiceCompat extends Service {
    public static final class BrowserRoot {
        public static final String EXTRA_OFFLINE;
        public static final String EXTRA_RECENT;
        public static final String EXTRA_SUGGESTED;
        public static final String auy;
        private final Bundle mExtras;
        private final String mRootId;

        public BrowserRoot(String s, Bundle bundle0) {
        }

        public Bundle getExtras() {
        }

        public String getRootId() {
        }
    }

    class ConnectionRecord implements IBinder.DeathRecipient {
        public final RemoteUserInfo auA;
        public final Bundle auB;
        public final ServiceCallbacks auC;
        public final HashMap auD;
        public BrowserRoot auE;
        final MediaBrowserServiceCompat auv;
        public final String auz;
        public final int pid;
        public final int uid;

        ConnectionRecord(MediaBrowserServiceCompat mediaBrowserServiceCompat0, String s, int v, int v1, Bundle bundle0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
        }

        @Override  // android.os.IBinder$DeathRecipient
        public void binderDied() {

            class androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1 implements Runnable {
                final ConnectionRecord auF;

                androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1(ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    interface MediaBrowserServiceImpl {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Token arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo arg1, String arg2, Bundle arg3);

        Bundle getBrowserRootHints();

        RemoteUserInfo lp();

        void notifyChildrenChanged(String arg1, Bundle arg2);

        IBinder onBind(Intent arg1);

        void onCreate();
    }

    class MediaBrowserServiceImplApi21 implements MediaBrowserServiceImpl, ServiceCompatProxy {
        final List auG;
        Object auH;
        final MediaBrowserServiceCompat auv;
        Messenger mMessenger;

        MediaBrowserServiceImplApi21(MediaBrowserServiceCompat mediaBrowserServiceCompat0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.3 implements Runnable {
                final MediaBrowserServiceImplApi21 auJ;
                final Bundle auL;
                final String aus;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.3(MediaBrowserServiceImplApi21 mediaBrowserServiceCompat$MediaBrowserServiceImplApi210, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                    for(Object object0: this.auJ.auv.aun.keySet()) {
                        ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0 = (ConnectionRecord)this.auJ.auv.aun.get(((IBinder)object0));
                        this.auJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaBrowserServiceCompat$ConnectionRecord0, this.aus, this.auL);
                    }
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompatApi21$ServiceCompatProxy
        public androidx.media.MediaBrowserServiceCompatApi21.BrowserRoot Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, Bundle bundle0) {
            Bundle bundle1;
            if(bundle0 != null && bundle0.getInt("extra_client_version", 0) != 0) {
                bundle0.remove("extra_client_version");
                this.mMessenger = new Messenger(this.auv.aup);
                bundle1 = new Bundle();
                bundle1.putInt("extra_service_version", 2);
                BundleCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle1, "extra_messenger", this.mMessenger.getBinder());
                if(this.auv.auq == null) {
                    this.auG.add(bundle1);
                }
                else {
                    IMediaSession iMediaSession0 = this.auv.auq.getExtraBinder();
                    BundleCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle1, "extra_session_binder", (iMediaSession0 == null ? null : iMediaSession0.asBinder()));
                }
            }
            else {
                bundle1 = null;
            }
            this.auv.auo = new ConnectionRecord(this.auv, s, -1, v, bundle0, null);
            BrowserRoot mediaBrowserServiceCompat$BrowserRoot0 = this.auv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, bundle0);
            this.auv.auo = null;
            if(mediaBrowserServiceCompat$BrowserRoot0 == null) {
                return null;
            }
            if(bundle1 == null) {
                return new androidx.media.MediaBrowserServiceCompatApi21.BrowserRoot(mediaBrowserServiceCompat$BrowserRoot0.getRootId(), mediaBrowserServiceCompat$BrowserRoot0.getExtras());
            }
            if(mediaBrowserServiceCompat$BrowserRoot0.getExtras() != null) {
                bundle1.putAll(mediaBrowserServiceCompat$BrowserRoot0.getExtras());
            }
            return new androidx.media.MediaBrowserServiceCompatApi21.BrowserRoot(mediaBrowserServiceCompat$BrowserRoot0.getRootId(), bundle1);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.4 implements Runnable {
                final MediaBrowserServiceImplApi21 auJ;
                final Bundle auL;
                final RemoteUserInfo auM;
                final String aus;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.4(RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {
                    MediaBrowserServiceImplApi21.this = mediaBrowserServiceCompat$MediaBrowserServiceImplApi210;
                    this.auM = mediaSessionManager$RemoteUserInfo0;
                    this.aus = s;
                    this.auL = bundle0;
                    super();
                }

                @Override
                public void run() {
                    for(int v = 0; v < MediaBrowserServiceImplApi21.this.auv.aun.size(); ++v) {
                        ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0 = (ConnectionRecord)MediaBrowserServiceImplApi21.this.auv.aun.valueAt(v);
                        if(mediaBrowserServiceCompat$ConnectionRecord0.auA.equals(this.auM)) {
                            MediaBrowserServiceImplApi21.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaBrowserServiceCompat$ConnectionRecord0, this.aus, this.auL);
                        }
                    }
                }
            }

        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Token mediaSessionCompat$Token0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.1 implements Runnable {
                final Token auI;
                final MediaBrowserServiceImplApi21 auJ;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.1(MediaBrowserServiceImplApi21 mediaBrowserServiceCompat$MediaBrowserServiceImplApi210, Token mediaSessionCompat$Token0) {
                }

                @Override
                public void run() {
                }
            }

        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, String s, Bundle bundle0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompatApi21$ServiceCompatProxy
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ResultWrapper mediaBrowserServiceCompatApi21$ResultWrapper0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2 extends Result {
                final MediaBrowserServiceImplApi21 auJ;
                final ResultWrapper auK;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2(MediaBrowserServiceImplApi21 mediaBrowserServiceCompat$MediaBrowserServiceImplApi210, Object object0, ResultWrapper mediaBrowserServiceCompatApi21$ResultWrapper0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                void Kkkkkkkkkkkkkkkkkk(Object object0) {
                }

                void Wwwwwwwwwwwwwwwwwwwwww(List list0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                public void detach() {
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public Bundle getBrowserRootHints() {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public RemoteUserInfo lp() {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void notifyChildrenChanged(String s, Bundle bundle0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bundle0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bundle0);
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public IBinder onBind(Intent intent0) {
            return MediaBrowserServiceCompatApi21.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.auH, intent0);
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void onCreate() {
        }
    }

    class MediaBrowserServiceImplApi23 extends MediaBrowserServiceImplApi21 implements androidx.media.MediaBrowserServiceCompatApi23.ServiceCompatProxy {
        final MediaBrowserServiceCompat auv;

        @Override  // androidx.media.MediaBrowserServiceCompatApi23$ServiceCompatProxy
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ResultWrapper mediaBrowserServiceCompatApi21$ResultWrapper0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1 extends Result {
                final ResultWrapper auK;
                final MediaBrowserServiceImplApi23 auN;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1(MediaBrowserServiceImplApi23 mediaBrowserServiceCompat$MediaBrowserServiceImplApi230, Object object0, ResultWrapper mediaBrowserServiceCompatApi21$ResultWrapper0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                void Kkkkkkkkkkkkkkkkkk(Object object0) {
                }

                void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaItem mediaBrowserCompat$MediaItem0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                public void detach() {
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21
        public void onCreate() {
        }
    }

    class MediaBrowserServiceImplApi26 extends MediaBrowserServiceImplApi23 implements androidx.media.MediaBrowserServiceCompatApi26.ServiceCompatProxy {
        final MediaBrowserServiceCompat auv;

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0) {
            if(bundle0 != null) {
                MediaBrowserServiceCompatApi26.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.auH, s, bundle0);
                return;
            }
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, null);
        }

        @Override  // androidx.media.MediaBrowserServiceCompatApi26$ServiceCompatProxy
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, androidx.media.MediaBrowserServiceCompatApi26.ResultWrapper mediaBrowserServiceCompatApi26$ResultWrapper0, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1 extends Result {
                final androidx.media.MediaBrowserServiceCompatApi26.ResultWrapper auO;
                final MediaBrowserServiceImplApi26 auP;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1(MediaBrowserServiceImplApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi260, Object object0, androidx.media.MediaBrowserServiceCompatApi26.ResultWrapper mediaBrowserServiceCompatApi26$ResultWrapper0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                void Kkkkkkkkkkkkkkkkkk(Object object0) {
                }

                void Wwwwwwwwwwwwwwwwwwwwww(List list0) {
                }

                @Override  // androidx.media.MediaBrowserServiceCompat$Result
                public void detach() {
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21
        public Bundle getBrowserRootHints() {
            if(MediaBrowserServiceCompat.this.auo != null) {
                return MediaBrowserServiceCompat.this.auo.auB == null ? null : new Bundle(MediaBrowserServiceCompat.this.auo.auB);
            }
            return MediaBrowserServiceCompatApi26.Kkkkkkkkkkkkkkkk(this.auH);
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi23
        public void onCreate() {
        }
    }

    class MediaBrowserServiceImplApi28 extends MediaBrowserServiceImplApi26 {
        final MediaBrowserServiceCompat auv;

        MediaBrowserServiceImplApi28(MediaBrowserServiceCompat mediaBrowserServiceCompat0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21
        public RemoteUserInfo lp() {
        }
    }

    class MediaBrowserServiceImplBase implements MediaBrowserServiceImpl {
        final MediaBrowserServiceCompat auv;
        private Messenger mMessenger;

        MediaBrowserServiceImplBase(MediaBrowserServiceCompat mediaBrowserServiceCompat0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, String s, Bundle bundle0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Token mediaSessionCompat$Token0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.1 implements Runnable {
                final Token auI;
                final MediaBrowserServiceImplBase auQ;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.1(MediaBrowserServiceImplBase mediaBrowserServiceCompat$MediaBrowserServiceImplBase0, Token mediaSessionCompat$Token0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.3 implements Runnable {
                final Bundle auL;
                final RemoteUserInfo auM;
                final MediaBrowserServiceImplBase auQ;
                final String aus;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.3(MediaBrowserServiceImplBase mediaBrowserServiceCompat$MediaBrowserServiceImplBase0, RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                    for(int v = 0; v < this.auQ.auv.aun.size(); ++v) {
                        ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0 = (ConnectionRecord)this.auQ.auv.aun.valueAt(v);
                        if(mediaBrowserServiceCompat$ConnectionRecord0.auA.equals(this.auM)) {
                            this.auQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaBrowserServiceCompat$ConnectionRecord0, this.aus, this.auL);
                            return;
                        }
                    }
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public Bundle getBrowserRootHints() {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public RemoteUserInfo lp() {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void notifyChildrenChanged(String s, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.2 implements Runnable {
                final Bundle auL;
                final MediaBrowserServiceImplBase auQ;
                final String aus;

                androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplBase.2(MediaBrowserServiceImplBase mediaBrowserServiceCompat$MediaBrowserServiceImplBase0, String s, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public IBinder onBind(Intent intent0) {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImpl
        public void onCreate() {
        }
    }

    public static class Result {
        private final Object auR;
        private boolean auS;
        private boolean auT;
        private boolean auU;
        private boolean auV;
        private int mFlags;

        Result(Object object0) {
        }

        void Kkkkkkkkkkkkkkkkkk(Object object0) {
        }

        private void Wwwwwwwwwwwwww(Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwww(Bundle bundle0) {
        }

        public void Wwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        void Wwwwwwwwwwwwwwwww(Bundle bundle0) {
        }

        void Wwwwwwwwwwwwwwwwww(Bundle bundle0) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.auR);
        }

        public void detach() {
        }

        int getFlags() {
            return this.mFlags;
        }

        boolean isDone() {
        }

        public void sendResult(Object object0) {
        }

        void setFlags(int v) {
        }
    }

    class ServiceBinderImpl {
        final MediaBrowserServiceCompat auv;

        ServiceBinderImpl(MediaBrowserServiceCompat mediaBrowserServiceCompat0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
            androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.7 mediaBrowserServiceCompat$ServiceBinderImpl$70 = new Runnable(mediaBrowserServiceCompat$ServiceCallbacks0) {
                final ServiceCallbacks auW;
                final ServiceBinderImpl avb;

                {
                    ServiceBinderImpl.this = mediaBrowserServiceCompat$ServiceBinderImpl0;
                    this.auW = mediaBrowserServiceCompat$ServiceCallbacks0;
                    super();
                }

                @Override
                public void run() {
                }
            };
            this.auv.aup.postOrRun(mediaBrowserServiceCompat$ServiceBinderImpl$70);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, ResultReceiver resultReceiver0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {

            class androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9 implements Runnable {
                final ServiceCallbacks auW;
                final ResultReceiver auw;
                final ServiceBinderImpl avb;
                final String val$action;
                final Bundle val$extras;

                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9(ServiceBinderImpl mediaBrowserServiceCompat$ServiceBinderImpl0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0, String s, Bundle bundle0, ResultReceiver resultReceiver0) {
                }

                @Override
                public void run() {
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {

            class androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2 implements Runnable {
                final ServiceCallbacks auW;
                final ServiceBinderImpl avb;

                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2(ServiceBinderImpl mediaBrowserServiceCompat$ServiceBinderImpl0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
                }

                @Override
                public void run() {
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0, String s, int v, int v1, Bundle bundle0) {

            class androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6 implements Runnable {
                final ServiceCallbacks auW;
                final String auX;
                final int auY;
                final int auZ;
                final Bundle ava;
                final ServiceBinderImpl avb;

                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6(ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0, String s, int v, int v1, Bundle bundle0) {
                    ServiceBinderImpl.this = mediaBrowserServiceCompat$ServiceBinderImpl0;
                    this.auW = mediaBrowserServiceCompat$ServiceCallbacks0;
                    this.auX = s;
                    this.auY = v;
                    this.auZ = v1;
                    this.ava = bundle0;
                    super();
                }

                @Override
                public void run() {
                    IBinder iBinder0 = this.auW.asBinder();
                    ServiceBinderImpl.this.auv.aun.remove(iBinder0);
                    ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0 = new ConnectionRecord(ServiceBinderImpl.this.auv, this.auX, this.auY, this.auZ, this.ava, this.auW);
                    ServiceBinderImpl.this.auv.aun.put(iBinder0, mediaBrowserServiceCompat$ConnectionRecord0);
                    try {
                        iBinder0.linkToDeath(mediaBrowserServiceCompat$ConnectionRecord0, 0);
                    }
                    catch(RemoteException unused_ex) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                    }
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, Bundle bundle0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
            if(this.auv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v1)) {
                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.1 mediaBrowserServiceCompat$ServiceBinderImpl$10 = new Runnable(mediaBrowserServiceCompat$ServiceCallbacks0, s, v, v1, bundle0) {
                    final ServiceCallbacks auW;
                    final String auX;
                    final int auY;
                    final int auZ;
                    final Bundle ava;
                    final ServiceBinderImpl avb;

                    @Override
                    public void run() {
                    }
                };
                this.auv.aup.postOrRun(mediaBrowserServiceCompat$ServiceBinderImpl$10);
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + v1 + " package=" + s);
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, ResultReceiver resultReceiver0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
            if(!TextUtils.isEmpty(s) && resultReceiver0 != null) {
                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.8 mediaBrowserServiceCompat$ServiceBinderImpl$80 = new Runnable(mediaBrowserServiceCompat$ServiceCallbacks0, s, bundle0, resultReceiver0) {
                    final ServiceCallbacks auW;
                    final ResultReceiver auw;
                    final ServiceBinderImpl avb;
                    final Bundle val$extras;
                    final String val$query;

                    @Override
                    public void run() {
                    }
                };
                this.auv.aup.postOrRun(mediaBrowserServiceCompat$ServiceBinderImpl$80);
            }
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IBinder iBinder0, Bundle bundle0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {

            class androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3 implements Runnable {
                final String TU;
                final Bundle auL;
                final ServiceCallbacks auW;
                final ServiceBinderImpl avb;
                final IBinder avc;

                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3(ServiceBinderImpl mediaBrowserServiceCompat$ServiceBinderImpl0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0, String s, IBinder iBinder0, Bundle bundle0) {
                }

                @Override
                public void run() {
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, IBinder iBinder0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {

            class androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4 implements Runnable {
                final String TU;
                final ServiceCallbacks auW;
                final ServiceBinderImpl avb;
                final IBinder avc;

                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4(ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0, String s, IBinder iBinder0) {
                    ServiceBinderImpl.this = mediaBrowserServiceCompat$ServiceBinderImpl0;
                    this.auW = mediaBrowserServiceCompat$ServiceCallbacks0;
                    this.TU = s;
                    this.avc = iBinder0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ResultReceiver resultReceiver0, ServiceCallbacks mediaBrowserServiceCompat$ServiceCallbacks0) {
            if(!TextUtils.isEmpty(s) && resultReceiver0 != null) {
                androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.5 mediaBrowserServiceCompat$ServiceBinderImpl$50 = new Runnable(mediaBrowserServiceCompat$ServiceCallbacks0, s, resultReceiver0) {
                    final ServiceCallbacks auW;
                    final ResultReceiver auw;
                    final ServiceBinderImpl avb;
                    final String val$mediaId;

                    @Override
                    public void run() {
                    }
                };
                this.auv.aup.postOrRun(mediaBrowserServiceCompat$ServiceBinderImpl$50);
            }
        }
    }

    interface ServiceCallbacks {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, Token arg2, Bundle arg3) throws RemoteException;

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, List arg2, Bundle arg3, Bundle arg4) throws RemoteException;

        IBinder asBinder();

        void lq() throws RemoteException;
    }

    static class ServiceCallbacksCompat implements ServiceCallbacks {
        final Messenger avd;

        ServiceCallbacksCompat(Messenger messenger0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bundle bundle0) throws RemoteException {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$ServiceCallbacks
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Token mediaSessionCompat$Token0, Bundle bundle0) throws RemoteException {
            if(bundle0 == null) {
                bundle0 = new Bundle();
            }
            bundle0.putInt("extra_service_version", 2);
            Bundle bundle1 = new Bundle();
            bundle1.putString("data_media_item_id", s);
            bundle1.putParcelable("data_media_session_token", mediaSessionCompat$Token0);
            bundle1.putBundle("data_root_hints", bundle0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, bundle1);
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$ServiceCallbacks
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0, Bundle bundle0, Bundle bundle1) throws RemoteException {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$ServiceCallbacks
        public IBinder asBinder() {
        }

        @Override  // androidx.media.MediaBrowserServiceCompat$ServiceCallbacks
        public void lq() throws RemoteException {
        }
    }

    final class ServiceHandler extends Handler {
        final MediaBrowserServiceCompat auv;
        private final ServiceBinderImpl ave;

        ServiceHandler(MediaBrowserServiceCompat mediaBrowserServiceCompat0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }

        public void postOrRun(Runnable runnable0) {
        }

        @Override  // android.os.Handler
        public boolean sendMessageAtTime(Message message0, long v) {
        }
    }

    static final boolean DEBUG;
    public static final int RESULT_ERROR;
    public static final int RESULT_OK;
    public static final String SERVICE_INTERFACE;
    static final String TAG;
    private static final float auf;
    private MediaBrowserServiceImpl aug;
    public static final String auh;
    public static final String aui;
    static final int auj;
    static final int auk;
    static final int aul;
    public static final int aum;
    final ArrayMap aun;
    ConnectionRecord auo;
    final ServiceHandler aup;
    Token auq;

    static {
    }

    public void Illlllllllllllllllllllll(String s) {
    }

    public void Kkkkkkkkkkkkk(Context context0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v) {
        if(s == null) {
            return false;
        }
        String[] arr_s = this.getPackageManager().getPackagesForUid(v);
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            if(arr_s[v1].equals(s)) {
                return true;
            }
        }
        return false;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, ResultReceiver resultReceiver0) {

        class androidx.media.MediaBrowserServiceCompat.4 extends Result {
            final MediaBrowserServiceCompat auv;
            final ResultReceiver auw;

            androidx.media.MediaBrowserServiceCompat.4(MediaBrowserServiceCompat mediaBrowserServiceCompat0, Object object0, ResultReceiver resultReceiver0) {
            }

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Kkkkkkkkkkkkkkkkkk(Object object0) {
            }

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Wwwwwwwwwwwwwwwww(Bundle bundle0) {
            }

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Wwwwwwwwwwwwwwwwww(Bundle bundle0) {
                this.auw.send(1, bundle0);
            }

            void Wwwwwwwwwwwwwwwwwww(Bundle bundle0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, Result mediaBrowserServiceCompat$Result0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Result mediaBrowserServiceCompat$Result0) {
        mediaBrowserServiceCompat$Result0.setFlags(2);
        mediaBrowserServiceCompat$Result0.sendResult(null);
    }

    public abstract BrowserRoot Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, int arg2, Bundle arg3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Token mediaSessionCompat$Token0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteUserInfo mediaSessionManager$RemoteUserInfo0, String s, Bundle bundle0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, ResultReceiver resultReceiver0) {
        androidx.media.MediaBrowserServiceCompat.3 mediaBrowserServiceCompat$30 = new Result(s, resultReceiver0) {
            final MediaBrowserServiceCompat auv;
            final ResultReceiver auw;

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Kkkkkkkkkkkkkkkkkk(Object object0) {
            }

            void Wwwwwwwwwwwwwwwwwwwwww(List list0) {
            }
        };
        this.auo = mediaBrowserServiceCompat$ConnectionRecord0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, bundle0, mediaBrowserServiceCompat$30);
        this.auo = null;
        if(mediaBrowserServiceCompat$30.isDone()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + s);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Bundle bundle0, Result mediaBrowserServiceCompat$Result0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, Bundle bundle0, Bundle bundle1) {

        class androidx.media.MediaBrowserServiceCompat.1 extends Result {
            final ConnectionRecord aur;
            final String aus;
            final Bundle aut;
            final Bundle auu;
            final MediaBrowserServiceCompat auv;

            androidx.media.MediaBrowserServiceCompat.1(MediaBrowserServiceCompat mediaBrowserServiceCompat0, Object object0, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, String s, Bundle bundle0, Bundle bundle1) {
            }

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Kkkkkkkkkkkkkkkkkk(Object object0) {
            }

            void Wwwwwwwwwwwwwwwwwwwwww(List list0) {
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, IBinder iBinder0, Bundle bundle0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, ResultReceiver resultReceiver0) {
        androidx.media.MediaBrowserServiceCompat.2 mediaBrowserServiceCompat$20 = new Result(s, resultReceiver0) {
            final MediaBrowserServiceCompat auv;
            final ResultReceiver auw;

            @Override  // androidx.media.MediaBrowserServiceCompat$Result
            void Kkkkkkkkkkkkkkkkkk(Object object0) {
            }

            void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaItem mediaBrowserCompat$MediaItem0) {
            }
        };
        this.auo = mediaBrowserServiceCompat$ConnectionRecord0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, mediaBrowserServiceCompat$20);
        this.auo = null;
        if(mediaBrowserServiceCompat$20.isDone()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + s);
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, Result arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Result mediaBrowserServiceCompat$Result0, Bundle bundle0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ConnectionRecord mediaBrowserServiceCompat$ConnectionRecord0, IBinder iBinder0) {
        boolean z = true;
        boolean z1 = false;
        if(iBinder0 == null) {
            try {
                Object object0 = mediaBrowserServiceCompat$ConnectionRecord0.auD.remove(s);
                if(object0 == null) {
                    z = false;
                }
                this.auo = mediaBrowserServiceCompat$ConnectionRecord0;
                this.auo = null;
                return z;
            label_9:
                List list0 = (List)mediaBrowserServiceCompat$ConnectionRecord0.auD.get(s);
                if(list0 != null) {
                    Iterator iterator0 = list0.iterator();
                    while(iterator0.hasNext()) {
                        Object object1 = iterator0.next();
                        if(iBinder0 != ((Pair)object1).first) {
                            continue;
                        }
                        iterator0.remove();
                        z1 = true;
                    }
                    if(list0.size() == 0) {
                        mediaBrowserServiceCompat$ConnectionRecord0.auD.remove(s);
                    }
                }
                this.auo = mediaBrowserServiceCompat$ConnectionRecord0;
                this.auo = null;
                return z1;
            }
            catch(Throwable throwable0) {
                this.auo = mediaBrowserServiceCompat$ConnectionRecord0;
                this.auo = null;
                throw throwable0;
            }
        }
        goto label_9;
    }

    List applyOptions(List list0, Bundle bundle0) {
    }

    @Override  // android.app.Service
    public void dump(FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public final Bundle getBrowserRootHints() {
    }

    public Token getSessionToken() {
    }

    public final RemoteUserInfo lp() {
        return this.aug.lp();
    }

    public void notifyChildrenChanged(String s) {
        if(s != null) {
            this.aug.notifyChildrenChanged(s, null);
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    public void notifyChildrenChanged(String s, Bundle bundle0) {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }
}

