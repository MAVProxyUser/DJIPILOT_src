package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

public class TransferNetworkLossHandler extends BroadcastReceiver {
    private static final Log LOGGER;
    final ConnectivityManager connManager;
    private TransferDBUtil dbUtil;
    private static TransferNetworkLossHandler transferNetworkLossHandler;
    TransferStatusUpdater updater;

    static {
        TransferNetworkLossHandler.LOGGER = LogFactory.getLog(TransferNetworkLossHandler.class);
    }

    private TransferNetworkLossHandler(Context context0) {
    }

    static void access$000(TransferNetworkLossHandler transferNetworkLossHandler0) {
        transferNetworkLossHandler0.resumeAllTransfersOnNetworkAvailability();
    }

    static void access$100(TransferNetworkLossHandler transferNetworkLossHandler0) {
    }

    public static TransferNetworkLossHandler getInstance() throws TransferUtilityException {
    }

    public static TransferNetworkLossHandler getInstance(Context context0) {
    }

    boolean isNetworkConnected() {
        NetworkInfo networkInfo0 = this.connManager.getActiveNetworkInfo();
        return networkInfo0 != null && (networkInfo0.isConnected());
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {

        class com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler.1 implements Runnable {
            com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkLossHandler.1(TransferNetworkLossHandler transferNetworkLossHandler0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void pauseAllTransfersDueToNetworkInterruption() {
    }

    private void resumeAllTransfersOnNetworkAvailability() {
    }
}

