package com.google.android.vending.expansion.downloader.impl;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;

public class V3CustomNotification implements ICustomNotification {
    long mCurrentBytes;
    int mIcon;
    Notification mNotification;
    PendingIntent mPendingIntent;
    CharSequence mTicker;
    long mTimeRemaining;
    CharSequence mTitle;
    long mTotalBytes;

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setCurrentBytes(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setIcon(int v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setPendingIntent(PendingIntent pendingIntent0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setTicker(CharSequence charSequence0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setTimeRemaining(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setTotalBytes(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public Notification updateNotification(Context context0) {
    }
}

