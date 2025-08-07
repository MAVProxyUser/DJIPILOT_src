package com.google.android.vending.expansion.downloader.impl;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Messenger;
import com.google.android.vending.expansion.downloader.DownloadProgressInfo;
import com.google.android.vending.expansion.downloader.DownloaderClientMarshaller;
import com.google.android.vending.expansion.downloader.IDownloaderClient;

public class DownloadNotification implements IDownloaderClient {
    public interface ICustomNotification {
        void setCurrentBytes(long arg1);

        void setIcon(int arg1);

        void setPendingIntent(PendingIntent arg1);

        void setTicker(CharSequence arg1);

        void setTimeRemaining(long arg1);

        void setTitle(CharSequence arg1);

        void setTotalBytes(long arg1);

        Notification updateNotification(Context arg1);
    }

    static final String LOGTAG;
    static final int NOTIFICATION_ID;
    private IDownloaderClient mClientProxy;
    private PendingIntent mContentIntent;
    private final Context mContext;
    private Notification mCurrentNotification;
    private String mCurrentText;
    private String mCurrentTitle;
    final ICustomNotification mCustomNotification;
    private CharSequence mLabel;
    private Notification mNotification;
    private final NotificationManager mNotificationManager;
    private DownloadProgressInfo mProgressInfo;
    private int mState;

    static {
    }

    DownloadNotification(Context context0, CharSequence charSequence0) {
    }

    public PendingIntent getClientIntent() {
        return this.mContentIntent;
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadProgress(DownloadProgressInfo downloadProgressInfo0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadStateChanged(int v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onServiceConnected(Messenger messenger0) {
    }

    public void resendState() {
    }

    public void setClientIntent(PendingIntent pendingIntent0) {
    }

    public void setMessenger(Messenger messenger0) {
        this.mClientProxy = DownloaderClientMarshaller.CreateProxy(messenger0);
        DownloadProgressInfo downloadProgressInfo0 = this.mProgressInfo;
        if(downloadProgressInfo0 != null) {
            this.mClientProxy.onDownloadProgress(downloadProgressInfo0);
        }
        int v = this.mState;
        if(v != -1) {
            this.mClientProxy.onDownloadStateChanged(v);
        }
    }
}

