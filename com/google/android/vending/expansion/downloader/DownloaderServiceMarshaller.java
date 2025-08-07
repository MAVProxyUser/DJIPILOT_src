package com.google.android.vending.expansion.downloader;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;

public class DownloaderServiceMarshaller {
    static class Proxy implements IDownloaderService {
        private Messenger mMsg;

        public Proxy(Messenger messenger0) {
            this.mMsg = messenger0;
        }

        @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
        public void onClientUpdated(Messenger messenger0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
        public void requestAbortDownload() {
            this.send(1, new Bundle());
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

        private void send(int v, Bundle bundle0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IDownloaderService
        public void setDownloadFlags(int v) {
        }
    }

    static class Stub implements IStub {
        private IDownloaderService mItf;
        final Messenger mMessenger;

        public Stub(IDownloaderService iDownloaderService0) {
            this.mItf = null;
            this.mMessenger = new Messenger(new Handler() {
                @Override  // android.os.Handler
                public void handleMessage(Message message0) {
                }
            });
            this.mItf = iDownloaderService0;
        }

        static IDownloaderService access$000(Stub downloaderServiceMarshaller$Stub0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public void connect(Context context0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public void disconnect(Context context0) {
        }

        @Override  // com.google.android.vending.expansion.downloader.IStub
        public Messenger getMessenger() {
        }
    }

    public static final int MSG_REQUEST_ABORT_DOWNLOAD;
    public static final int MSG_REQUEST_CLIENT_UPDATE;
    public static final int MSG_REQUEST_CONTINUE_DOWNLOAD;
    public static final int MSG_REQUEST_DOWNLOAD_STATE;
    public static final int MSG_REQUEST_PAUSE_DOWNLOAD;
    public static final int MSG_SET_DOWNLOAD_FLAGS;
    public static final String PARAMS_FLAGS;
    public static final String PARAM_MESSENGER;

    public static IDownloaderService CreateProxy(Messenger messenger0) {
        return new Proxy(messenger0);
    }

    public static IStub CreateStub(IDownloaderService iDownloaderService0) {
        return new Stub(iDownloaderService0);
    }
}

