package dji.sdk.sdkmanager;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import dji.common.DataUpgradeServerAdapter;
import dji.common.bus.LogicEventBus;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.fscore.jni.JNICommonCallbacks.JNIEnumCallback;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.DatabaseErrorJni;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.OnBasicDbJniListener;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper;
import dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper.OnPreciseDbJniListener;
import dji.internal.flysafe.DJIFlySafeDBLoader;
import dji.internal.geo.GeoDatabaseUpdateLogic.DatabaseUpdateLogicEvent;
import dji.internal.geo.GeoDatabaseUpdateLogic;
import dji.internal.geo.sync.SyncFileInformationItem;
import dji.internal.upgrade.DJIPolygonUpDataModel;
import dji.internal.upgrade.DJIUpDataModel;
import dji.log.DJILog;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.NetworkUtils;
import dji.sdk.flightcontroller.FlyZoneManager.BasicDatabaseUpgradeProgressUpdatedCallback;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.HttpHandler;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;

public class FlySafeSyncFileService {
    static class LazyHolder {
        private static final FlySafeSyncFileService INSTANCE;

        static {
        }

        static FlySafeSyncFileService access$200() {
        }
    }

    private static final int CHECK_ACCURATE_DB_UPDATE_RESULT;
    private static final int CHECK_BASIC_DATABASE_VERSION_FROM_SERVER;
    private static final int CHECK_PRECISE_DATABASE_VERSION_FROM_SERVER;
    private static final int DATABASE_1860_INVALID_SIGNATURE;
    private static final int DATABASE_1860_NEEDS_UPDATE;
    private static final int DATABASE_1860_NO_UPDATE;
    private static final int DATABASE_1860_WRONG_PARAMETERS;
    private static final String KEY_UG_APP_CIRCLE_DATA_SIZE;
    private String PATH;
    private static final int RETRY_TIMES;
    private static final int UPDATE_BASIC_DATABASE;
    private DJIUpDataModel basicDBDataModel;
    private Handler handler;
    private Handler.Callback handlerCallback;
    private HandlerThread handlerThread;
    private boolean isDownloadingBasicDatabaseFromServer;
    private boolean isDownloadingPreciseDatabaseFromServer;
    private Context mContext;
    private HttpHandler mDownloadHandler;
    private boolean mHaveReceivedData;
    private OnBasicDbJniListener onBasicDbJniListener;
    private OnPreciseDbJniListener onPreciseDbJniListener;
    private int retryUpdateBasicDatase;
    private int retryUpdatePreciseDatabase;
    private DataUpgradeServerAdapter upgradeServerAdapter;

    static void access$000(FlySafeSyncFileService flySafeSyncFileService0) {
        flySafeSyncFileService0.checkPreciseDatabaseFromServer();
    }

    static void access$100(FlySafeSyncFileService flySafeSyncFileService0, DJIPolygonUpDataModel dJIPolygonUpDataModel0) {
    }

    static boolean access$1002(FlySafeSyncFileService flySafeSyncFileService0, boolean z) {
    }

    static int access$400(FlySafeSyncFileService flySafeSyncFileService0) {
        return flySafeSyncFileService0.retryUpdateBasicDatase;
    }

