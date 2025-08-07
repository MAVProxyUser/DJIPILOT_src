package dji.sdk.sdkmanager;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.sqlite.SQLiteDatabase;
import androidx.lifecycle.LifecycleObserver;
import com.dji.diagnostic.DiagnosticManager;
import dji.common.bus.LogicEventBus;
import dji.common.error.DJIError;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.flysafe.DJIFlySafeDBLoader.OnDownloadListener;
import dji.internal.flysafe.DJIFlySafeDBLoader;
import dji.internal.logics.LogicManager.SDKRegistrationEvent;
import dji.internal.network.BaseRemoteService.SDKRemoteServiceCallback;
import dji.internal.network.DJIFeatureFlags;
import dji.internal.registration.RegistrationController.OnRegistrationResultListener;
import dji.internal.registration.RegistrationController;
import dji.internal.registration.SDKPublicProvider;
import dji.keysdk.KeyManager;
import dji.log.DJILog;
import dji.logic.receiver.DJIProductAccessManager;
import dji.midware.MidWare;
import dji.midware.broadcastReceivers.DJINetWorkReceiver;
import dji.midware.reflect.MidwareInjectManager;
import dji.midware.sdk.DJISDKInnerInitEvent.InitType;
import dji.midware.sdk.DJISDKInnerInitEvent;
import dji.midware.usb.P3.UsbAccessoryService;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyforbid.SDKDBController;
import dji.sdk.base.BaseComponent;
import dji.sdk.base.BaseProduct.ComponentKey;
import dji.sdk.base.BaseProduct;
import dji.sdk.flightcontroller.FlyZoneManager;
import dji.sdk.flighthub.FlightHubManager;
import dji.sdk.mission.MissionControl;
import dji.sdk.mobilenetwork.MobileNetworkManager;
import dji.sdk.network.RTKNetworkServiceProvider;
import dji.sdk.realname.AppActivationManager;
import dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.AbstractionChangeEvent;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.afinal.FinalDb.DbUpdateListener;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.upgrade.UpgradeManager;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.SubscriberExceptionEvent;
import org.greenrobot.eventbus.ThreadMode;

public class DJISDKManager {
    class DJILifecycleListener implements LifecycleObserver {
        private DJILifecycleListener(DJISDKManager dJISDKManager0) {
        }

        DJILifecycleListener(dji.sdk.sdkmanager.DJISDKManager.1 dJISDKManager$10) {
        }

        void onMoveToBackground() {
        }

        void onMoveToForeground() {
        }
    }

    public interface SDKManagerCallback {
        void onComponentChange(ComponentKey arg1, BaseComponent arg2, BaseComponent arg3);

        void onDatabaseDownloadProgress(long arg1, long arg2);

        void onInitProcess(DJISDKInitEvent arg1, int arg2);

        void onProductConnect(BaseProduct arg1);

        void onProductDisconnect();

        void onRegister(DJIError arg1);
    }

    private static final String LDM_PLUS_LICENSE_FILE_EXTENSION;
    private static final String LDM_PLUS_LICENSE_ROOT_PATH;
    private static final String SDK_BETA_VERSION;
    private static final String SDK_VERSION;
    private static final String TAG;
    private static final double TOTAL_PROCESS;
    public static final String USB_ACCESSORY_ATTACHED;
    private AppActivationManager appActivationManager;
    private BaseProduct baseProduct;
    private BluetoothProductConnector bluetoothProductConnector;
    private Context context;
    private AtomicInteger currentInitRes;
    private SDKDBController dbController;
    private DJIFeatureFlags featureFlags;
    private FlightHubManager flightHubManager;
    private FlyZoneManager flyZoneManager;
    private AtomicBoolean initSDKFlag;
    private static DJISDKManager instance;
    private boolean isSupportOnlyForBluetoothDevice;
    private DJILifecycleListener lifecycleListener;
    private MobileNetworkManager mobileNetworkManager;
    private volatile MRTCLiveStreamManager mrtcLiveStreamManager;
    private DJINetWorkReceiver netWorkReceiver;
    private OnRegistrationResultListener onRegistrationResultListener;
    private RegistrationController registrationController;
    private RTKNetworkServiceProvider rtkNetworkServiceProvider;
    private SDKManagerCallback sdkManagerCallback;
    private long startInitSdkTime;
    protected CompositeSubscription subscriptions;
    private final int totalInitRes;
    private DJIProductAccessManager usbAccessoryAccessManager;

