package com.google.android.vending.expansion.downloader.impl;

import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;
import com.google.android.vending.expansion.downloader.Helpers;
import com.google.android.vending.expansion.downloader.IDownloaderService;
import com.google.android.vending.expansion.downloader.IStub;
import com.google.android.vending.licensing.APKExpansionPolicy;
import com.google.android.vending.licensing.LicenseCheckerCallback;

public abstract class DownloaderService extends CustomIntentService implements IDownloaderService {
    public static class GenerateSaveFileError extends Exception {
        String mMessage;
        int mStatus;
        private static final long serialVersionUID;

        public GenerateSaveFileError(int v, String s) {
        }
    }

    class InnerBroadcastReceiver extends BroadcastReceiver {
        final Service mService;

        InnerBroadcastReceiver(DownloaderService downloaderService0, Service service0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }
    }

    class LVLRunnable implements Runnable {
        final Context mContext;

        LVLRunnable(DownloaderService downloaderService0, Context context0, PendingIntent pendingIntent0) {
        }

        @Override
        public void run() {

            class com.google.android.vending.expansion.downloader.impl.DownloaderService.LVLRunnable.1 implements LicenseCheckerCallback {
                final APKExpansionPolicy val$aep;

                com.google.android.vending.expansion.downloader.impl.DownloaderService.LVLRunnable.1(LVLRunnable downloaderService$LVLRunnable0, APKExpansionPolicy aPKExpansionPolicy0) {
                }

                @Override  // com.google.android.vending.licensing.LicenseCheckerCallback
                public void allow(int v) {
                    int v3;
                    int v2;
                    DownloadsDB downloadsDB0;
                    try {
                        int v1 = this.val$aep.getExpansionURLCount();
                        downloadsDB0 = DownloadsDB.getDB(LVLRunnable.this.mContext);
                        if(v1 == 0) {
                            goto label_34;
                        }
                        else {
                            v2 = 0;
                            v3 = 0;
                            while(true) {
                            label_5:
                                if(v2 >= v1) {
                                    break;
                                }
                                String s = this.val$aep.getExpansionFileName(v2);
                                if(s != null) {
                                    DownloadInfo downloadInfo0 = new DownloadInfo(v2, s, "com.dji.industry.pilot");
                                    long v4 = this.val$aep.getExpansionFileSize(v2);
                                    if(DownloaderService.this.handleFileUpdated(downloadsDB0, v2, s, v4)) {
                                        downloadInfo0.resetDownload();
                                        downloadInfo0.mUri = this.val$aep.getExpansionURL(v2);
                                        downloadInfo0.mTotalBytes = v4;
                                        downloadInfo0.mStatus = -1;
                                        downloadsDB0.updateDownload(downloadInfo0);
                                        v3 = -1;
                                        ++v2;
                                        goto label_5;
                                    }
                                    else {
                                        DownloadInfo downloadInfo1 = downloadsDB0.getDownloadInfoByFileName(downloadInfo0.mFileName);
                                        if(downloadInfo1 == null) {
                                            Log.d("LVLDL", "file " + downloadInfo0.mFileName + " found. Not downloading.");
                                            downloadInfo0.mStatus = 200;
                                            downloadInfo0.mTotalBytes = v4;
                                            downloadInfo0.mCurrentBytes = v4;
                                            downloadInfo0.mUri = this.val$aep.getExpansionURL(v2);
                                            downloadsDB0.updateDownload(downloadInfo0);
                                            ++v2;
                                            goto label_5;
                                        }
                                        if(downloadInfo1.mStatus == 200) {
                                            ++v2;
                                            goto label_5;
                                        }
                                        downloadInfo1.mUri = this.val$aep.getExpansionURL(v2);
                                        downloadsDB0.updateDownload(downloadInfo1);
                                        v3 = -1;
                                    }
                                }
                                ++v2;
                            }
                        }
                        goto label_35;
                    }
                    catch(Throwable throwable0) {
                        DownloaderService.access$100(false);
                        throw throwable0;
                    }
                    ++v2;
                    goto label_5;
                label_34:
                    v3 = 0;
                    try {
                    label_35:
                        downloadsDB0.updateMetadata(LVLRunnable.this.mContext.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0).versionCode, v3);
                        Class class0 = DownloaderService.this.getClass();
                        switch(DownloaderService.startDownloadServiceIfRequired(LVLRunnable.this.mContext, DownloaderService.access$000(DownloaderService.this), class0)) {
                            case 0: {
                                DownloaderService.access$200(DownloaderService.this).onDownloadStateChanged(5);
                                DownloaderService.access$100(false);
                                return;
                            }
                            case 1: {
                                goto label_42;
                            }
                        }
                    }
                    catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                        goto label_46;
                    }
                    catch(Throwable throwable0) {
                        DownloaderService.access$100(false);
                        throw throwable0;
                    }
                    DownloaderService.access$100(false);
                    return;
                    try {
                    label_42:
                        Log.e("LVLDL", "In LVL checking loop!");
                        DownloaderService.access$200(DownloaderService.this).onDownloadStateChanged(15);
                        throw new RuntimeException("Error with LVL checking and database integrity");
                    }
                    catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    }
                    catch(Throwable throwable0) {
                        DownloaderService.access$100(false);
                        throw throwable0;
                    }
                    try {
                    label_46:
                        packageManager$NameNotFoundException0.printStackTrace();
                        throw new RuntimeException("Error with getting information from package name");
                    }
                    catch(Throwable throwable0) {
                    }
                    DownloaderService.access$100(false);
                    throw throwable0;
                }

