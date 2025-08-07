package com.google.android.vending.expansion.downloader;

import android.os.Messenger;

public interface IDownloaderClient {
    public static final int STATE_COMPLETED;
    public static final int STATE_CONNECTING;
    public static final int STATE_DOWNLOADING;
    public static final int STATE_FAILED;
    public static final int STATE_FAILED_CANCELED;
    public static final int STATE_FAILED_FETCHING_URL;
    public static final int STATE_FAILED_SDCARD_FULL;
    public static final int STATE_FAILED_UNLICENSED;
    public static final int STATE_FETCHING_URL;
    public static final int STATE_IDLE;
    public static final int STATE_PAUSED_BY_REQUEST;
    public static final int STATE_PAUSED_NEED_CELLULAR_PERMISSION;
    public static final int STATE_PAUSED_NEED_WIFI;
    public static final int STATE_PAUSED_NETWORK_SETUP_FAILURE;
    public static final int STATE_PAUSED_NETWORK_UNAVAILABLE;
    public static final int STATE_PAUSED_ROAMING;
    public static final int STATE_PAUSED_SDCARD_UNAVAILABLE;
    public static final int STATE_PAUSED_WIFI_DISABLED;
    public static final int STATE_PAUSED_WIFI_DISABLED_NEED_CELLULAR_PERMISSION;

    void onDownloadProgress(DownloadProgressInfo arg1);

    void onDownloadStateChanged(int arg1);

    void onServiceConnected(Messenger arg1);
}

