package dji.upgrade.internal.component;

import android.content.Context;
import android.text.TextUtils;
import dji.common.DataUpgradeServerAdapter;
import dji.common.error.DJIDataUpgradeError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.fscore.jni.JNICommonCallbacks.JNIEnumCallback;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper.DatabaseErrorJni;
import dji.fscore.jni.db.JNIFSPreciseDbUpgradeHelper;
import dji.internal.upgrade.DJIPolygonUpDataModel;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.midware.sdk.AES;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.NetworkUtils;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.afinal.http.AjaxCallBack;
import dji.thirdparty.afinal.http.HttpHandler;
import dji.upgrade.component.database.DataUgCompatUtil;
import dji.upgrade.component.database.DatabaseUpgradeComponent;
import dji.upgrade.component.database.UpgradeDatabaseListener;
import dji.upgrade.component.database.model.DatabaseDownloadingProcessState;
import dji.upgrade.component.database.model.DatabaseType;
import dji.upgrade.component.database.model.DatabaseUpgradeCheckState;
import dji.upgrade.component.database.model.DatabaseUpgradeCheckStateModel;
import dji.upgrade.component.database.model.DatabaseUpgradeInformation;
import dji.upgrade.component.database.model.DatabaseUpgradingProcessState;
import dji.upgrade.internal.csdk.upgradeadapter.UpgradeLogicAdapter;
import dji.upgrade.internal.csdk.upgradeadapter.model.NativeObjects.UpgradeComponentProductType;
import dji.upgrade.internal.csdk.upgradeadapter.model.UpgradeProcessInformation;
import dji.upgrade.internal.model.DatabaseUpgradeCheckStateModelImpl;
import dji.upgrade.internal.model.DatabaseUpgradeInformationImpl;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DatabaseUpgradeComponentImpl implements DatabaseUpgradeComponent {
    static class RemoteDbInfo {
        private String ndA;
        private String ndB;
        private String ndC;
        private String ndD;
        private String ndE;

        private RemoteDbInfo(String s, String s1, String s2, String s3) {
            this.ndA = "";
            this.ndB = "";
            this.ndC = "";
            this.ndD = "";
            this.ndE = "";
            this.ndA = s;
            this.ndB = s1;
            this.ndC = s2;
            this.ndD = "app_" + s3;
            this.ndE = "remote_" + s + s3;
        }

        RemoteDbInfo(String s, String s1, String s2, String s3, dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.1 databaseUpgradeComponentImpl$10) {
            this(s, s1, s2, s3);
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
        }
    }

    private Context context;
    private String iUB;
    private HttpHandler mDownloadHandler;
    private List ndq;
    private UpgradeLogicAdapter ndr;
    private AtomicBoolean nds;
    private AtomicBoolean ndt;
    private String ndu;
    private DJIPolygonUpDataModel ndv;
    private DatabaseUpgradeCheckStateModelImpl ndw;
    private DataUpgradeServerAdapter upgradeServerAdapter;

    private boolean Cf(String s) {
    }

    private boolean Cg(String s) {
    }

    private void Kkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
        DatabaseUpgradeCheckState databaseUpgradeCheckState0;
        String s;
        synchronized(this) {
            if(this.ndt.get()) {
                CallbackUtils.onResult(commonCallbacks$CompletionCallback0, DJIError.COMMON_SYSTEM_BUSY);
                return;
            }
            goto label_5;
        }
        return;
        try {
        label_5:
            this.ndt.set(true);
            if(TextUtils.isEmpty(this.iUB)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckState.UNKNOWN, DatabaseUpgradeCheckState.UNKNOWN, null, null);
                this.ndt.set(false);
                CallbackUtils.onResult(commonCallbacks$CompletionCallback0, DJIError.COMMON_DISCONNECTED);
                return;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return;
        try {
        label_12:
            s = JNIFSPreciseDbUpgradeHelper.getInstance().getDbVersion();
            if(!this.Cf(s)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckState.CHECKING, DatabaseUpgradeCheckState.CHECKING, null, null);
                CallbackUtils.onResult(commonCallbacks$CompletionCallback0, DJIError.COMMON_SYSTEM_BUSY);
                return;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return;
        try {
        label_18:
            if(!NetworkUtils.isOnline()) {
                int v = this.iUB.compareTo(s);
                if(v < 0) {
                    databaseUpgradeCheckState0 = DatabaseUpgradeCheckState.APP_GREATER_THAN_AIRCRAFT;
                }
                else {
                    databaseUpgradeCheckState0 = v <= 0 ? DatabaseUpgradeCheckState.APP_EQUAL_TO_AIRCRAFT : DatabaseUpgradeCheckState.APP_LESS_THAN_AIRCRAFT;
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(databaseUpgradeCheckState0, databaseUpgradeCheckState0, s, this.iUB);
                this.ndt.set(false);
                CallbackUtils.onResult(commonCallbacks$CompletionCallback0, DJIError.NO_NETWORK);
                return;
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return;
        try {
        label_29:
            this.upgradeServerAdapter.getNewestAppDB(this.iUB, new AjaxCallBack(commonCallbacks$CompletionCallback0, s) {
                final DatabaseUpgradeComponentImpl ndx;
                final String ndz;
                final CompletionCallback val$callback;

                {
                    DatabaseUpgradeComponentImpl.this = databaseUpgradeComponentImpl0;
                    this.val$callback = commonCallbacks$CompletionCallback0;
                    this.ndz = s;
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

                @Override  // dji.thirdparty.afinal.http.AjaxCallBack
                public void onSuccess(Object object0) {
                }

                public void onSuccess(String s) {
                }
            });
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.4 implements JNIEnumCallback {
            final DatabaseUpgradeComponentImpl ndx;
            final CompletionCallback val$callback;

            dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.4(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
            public void onFailure(DatabaseErrorJni jNIFSBasicDbUpgradeHelper$DatabaseErrorJni0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNIEnumCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.3 extends AjaxCallBack {
            final DatabaseUpgradeComponentImpl ndx;
            final RemoteDbInfo ndy;

            dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.3(RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
                DatabaseUpgradeComponentImpl.this = databaseUpgradeComponentImpl0;
                this.ndy = databaseUpgradeComponentImpl$RemoteDbInfo0;
                super();
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                DatabaseUpgradeComponentImpl.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeError.COMMON_ERROR, DatabaseDownloadingProcessState.DOWNLOAD_FAILED, DatabaseType.APP, (DatabaseUpgradeComponentImpl.this.ndv == null ? "null" : DatabaseUpgradeComponentImpl.this.ndv.version), 0.0f);
                DatabaseUpgradeComponentImpl.this.nds.set(false);
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
                DatabaseUpgradeComponentImpl.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeError.NO_ERROR, DatabaseDownloadingProcessState.INITIALIZATING, DatabaseType.APP, (DatabaseUpgradeComponentImpl.this.ndv == null ? "null" : DatabaseUpgradeComponentImpl.this.ndv.version), 0.0f);
            }

            public void onSuccess(File file0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Kkkkkkkkkkkkkkkkkkkk(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.2 extends AjaxCallBack {
            final DatabaseUpgradeComponentImpl ndx;
            final RemoteDbInfo ndy;

            dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.2(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, RemoteDbInfo databaseUpgradeComponentImpl$RemoteDbInfo0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
                this.ndx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeError.COMMON_ERROR, DatabaseDownloadingProcessState.DOWNLOAD_FAILED, DatabaseType.REMOTE, (this.ndx.ndv == null ? "null" : this.ndx.ndv.version), 0.0f);
                this.ndx.nds.set(false);
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            public void onSuccess(File file0) {
                String s = file0.getAbsolutePath();
                if(!DataUgCompatUtil.cOD()) {
                    s = DatabaseUpgradeComponentImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ndx).getFilesDir().getAbsolutePath() + file0.getName();
                    AES.Kkkkkkkkk("kZrqmHAtYm24PedTfcxJpPm1MpcUwg3X", file0.getAbsolutePath(), s);
                }
                DjiSharedPreferencesManager.Wwwwwwww(DatabaseUpgradeComponentImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ndx), this.ndy.ndE, s);
                this.ndx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataUpgradeError.NO_ERROR, DatabaseDownloadingProcessState.DOWNLOAD_SUCCESS, DatabaseType.REMOTE, (this.ndx.ndv == null ? "null" : this.ndx.ndv.version), 1.0f);
                this.ndx.nds.set(false);
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
                this.onSuccess(((File)object0));
            }
        }

    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Wwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.6 implements CompletionCallback {
            final DatabaseUpgradeComponentImpl ndx;
            final CompletionCallbackWith val$callback;

            dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.6(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 == null) {
                    CallbackUtils.onSuccess(this.val$callback, DatabaseUpgradeComponentImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ndx) + "_" + this.ndx.ndv.version);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0) {
        return databaseUpgradeComponentImpl0.iUB;
    }

    static DatabaseUpgradeCheckStateModelImpl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeProcessInformation upgradeProcessInformation0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, String s) {
        databaseUpgradeComponentImpl0.ndu = s;
        return s;
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeDatabaseListener upgradeDatabaseListener0) {
    }

    static DJIPolygonUpDataModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, DJIPolygonUpDataModel dJIPolygonUpDataModel0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, String s, DatabaseUpgradingProcessState databaseUpgradingProcessState0, DJIError dJIError0, DatabaseType databaseType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0, DatabaseDownloadingProcessState databaseDownloadingProcessState0, DatabaseType databaseType0, String s, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeCheckState databaseUpgradeCheckState0, DatabaseUpgradeCheckState databaseUpgradeCheckState1, String s, String s1) {
        synchronized(this) {
            this.ndw.ngD = databaseUpgradeCheckState0;
            this.ndw.ngE = databaseUpgradeCheckState1;
            this.ndw.ngF = s;
            this.ndw.ngG = s1;
            for(Object object0: this.ndq) {
                ((UpgradeDatabaseListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ndw);
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, float f, String s, DatabaseUpgradingProcessState databaseUpgradingProcessState0, DJIError dJIError0, DatabaseType databaseType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0, DatabaseUpgradeCheckState databaseUpgradeCheckState0, DatabaseUpgradeCheckState databaseUpgradeCheckState1, String s, String s1) {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeDatabaseListener upgradeDatabaseListener0) {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UpgradeComponentProductType nativeObjects$UpgradeComponentProductType0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void destroy() {
    }

    private RemoteDbInfo eeR() {
        DJIPolygonUpDataModel dJIPolygonUpDataModel0 = this.ndv;
        if(dJIPolygonUpDataModel0 == null) {
            return null;
        }
        if(TextUtils.isEmpty(dJIPolygonUpDataModel0.version)) {
            return null;
        }
        if(DataUgCompatUtil.cOE()) {
            return new RemoteDbInfo("eg_", this.ndv.enc_app_data_url, this.ndv.eg_data_url, this.ndv.version, null);
        }
        if(DataUgCompatUtil.cOF()) {
            return new RemoteDbInfo("eg_2_", this.ndv.enc_app_data_url, this.ndv.eg_2_data_url, this.ndv.version, null);
        }
        return DataUgCompatUtil.edZ() ? new RemoteDbInfo("ecc_", this.ndv.enc_app_data_url, this.ndv.ecc_data_url, this.ndv.version, null) : new RemoteDbInfo("", this.ndv.enc_app_data_url, this.ndv.enc_onboard_data_url, this.ndv.version, null);
    }

    private String eeS() {
    }

    private String eeT() {
    }

    private boolean eeU() {
    }

    private boolean eeV() {
    }

    private UpgradeComponentProductType eea() {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public void eeb() {
        this.ndq.clear();
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public DatabaseUpgradeCheckStateModel eec() {
    }

    @Override  // dji.upgrade.component.database.DatabaseUpgradeComponent
    public DatabaseUpgradeInformation eed() {
        DatabaseUpgradeInformation databaseUpgradeInformation0 = new DatabaseUpgradeInformationImpl();
        databaseUpgradeInformation0.ngF = JNIFSPreciseDbUpgradeHelper.getInstance().getDbVersion();
        databaseUpgradeInformation0.ngG = this.iUB;
        return databaseUpgradeInformation0;
    }

    public void init(Context context0) {

        class dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.1 implements DJIParamAccessListener {
            final DatabaseUpgradeComponentImpl ndx;

            dji.upgrade.internal.component.DatabaseUpgradeComponentImpl.1(DatabaseUpgradeComponentImpl databaseUpgradeComponentImpl0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public static void lambda$MduevS_4Pm0-pefQ6yQWDq2YG20(CompletionCallback commonCallbacks$CompletionCallback0, DJIError dJIError0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
        if(dJINetWorkReceiver$DJINetWorkStatusEvent0 == DJINetWorkStatusEvent.CONNECT_OK || dJINetWorkReceiver$DJINetWorkStatusEvent0 == DJINetWorkStatusEvent.CONNECT_LOSE) {
            this.Kkkkkkkkkkkkk(null);
        }
    }

    public void onEvent3BackgroundThread(DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0) {
    }
}