                @Override  // com.google.android.vending.licensing.LicenseCheckerCallback
                public void applicationError(int v) {
                }

                @Override  // com.google.android.vending.licensing.LicenseCheckerCallback
                public void dontAllow(int v) {
                }
            }

        }
    }

    public static final String ACTION_DOWNLOADS_CHANGED;
    public static final String ACTION_DOWNLOAD_COMPLETE;
    public static final String ACTION_DOWNLOAD_STATUS;
    public static final int CONTROL_PAUSED;
    public static final int CONTROL_RUN;
    public static final int DOWNLOAD_REQUIRED;
    public static final String EXTRA_FILE_NAME;
    public static final String EXTRA_IS_WIFI_REQUIRED;
    public static final String EXTRA_MESSAGE_HANDLER;
    public static final String EXTRA_PACKAGE_NAME;
    public static final String EXTRA_PENDING_INTENT;
    public static final String EXTRA_STATUS_CURRENT_FILE_SIZE;
    public static final String EXTRA_STATUS_CURRENT_PROGRESS;
    public static final String EXTRA_STATUS_STATE;
    public static final String EXTRA_STATUS_TOTAL_PROGRESS;
    public static final String EXTRA_STATUS_TOTAL_SIZE;
    private static final String LOG_TAG;
    public static final int LVL_CHECK_REQUIRED;
    public static final int NETWORK_CANNOT_USE_ROAMING;
    public static final int NETWORK_MOBILE;
    public static final int NETWORK_NO_CONNECTION;
    public static final int NETWORK_OK;
    public static final int NETWORK_RECOMMENDED_UNUSABLE_DUE_TO_SIZE;
    public static final int NETWORK_TYPE_DISALLOWED_BY_REQUESTOR;
    public static final int NETWORK_UNUSABLE_DUE_TO_SIZE;
    public static final int NETWORK_WIFI;
    public static final int NO_DOWNLOAD_REQUIRED;
    private static final float SMOOTHING_FACTOR;
    public static final int STATUS_CANCELED;
    public static final int STATUS_CANNOT_RESUME;
    public static final int STATUS_DEVICE_NOT_FOUND_ERROR;
    public static final int STATUS_FILE_ALREADY_EXISTS_ERROR;
    public static final int STATUS_FILE_DELIVERED_INCORRECTLY;
    public static final int STATUS_FILE_ERROR;
    public static final int STATUS_FORBIDDEN;
    public static final int STATUS_HTTP_DATA_ERROR;
    public static final int STATUS_HTTP_EXCEPTION;
    public static final int STATUS_INSUFFICIENT_SPACE_ERROR;
    public static final int STATUS_PAUSED_BY_APP;
    public static final int STATUS_PENDING;
    public static final int STATUS_QUEUED_FOR_WIFI;
    public static final int STATUS_QUEUED_FOR_WIFI_OR_CELLULAR_PERMISSION;
    public static final int STATUS_RUNNING;
    public static final int STATUS_SUCCESS;
    public static final int STATUS_TOO_MANY_REDIRECTS;
    public static final int STATUS_UNHANDLED_HTTP_CODE;
    public static final int STATUS_UNHANDLED_REDIRECT;
    public static final int STATUS_UNKNOWN_ERROR;
    public static final int STATUS_WAITING_FOR_NETWORK;
    public static final int STATUS_WAITING_TO_RETRY;
    private static final String TEMP_EXT;
    public static final int VISIBILITY_HIDDEN;
    public static final int VISIBILITY_VISIBLE;
    public static final int VISIBILITY_VISIBLE_NOTIFY_COMPLETED;
    private PendingIntent mAlarmIntent;
    float mAverageDownloadSpeed;
    long mBytesAtSample;
    long mBytesSoFar;
    private Messenger mClientMessenger;
    private BroadcastReceiver mConnReceiver;
    private ConnectivityManager mConnectivityManager;
    private int mControl;
    int mFileCount;
    private boolean mIsAtLeast3G;
    private boolean mIsAtLeast4G;
    private boolean mIsCellularConnection;
    private boolean mIsConnected;
    private boolean mIsFailover;
    private boolean mIsRoaming;
    long mMillisecondsAtSample;
    private DownloadNotification mNotification;
    private PackageInfo mPackageInfo;
    private PendingIntent mPendingIntent;
    private final Messenger mServiceMessenger;
    private final IStub mServiceStub;
    private boolean mStateChanged;
    private int mStatus;
    long mTotalLength;
    private WifiManager mWifiManager;
    private static boolean sIsRunning;

    static PendingIntent access$000(DownloaderService downloaderService0) {
    }

    static PendingIntent access$002(DownloaderService downloaderService0, PendingIntent pendingIntent0) {
    }

    static void access$100(boolean z) {
    }

    static DownloadNotification access$200(DownloaderService downloaderService0) {
    }

    static boolean access$300(DownloaderService downloaderService0) {
    }

    static boolean access$400() {
    }

    private void cancelAlarms() {
    }

    public String generateSaveFile(String s, long v) throws GenerateSaveFileError {
    }

    public String generateTempSaveFileName(String s) {
    }

    public abstract String getAlarmReceiverClassName();

    public int getControl() {
    }

    public String getLogMessageForNetworkError(int v) {
        switch(v) {
            case 2: {
                return "no network connection available";
            }
            case 3: {
                return "download size exceeds limit for mobile network";
            }
            case 4: {
                return "download size exceeds recommended limit for mobile network";
            }
            case 5: {
                return "download cannot use the current network connection because it is roaming";
            }
            case 6: {
                return "download was requested to not use the current network type";
            }
            default: {
                return "unknown error with network connectivity";
            }
        }
    }

    public int getNetworkAvailabilityState(DownloadsDB downloadsDB0) {
    }

    public abstract String getPublicKey();

    public abstract byte[] getSALT();

    public int getStatus() {
    }

    public boolean handleFileUpdated(DownloadsDB downloadsDB0, int v, String s, long v1) {
    }

    private static boolean isLVLCheckRequired(DownloadsDB downloadsDB0, PackageInfo packageInfo0) {
    }

    private static boolean isServiceRunning() {
    }

    public static boolean isStatusClientError(int v) {
    }

    public static boolean isStatusCompleted(int v) {
    }

    public static boolean isStatusError(int v) {
    }

    public static boolean isStatusInformational(int v) {
        return v >= 100 && v < 200;
    }

    public static boolean isStatusServerError(int v) {
    }

    public static boolean isStatusSuccess(int v) {
    }

    public boolean isWiFi() {
    }

    public void notifyUpdateBytes(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.CustomIntentService
    public IBinder onBind(Intent intent0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void onClientUpdated(Messenger messenger0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.CustomIntentService
    public void onCreate() {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.CustomIntentService
    public void onDestroy() {
        BroadcastReceiver broadcastReceiver0 = this.mConnReceiver;
        if(broadcastReceiver0 != null) {
            this.unregisterReceiver(broadcastReceiver0);
            this.mConnReceiver = null;
        }
        this.mServiceStub.disconnect(this);
        super.onDestroy();
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.CustomIntentService
    protected void onHandleIntent(Intent intent0) {
    }

    void pollNetworkState() {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void requestAbortDownload() {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void requestContinueDownload() {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void requestDownloadStatus() {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void requestPauseDownload() {
    }

    private void scheduleAlarm(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
    public void setDownloadFlags(int v) {
    }

    private static void setServiceRunning(boolean z) {
        __monitor_enter(DownloaderService.class);
        DownloaderService.sIsRunning = z;
        __monitor_exit(DownloaderService.class);
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.CustomIntentService
    protected boolean shouldStop() {
    }

    public static int startDownloadServiceIfRequired(Context context0, PendingIntent pendingIntent0, Class class0) throws PackageManager.NameNotFoundException {
    }

    public static int startDownloadServiceIfRequired(Context context0, PendingIntent pendingIntent0, String s, String s1) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo0 = context0.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0);
        DownloadsDB downloadsDB0 = DownloadsDB.getDB(context0);
        int v1 = DownloaderService.isLVLCheckRequired(downloadsDB0, packageInfo0);
        if(downloadsDB0.mStatus == 0) {
            DownloadInfo[] arr_downloadInfo = downloadsDB0.getDownloads();
            if(arr_downloadInfo != null) {
                for(int v = 0; v < arr_downloadInfo.length; ++v) {
                    DownloadInfo downloadInfo0 = arr_downloadInfo[v];
                    if(!Helpers.doesFileExist(context0, downloadInfo0.mFileName, downloadInfo0.mTotalBytes, true)) {
                        downloadsDB0.updateStatus(-1);
                        v1 = 2;
                        break;
                    }
                }
            }
        }
        else {
            v1 = 2;
        }
        switch(v1) {
            case 1: 
            case 2: {
                Intent intent0 = new Intent();
                intent0.setClassName(s, s1);
                intent0.putExtra("EPI", pendingIntent0);
                context0.startService(intent0);
                return v1;
            }
            default: {
                return v1;
            }
        }
    }

    public static int startDownloadServiceIfRequired(Context context0, Intent intent0, Class class0) throws PackageManager.NameNotFoundException {
        return DownloaderService.startDownloadServiceIfRequired(context0, ((PendingIntent)intent0.getParcelableExtra("EPI")), class0);
    }

    public void updateLVL(Context context0) {
    }

    private void updateNetworkState(NetworkInfo networkInfo0) {
    }

    private void updateNetworkType(int v, int v1) {
    }
}

