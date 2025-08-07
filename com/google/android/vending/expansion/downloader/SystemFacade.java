package com.google.android.vending.expansion.downloader;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;

class SystemFacade {
    private Context mContext;
    private NotificationManager mNotificationManager;

    public SystemFacade(Context context0) {
    }

    public void cancelAllNotifications() {
    }

    public void cancelNotification(long v) {
    }

    public long currentTimeMillis() {
    }

    public Integer getActiveNetworkType() {
    }

    public Long getMaxBytesOverMobile() {
        return (long)0x7FFFFFFFL;
    }

    public Long getRecommendedMaxBytesOverMobile() {
    }

    public boolean isNetworkRoaming() {
    }

    public void postNotification(long v, Notification notification0) {
        this.mNotificationManager.notify(((int)v), notification0);
    }

    public void sendBroadcast(Intent intent0) {
    }

    public void startThread(Thread thread0) {
    }

    public boolean userOwnsPackage(int v, String s) throws PackageManager.NameNotFoundException {
    }
}

