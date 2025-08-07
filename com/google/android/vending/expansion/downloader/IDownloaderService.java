package com.google.android.vending.expansion.downloader;

import android.os.Messenger;

public interface IDownloaderService {
    public static final int FLAGS_DOWNLOAD_OVER_CELLULAR;

    void onClientUpdated(Messenger arg1);

    void requestAbortDownload();

    void requestContinueDownload();

    void requestDownloadStatus();

    void requestPauseDownload();

    void setDownloadFlags(int arg1);
}

