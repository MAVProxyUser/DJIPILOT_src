package com.google.android.vending.expansion.downloader.impl;

import android.app.Notification.Builder;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.vending.expansion.downloader.Helpers;
import dji.assets.R.string;

public class V14CustomNotification implements ICustomNotification {
    long mCurrentKB;
    int mIcon;
    PendingIntent mPendingIntent;
    CharSequence mTicker;
    long mTimeRemaining;
    CharSequence mTitle;
    long mTotalKB;

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setCurrentBytes(long v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setIcon(int v) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setPendingIntent(PendingIntent pendingIntent0) {
    }

    void setProgress(Notification.Builder notification$Builder0) {
    }

    @Override  // com.google.android.vending.expansion.downloader.impl.DownloadNotification$ICustomNotification
    public void setTicker(CharSequence charSequence0) {
        this.mTicker = charSequence0;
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
        Notification.Builder notification$Builder0 = new Notification.Builder(context0);
        notification$Builder0.setContentTitle(this.mTitle);
        long v = this.mTotalKB;
        if(v > 0L) {
            long v1 = this.mCurrentKB;
            if(-1L == v1) {
                notification$Builder0.setProgress(0, 0, true);
            }
            else {
                notification$Builder0.setProgress(((int)(v >> 8)), ((int)(v1 >> 8)), false);
            }
        }
        else {
            notification$Builder0.setProgress(0, 0, true);
        }
        notification$Builder0.setContentText(Helpers.getDownloadProgressString(this.mCurrentKB, this.mTotalKB));
        Object[] arr_object = {Helpers.getTimeRemaining(this.mTimeRemaining)};
        notification$Builder0.setContentInfo(context0.getString(string.ds_connecting, arr_object));
        int v2 = this.mIcon;
        if(v2 == 0) {
            notification$Builder0.setSmallIcon(0x1080081);
        }
        else {
            notification$Builder0.setSmallIcon(v2);
        }
        notification$Builder0.setOngoing(true);
        notification$Builder0.setTicker(this.mTicker);
        notification$Builder0.setContentIntent(this.mPendingIntent);
        notification$Builder0.setOnlyAlertOnce(true);
        return notification$Builder0.getNotification();
    }
}

