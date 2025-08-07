package com.google.android.vending.expansion.downloader;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

public class DownloaderClientMarshaller {
    static class Proxy implements IDownloaderClient {
        private Messenger mServiceMessenger;

        public Proxy(Messenger messenger0) {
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

        private void send(int v, Bundle bundle0) {
            Message message0 = Message.obtain(null, v);
            message0.setData(bundle0);
            try {
                this.mServiceMessenger.send(message0);
            }
            catch(RemoteException remoteException0) {
                remoteException0.printStackTrace();
            }
        }
    }

    static class Stub implements IStub {
        private boolean mBound;
        private ServiceConnection mConnection;
        private Context mContext;
        private Class mDownloaderServiceClass;
        private IDownloaderClient mItf;
        final Messenger mMessenger;
        private Messenger mServiceMessenger;

        public Stub(IDownloaderClient iDownloaderClient0, Class class0) {
        }

        static Context access$000(Stub downloaderClientMarshaller$Stub0) {
        }

        static IDownloaderClient access$100(Stub downloaderClientMarshaller$Stub0) {
        }

        static Messenger access$200(Stub downloaderClientMarshaller$Stub0) {
        }

        static Messenger access$202(Stub downloaderClientMarshaller$Stub0, Messenger messenger0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public void connect(Context context0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public void disconnect(Context context0) {
            if(this.mBound) {
                context0.unbindService(this.mConnection);
                this.mBound = false;
            }
            this.mContext = null;
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public Messenger getMessenger() {
        }

        class com.google.android.vending.expansion.downloader.DownloaderClientMarshaller.Stub.1 extends Handler {
            com.google.android.vending.expansion.downloader.DownloaderClientMarshaller.Stub.1() {
                Stub.this = downloaderClientMarshaller$Stub0;
                super();
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }


        class com.google.android.vending.expansion.downloader.DownloaderClientMarshaller.Stub.2 implements ServiceConnection {
            com.google.android.vending.expansion.downloader.DownloaderClientMarshaller.Stub.2(Stub downloaderClientMarshaller$Stub0) {
            }

            @Override  // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
            }

            @Override  // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName0) {
            }
        }

    }

    public static final int DOWNLOAD_REQUIRED;
    public static final int LVL_CHECK_REQUIRED;
    public static final int MSG_ONDOWNLOADPROGRESS;
    public static final int MSG_ONDOWNLOADSTATE_CHANGED;
    public static final int MSG_ONSERVICECONNECTED;
    public static final int NO_DOWNLOAD_REQUIRED;
    public static final String PARAM_MESSENGER;
    public static final String PARAM_NEW_STATE;
    public static final String PARAM_PROGRESS;

    public static IDownloaderClient CreateProxy(Messenger messenger0) {
    }

    public static IStub CreateStub(IDownloaderClient iDownloaderClient0, Class class0) {
    }

    public static int startDownloadServiceIfRequired(Context context0, PendingIntent pendingIntent0, Class class0) throws PackageManager.NameNotFoundException {
    }

    public static int startDownloadServiceIfRequired(Context context0, Intent intent0, Class class0) throws PackageManager.NameNotFoundException {
    }
}