    static {
    }

    static SDKManagerCallback access$100(DJISDKManager dJISDKManager0) {
    }

    static String access$200() {
    }

    static DJIFeatureFlags access$300(DJISDKManager dJISDKManager0) {
    }

    static DJIFeatureFlags access$302(DJISDKManager dJISDKManager0, DJIFeatureFlags dJIFeatureFlags0) {
    }

    static void access$400(DJISDKManager dJISDKManager0) {
    }

    static DJISDKManager access$500() {
    }

    static void access$600(DJISDKManager dJISDKManager0, Context context0) {
    }

    public void addSubscription(Subscription subscription0) {
    }

    public void closeAOAConnection() {
    }

    public void destroy() {
    }

    private void dumpKeys(String s, int v) {
    }

    public void enableBridgeModeWithBridgeAppIP(String s) {
        if(DJISDKManager.shouldAllowAccessToSDK()) {
            MidWare.jTZ = s;
            UsbAccessoryService.registerAoaReceiver(this.context);
            UsbAccessoryService.getInstance().dID();
        }
    }

    public AppActivationManager getAppActivationManager() {
    }

    public static String getAppID(Context context0) {
        try {
            return context0.getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80).metaData.getString("com.dji.sdk.API_KEY");
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            DJILog.e(DJISDKManager.TAG, "Exception is: " + packageManager$NameNotFoundException0.getMessage(), new Object[0]);
            return "";
        }
    }

    public BluetoothProductConnector getBluetoothProductConnector() {
    }

    public Context getContext() {
    }

    public DiagnosticManager getDiagnosticManager() {
    }

    private void getFeatureFlagsFromServer() {

        class dji.sdk.sdkmanager.DJISDKManager.4 implements SDKRemoteServiceCallback {
            dji.sdk.sdkmanager.DJISDKManager.4(DJISDKManager dJISDKManager0) {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onFailure() {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public FlightHubManager getFlightHubManager() {
    }

    public FlyZoneManager getFlyZoneManager() {
    }

    public static DJISDKManager getInstance() {
    }

    public KeyManager getKeyManager() {
    }

    public LDMManager getLDMManager() {
    }

    public LiveStreamManager getLiveStreamManager() {
        return DJISDKManager.shouldAllowAccessToSDK() ? LiveStreamManager.getInstance() : null;
    }

    public String getLogPath() {
    }

    public MRTCLiveStreamManager getMRTCLiveStreamManager() {
    }

    public MissionControl getMissionControl() {
    }

    public MobileNetworkManager getMobileNetworkManager() {
    }

    public BaseProduct getProduct() {
    }

    public RTKNetworkServiceProvider getRTKNetworkServiceProvider() {
    }

    public String getRegistrationSDKVersion() {
    }

    public String getSDKVersion() {
    }

    public String getSdkBetaVersion() {
    }

    public UpgradeManager getUpgradeManager() {
    }

    public boolean hasSDKRegistered() {
    }

    private void initLog(Context context0) {
    }

    private void initParams() {

        class dji.sdk.sdkmanager.DJISDKManager.2 implements DbUpdateListener {
            dji.sdk.sdkmanager.DJISDKManager.2() {
                DJISDKManager.this = dJISDKManager0;
                super();
            }

            @Override  // dji.thirdparty.afinal.FinalDb$DbUpdateListener
            public void onDowngrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
            }

            @Override  // dji.thirdparty.afinal.FinalDb$DbUpdateListener
            public void onUpgrade(SQLiteDatabase sQLiteDatabase0, int v, int v1) {
            }
        }

    }

    private void initSDKManager() {
        SDKPublicProvider sDKPublicProvider0 = new SDKPublicProvider();
        MidwareInjectManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sDKPublicProvider0);
        DJIEventBusUtil.register(this);
        this.initParams();
    }

    private void loadDarkFile(Context context0) {
    }

    private void notifyFlagsChange() {
    }

    private void notifyStartupToGo4AndGo3(Context context0) {
        context0.sendBroadcast(new Intent("dji.sdk.STARTUP"));
    }

    public void onEvent3MainThread(DJISDKInnerInitEvent dJISDKInnerInitEvent0) {
    }

    public void onEvent3MainThread(AbstractionChangeEvent dJISDKCacheHWAbstractionLayer$AbstractionChangeEvent0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEventException(SubscriberExceptionEvent subscriberExceptionEvent0) {
    }

    private void onIsOsmoChange(DJISDKCacheParamValue dJISDKCacheParamValue0) {
    }

    private void registerApp(Context context0) {
    }

    public void registerApp(Context context0, SDKManagerCallback dJISDKManager$SDKManagerCallback0) {

        class dji.sdk.sdkmanager.DJISDKManager.5 implements Runnable {
            final Context val$context;

            dji.sdk.sdkmanager.DJISDKManager.5(Context context0) {
                DJISDKManager.this = dJISDKManager0;
                this.val$context = context0;
                super();
            }

            @Override
            public void run() {
                DJISDKManager dJISDKManager0 = DJISDKManager.access$500();
                synchronized(dJISDKManager0) {
                    CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKManager.access$100(DJISDKManager.this), new DJISDKInnerInitEvent(InitType.STARTED), 0);
                    DJIFlySafeDBLoader.getInstance(this.val$context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnDownloadListener() {
                        @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
                        public void onDownloadFailed(DJIError dJIError0) {
                        }

                        @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
                        public void onDownloadSuccess() {
                        }

                        @Override  // dji.internal.flysafe.DJIFlySafeDBLoader$OnDownloadListener
                        public void onDownloading(long v, long v1) {
                        }
                    });
                    return;
                }
            }
        }

    }

    private void registerProductAccessManager(Context context0) {
        Context context1 = context0.getApplicationContext();
        this.usbAccessoryAccessManager = new DJIProductAccessManager();
        IntentFilter intentFilter0 = new IntentFilter();
        intentFilter0.addAction("dji.sdk.REQUESTED");
        intentFilter0.addAction("dji.sdk.RELEASED");
        context1.registerReceiver(this.usbAccessoryAccessManager, intentFilter0);
    }

    public void setAnalyticsEventPrivacyPermission(boolean z) {
    }

    public void setCallbackRunInUIThread(boolean z) {
    }

    public void setDeviceInfoPrivacyPermission(boolean z) {
    }

    public void setSupportOnlyForBluetoothDevice(boolean z) {
    }

    public static boolean shouldAllowAccessToSDK() {
    }

    public boolean startConnectionToProduct() {
    }

    public void stopConnectionToProduct() {
    }

    final class dji.sdk.sdkmanager.DJISDKManager.1 implements Action1 {
        public void call(Boolean boolean0) {
        }

        @Override  // dji.thirdparty.rx.functions.Action1
        public void call(Object object0) {
        }
    }


    class dji.sdk.sdkmanager.DJISDKManager.3 implements OnRegistrationResultListener {
        dji.sdk.sdkmanager.DJISDKManager.3(DJISDKManager dJISDKManager0) {
        }

        @Override  // dji.internal.registration.RegistrationController$OnRegistrationResultListener
        public void onResult(DJIError dJIError0) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKManager.access$100(DJISDKManager.this), dJIError0);
            LogicEventBus.getInstance().post(new SDKRegistrationEvent(dJIError0));
        }
    }

}

