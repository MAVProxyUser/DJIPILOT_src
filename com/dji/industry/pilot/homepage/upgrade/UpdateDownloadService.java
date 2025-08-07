package com.dji.industry.pilot.homepage.upgrade;

import android.app.DownloadManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;

public class UpdateDownloadService extends Service {
    private static final String MIME_TYPE;
    public static final String eMa;
    public static final String eMb;
    private DownloadManager eMc;
    private long eMd;
    private String mFileName;
    private BroadcastReceiver receiver;

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateDownloadService updateDownloadService0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdateDownloadService updateDownloadService0) {
    }

    private boolean aUA() {
    }

    private void iY(String s) {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
    }

    @Override  // android.app.Service
    public void onCreate() {
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
        if(intent0 != null) {
            this.mFileName = intent0.getStringExtra("download_name");
        }
        this.receiver = new BroadcastReceiver() {
            final UpdateDownloadService eMe;

            @Override  // android.content.BroadcastReceiver
            public void onReceive(Context context0, Intent intent0) {
            }
        };
        this.registerReceiver(this.receiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        if(intent0 != null) {
            this.iY(intent0.getStringExtra("download_url"));
        }
        return 3;
    }
}

