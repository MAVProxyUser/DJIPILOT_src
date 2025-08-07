package com.amazonaws.mobileconnectors.s3.transferutility;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import com.amazonaws.logging.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class TransferService extends Service {
    private static final int ANDROID_OREO;
    public static final String INTENT_KEY_NOTIFICATION;
    public static final String INTENT_KEY_NOTIFICATION_ID;
    public static final String INTENT_KEY_REMOVE_NOTIFICATION;
    private static final Log LOGGER;
    boolean isReceiverNotRegistered;
    private int ongoingNotificationId;
    private boolean removeNotification;
    static TransferNetworkLossHandler transferNetworkLossHandler;

    static {
    }

    @Override  // android.app.Service
    protected void dump(FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        throw new UnsupportedOperationException("Can\'t bind to TransferService");
    }

    @Override  // android.app.Service
    public void onCreate() {
        super.onCreate();
        TransferService.LOGGER.info("Starting Transfer Service to listen for network connectivity changes.");
        TransferService.transferNetworkLossHandler = TransferNetworkLossHandler.getInstance(this.getApplicationContext());
        __monitor_enter(this);
        if(this.isReceiverNotRegistered) {
            try {
                try {
                    TransferService.LOGGER.info("Registering the network receiver");
                    this.registerReceiver(TransferService.transferNetworkLossHandler, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.isReceiverNotRegistered = false;
                    goto label_14;
                }
                catch(IllegalArgumentException unused_ex) {
                }
                catch(IllegalStateException unused_ex) {
                    TransferService.LOGGER.warn("Ignoring the leak in registering the receiver.");
                    __monitor_exit(this);
                    return;
                }
                TransferService.LOGGER.warn("Ignoring the exception trying to register the receiver for connectivity change.");
            label_14:
                __monitor_exit(this);
                return;
            label_17:
                __monitor_exit(this);
                throw throwable0;
            }
            catch(Throwable throwable0) {
                goto label_17;
            }
        }
        goto label_14;
    }

    @Override  // android.app.Service
    public void onDestroy() {
    }

    @Override  // android.app.Service
    public int onStartCommand(Intent intent0, int v, int v1) {
    }
}

