package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatInfo;
import com.google.firebase.internal.DataCollectionConfigStorage;
import com.google.firebase.platforminfo.DefaultUserAgentPublisher;
import com.google.firebase.platforminfo.KotlinDetector;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class FirebaseApp {
    public interface BackgroundStateChangeListener {
        void onBackgroundStateChanged(boolean arg1);
    }

    static class GlobalBackgroundStateListener implements com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener {
        private static AtomicReference INSTANCE;

        static {
        }

        static void access$100(Context context0) {
        }

        private static void ensureBackgroundStateListenerRegistered(Context context0) {
            if((context0.getApplicationContext() instanceof Application)) {
                Application application0 = (Application)context0.getApplicationContext();
                if(GlobalBackgroundStateListener.INSTANCE.get() == null) {
                    GlobalBackgroundStateListener firebaseApp$GlobalBackgroundStateListener0 = new GlobalBackgroundStateListener();
                    if(GlobalBackgroundStateListener.INSTANCE.compareAndSet(null, firebaseApp$GlobalBackgroundStateListener0)) {
                        BackgroundDetector.initialize(application0);
                        BackgroundDetector.getInstance().addListener(firebaseApp$GlobalBackgroundStateListener0);
                    }
                }
            }
        }

        @Override  // com.google.android.gms.common.api.internal.BackgroundDetector$BackgroundStateChangeListener
        public void onBackgroundStateChanged(boolean z) {
        }
    }

    static class UiExecutor implements Executor {
        private static final Handler HANDLER;

        static {
        }

        private UiExecutor() {
        }

        UiExecutor(com.google.firebase.FirebaseApp.1 firebaseApp$10) {
        }

        @Override
        public void execute(Runnable runnable0) {
            UiExecutor.HANDLER.post(runnable0);
        }
    }

    static class UserUnlockReceiver extends BroadcastReceiver {
        private static AtomicReference INSTANCE;
        private final Context applicationContext;

        static {
            UserUnlockReceiver.INSTANCE = new AtomicReference();
        }

        public UserUnlockReceiver(Context context0) {
        }

        static void access$200(Context context0) {
        }

        private static void ensureReceiverRegistered(Context context0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }

        public void unregister() {
        }
    }

    public static final String DEFAULT_APP_NAME;
    private static final String FIREBASE_ANDROID;
    private static final String FIREBASE_COMMON;
    static final Map INSTANCES;
    private static final String KOTLIN;
    private static final Object LOCK;
    private static final String LOG_TAG;
    private static final Executor UI_EXECUTOR;
    private final Context applicationContext;
    private final AtomicBoolean automaticResourceManagementEnabled;
    private final List backgroundStateChangeListeners;
    private final ComponentRuntime componentRuntime;
    private final Lazy dataCollectionConfigStorage;
    private final AtomicBoolean deleted;
    private final List lifecycleListeners;
    private final String name;
    private final FirebaseOptions options;

    static {
    }

    protected FirebaseApp(Context context0, String s, FirebaseOptions firebaseOptions0) {
        this.automaticResourceManagementEnabled = new AtomicBoolean(false);
        this.deleted = new AtomicBoolean();
        this.backgroundStateChangeListeners = new CopyOnWriteArrayList();
        this.lifecycleListeners = new CopyOnWriteArrayList();
        this.applicationContext = (Context)Preconditions.checkNotNull(context0);
        this.name = Preconditions.checkNotEmpty(s);
        this.options = (FirebaseOptions)Preconditions.checkNotNull(firebaseOptions0);
        List list0 = ComponentDiscovery.forContext(context0, ComponentDiscoveryService.class).discover();
        String s1 = KotlinDetector.detectVersion();
        Component[] arr_component = {Component.of(context0, Context.class, new Class[0]), Component.of(this, FirebaseApp.class, new Class[0]), Component.of(firebaseOptions0, FirebaseOptions.class, new Class[0]), LibraryVersionComponent.create("fire-android", ""), LibraryVersionComponent.create("fire-core", "19.3.0"), (s1 == null ? null : LibraryVersionComponent.create("kotlin", s1)), DefaultUserAgentPublisher.component(), DefaultHeartBeatInfo.component()};
        this.componentRuntime = new ComponentRuntime(FirebaseApp.UI_EXECUTOR, list0, arr_component);
        this.dataCollectionConfigStorage = new Lazy(FirebaseApp..Lambda.1.lambdaFactory$(this, context0));
    }

    static Object access$300() {
        return FirebaseApp.LOCK;
    }

    static void access$400(FirebaseApp firebaseApp0) {
    }

    static AtomicBoolean access$500(FirebaseApp firebaseApp0) {
    }

    static void access$600(FirebaseApp firebaseApp0, boolean z) {
    }

    public void addBackgroundStateChangeListener(BackgroundStateChangeListener firebaseApp$BackgroundStateChangeListener0) {
    }

    public void addLifecycleEventListener(FirebaseAppLifecycleListener firebaseAppLifecycleListener0) {
    }

    private void checkNotDeleted() {
    }

    public static void clearInstancesForTest() {
    }

    public void delete() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Object get(Class class0) {
    }

    private static List getAllAppNames() {
    }

    public Context getApplicationContext() {
    }

    public static List getApps(Context context0) {
    }

    public static FirebaseApp getInstance() {
    }

    public static FirebaseApp getInstance(String s) {
    }

    public String getName() {
    }

    public FirebaseOptions getOptions() {
    }

    public static String getPersistenceKey(String s, FirebaseOptions firebaseOptions0) {
    }

    public String getPersistenceKey() {
    }

    @Override
    public int hashCode() {
    }

    private void initializeAllApis() {
    }

    public static FirebaseApp initializeApp(Context context0) {
    }

    public static FirebaseApp initializeApp(Context context0, FirebaseOptions firebaseOptions0) {
    }

    public static FirebaseApp initializeApp(Context context0, FirebaseOptions firebaseOptions0, String s) {
    }

    public boolean isDataCollectionDefaultEnabled() {
    }

    public boolean isDefaultApp() {
    }

    static DataCollectionConfigStorage lambda$new$0(FirebaseApp firebaseApp0, Context context0) {
    }

    private static String normalize(String s) {
    }

    private void notifyBackgroundStateChangeListeners(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        for(Object object0: this.backgroundStateChangeListeners) {
            ((BackgroundStateChangeListener)object0).onBackgroundStateChanged(z);
        }
    }

    private void notifyOnAppDeleted() {
    }

    public void removeBackgroundStateChangeListener(BackgroundStateChangeListener firebaseApp$BackgroundStateChangeListener0) {
        this.checkNotDeleted();
        this.backgroundStateChangeListeners.remove(firebaseApp$BackgroundStateChangeListener0);
    }

    public void removeLifecycleEventListener(FirebaseAppLifecycleListener firebaseAppLifecycleListener0) {
    }

    public void setAutomaticResourceManagementEnabled(boolean z) {
        this.checkNotDeleted();
        if(this.automaticResourceManagementEnabled.compareAndSet(((boolean)(((int)z) ^ 1)), ((boolean)(((int)z))))) {
            boolean z1 = BackgroundDetector.getInstance().isInBackground();
            if(((int)z) != 0 && (z1)) {
                this.notifyBackgroundStateChangeListeners(true);
                return;
            }
            if(((int)z) == 0 && (z1)) {
                this.notifyBackgroundStateChangeListeners(false);
            }
        }
    }

    public void setDataCollectionDefaultEnabled(boolean z) {
    }

    @Override
    public String toString() {
    }

    class com.google.firebase.FirebaseApp.1 {
    }

}