    static int access$410(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static Handler access$500(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static int access$600(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static int access$602(FlySafeSyncFileService flySafeSyncFileService0, int v) {
    }

    static int access$610(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static DJIUpDataModel access$700(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static DJIUpDataModel access$702(FlySafeSyncFileService flySafeSyncFileService0, DJIUpDataModel dJIUpDataModel0) {
    }

    static boolean access$800(FlySafeSyncFileService flySafeSyncFileService0) {
    }

    static boolean access$802(FlySafeSyncFileService flySafeSyncFileService0, boolean z) {
        flySafeSyncFileService0.mHaveReceivedData = z;
        return z;
    }

    static boolean access$900(FlySafeSyncFileService flySafeSyncFileService0, File file0) {
    }

    private void checkAccurateDBUpdateResult(DJIPolygonUpDataModel dJIPolygonUpDataModel0) {
    }

    public void checkBasicDatabaseUpdateAvailable(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, boolean z) {

        class dji.sdk.sdkmanager.FlySafeSyncFileService.6 implements Callback {
            final CompletionCallbackWith val$callback;
            final boolean val$requestFromInterface;
            final String val$version;

            dji.sdk.sdkmanager.FlySafeSyncFileService.6(FlySafeSyncFileService flySafeSyncFileService0, boolean z, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0, String s) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    private void checkPreciseDatabaseFromServer() {
        if((NetworkUtils.isOnline()) && DJISDKManager.getInstance().getContext() != null) {
            if(this.isDownloadingPreciseDatabaseFromServer) {
                return;
            }
            if(DJIFlySafeDBLoader.getInstance(this.mContext).cZJ()) {
                return;
            }
            if((DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_have_loaded_1860_db", false)) && !true) {
                this.isDownloadingPreciseDatabaseFromServer = true;
                NFZLogUtil.LOGD("FlySafeSyncFileService checkPreciseDatabaseFromServer start");
                this.upgradeServerAdapter.getNewestAppDB("00.00.00.01", new AjaxCallBack("00.00.00.01") {
                    final String val$appVersion;

                    @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                    public void onFailure(Throwable throwable0, int v, String s) {
                    }

                    @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                    public void onLoading(long v, long v1) {
                    }

                    @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                    public void onStart(boolean z) {
                    }

                    @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                    public void onSuccess(Object object0) {
                    }

                    public void onSuccess(String s) {
                    }
                });
                return;
            }
            --this.retryUpdatePreciseDatabase;
            if(!this.handler.hasMessages(5)) {
                this.handler.sendEmptyMessageDelayed(5, 10000L);
            }
        }
    }

    public void destroy() {
    }

    public static FlySafeSyncFileService getInstance() {
    }

    public void init(Context context0) {

        class dji.sdk.sdkmanager.FlySafeSyncFileService.2 implements OnBasicDbJniListener {
            dji.sdk.sdkmanager.FlySafeSyncFileService.2(FlySafeSyncFileService flySafeSyncFileService0) {
            }

            @Override  // dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper$OnBasicDbJniListener
            public void onDbVersionChanged(String s) {
            }
        }


        class dji.sdk.sdkmanager.FlySafeSyncFileService.3 implements OnPreciseDbJniListener {
            dji.sdk.sdkmanager.FlySafeSyncFileService.3(FlySafeSyncFileService flySafeSyncFileService0) {
            }

            @Override  // dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper$OnPreciseDbJniListener
            public void onDbVersionChanged(String s) {
                DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlySafeSyncFileService.this.mContext, "key_have_loaded_1860_db", true);
            }
        }

    }

    public boolean needForceUpdate() {
    }

    private void startDBUpdateLogicAndListenToEvent() {
        GeoDatabaseUpdateLogic.getInstance().init();
        dji.sdk.sdkmanager.FlySafeSyncFileService.4 flySafeSyncFileService$40 = new Action1() {
            public void call(DatabaseUpdateLogicEvent geoDatabaseUpdateLogic$DatabaseUpdateLogicEvent0) {
                if(geoDatabaseUpdateLogic$DatabaseUpdateLogicEvent0.shouldUpdateBasicDB()) {
                    FlySafeSyncFileService.this.retryUpdateBasicDatase = 3;
                    if(!FlySafeSyncFileService.access$500(FlySafeSyncFileService.this).hasMessages(0)) {
                        FlySafeSyncFileService.access$500(FlySafeSyncFileService.this).sendEmptyMessage(0);
                    }
                }
                if(geoDatabaseUpdateLogic$DatabaseUpdateLogicEvent0.shouldUpdatePreciseDB()) {
                    FlySafeSyncFileService.access$602(FlySafeSyncFileService.this, 3);
                    if(!FlySafeSyncFileService.access$500(FlySafeSyncFileService.this).hasMessages(5)) {
                        FlySafeSyncFileService.access$500(FlySafeSyncFileService.this).sendEmptyMessage(5);
                    }
                }
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        LogicEventBus.getInstance().register(DatabaseUpdateLogicEvent.class).observeOn(Schedulers.computation()).subscribe(flySafeSyncFileService$40);
    }

    public void stopUpdateBasicDb(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void syncAccurateDBFile(SyncFileInformationItem syncFileInformationItem0) {

        class dji.sdk.sdkmanager.FlySafeSyncFileService.8 extends AjaxCallBack {
            dji.sdk.sdkmanager.FlySafeSyncFileService.8() {
                FlySafeSyncFileService.this = flySafeSyncFileService0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {

                class dji.sdk.sdkmanager.FlySafeSyncFileService.8.1 implements JNIEnumCallback {
                    dji.sdk.sdkmanager.FlySafeSyncFileService.8.1(dji.sdk.sdkmanager.FlySafeSyncFileService.8 flySafeSyncFileService$80) {
                    }

                    @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
                    public void onFailure(DatabaseErrorJni jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0) {
                    }

                    @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean unzipNVerifyFile(File file0) {
    }

    public void updateBasicDb(CompletionCallback commonCallbacks$CompletionCallback0, BasicDatabaseUpgradeProgressUpdatedCallback flyZoneManager$BasicDatabaseUpgradeProgressUpdatedCallback0, boolean z) {

        class dji.sdk.sdkmanager.FlySafeSyncFileService.5 extends AjaxCallBack {
            final CompletionCallback val$callback;
            final boolean val$requestFromInterface;
            final BasicDatabaseUpgradeProgressUpdatedCallback val$updateCallback;

            dji.sdk.sdkmanager.FlySafeSyncFileService.5(CompletionCallback commonCallbacks$CompletionCallback0, BasicDatabaseUpgradeProgressUpdatedCallback flyZoneManager$BasicDatabaseUpgradeProgressUpdatedCallback0, boolean z) {
                FlySafeSyncFileService.this = flySafeSyncFileService0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                this.val$updateCallback = flyZoneManager$BasicDatabaseUpgradeProgressUpdatedCallback0;
                this.val$requestFromInterface = z;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    commonCallbacks$CompletionCallback0.onResult(null);
                }
            }

            public void onSuccess(File file0) {
                FlySafeSyncFileService.access$700(FlySafeSyncFileService.this).savePath = file0.getAbsolutePath();
                if(FlySafeSyncFileService.access$900(FlySafeSyncFileService.this, file0)) {
                    FlySafeSyncFileService.access$700(FlySafeSyncFileService.this).isDownloaded = true;
                    DJILog.d("DatabaseUpdate", "download basic db verified signature successful", new Object[0]);
                    if((DJIUpDataModel.isForceUpdateNeeded(FlySafeSyncFileService.access$700(FlySafeSyncFileService.this))) || (this.val$requestFromInterface)) {
                        DJILog.d("DatabaseUpdate", "Basic database need force update", new Object[0]);
                        JNIFSBasicDbUpgradeHelper.replaceBasicDatabaseFile(FlySafeSyncFileService.access$700(FlySafeSyncFileService.this).savePath, new JNIEnumCallback() {
                            {
                                dji.sdk.sdkmanager.FlySafeSyncFileService.5.this = flySafeSyncFileService$50;
                                super();
                            }

                            @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
                            public void onFailure(DatabaseErrorJni jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0) {
                            }

                            @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
                            public void onSuccess() {
                            }
                        });
                    }
                }
                else {
                    FlySafeSyncFileService.access$700(FlySafeSyncFileService.this).isDownloaded = false;
                    DJILog.d("DatabaseUpdate", "download basic db verified signature failed", new Object[0]);
                }
                FlySafeSyncFileService.access$1002(FlySafeSyncFileService.this, false);
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.sdk.sdkmanager.FlySafeSyncFileService.1 implements Handler.Callback {
        dji.sdk.sdkmanager.FlySafeSyncFileService.1() {
            FlySafeSyncFileService.this = flySafeSyncFileService0;
            super();
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

