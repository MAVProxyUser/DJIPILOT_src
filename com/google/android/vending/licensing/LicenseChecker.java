package com.google.android.vending.licensing;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Queue;
import java.util.Set;

public class LicenseChecker implements ServiceConnection {
    class ResultListener extends Stub {
        private static final int ERROR_CONTACTING_SERVER;
        private static final int ERROR_INVALID_PACKAGE_NAME;
        private static final int ERROR_NON_MATCHING_UID;
        private Runnable mOnTimeout;
        private final LicenseValidator mValidator;

        public ResultListener(LicenseValidator licenseValidator0) {
            this.mValidator = licenseValidator0;
            this.mOnTimeout = new Runnable(licenseChecker0) {
                final LicenseChecker val$this$0;

                @Override
                public void run() {
                }
            };
            this.startTimeout();
        }

        static LicenseValidator access$000(ResultListener licenseChecker$ResultListener0) {
        }

        static void access$400(ResultListener licenseChecker$ResultListener0) {
        }

        private void clearTimeout() {
        }

        private void startTimeout() {
        }

        @Override  // com.google.android.vending.licensing.ILicenseResultListener
        public void verifyLicense(int v, String s, String s1) {

            class com.google.android.vending.licensing.LicenseChecker.ResultListener.2 implements Runnable {
                final int val$responseCode;
                final String val$signature;
                final String val$signedData;

                com.google.android.vending.licensing.LicenseChecker.ResultListener.2(ResultListener licenseChecker$ResultListener0, int v, String s, String s1) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    private static final boolean DEBUG_LICENSE_ERROR;
    private static final String KEY_FACTORY_ALGORITHM;
    private static final SecureRandom RANDOM;
    private static final String TAG;
    private static final int TIMEOUT_MS;
    private final Set mChecksInProgress;
    private final Context mContext;
    private Handler mHandler;
    private final String mPackageName;
    private final Queue mPendingChecks;
    private final Policy mPolicy;
    private PublicKey mPublicKey;
    private ILicensingService mService;
    private final String mVersionCode;

    static {
    }

    public LicenseChecker(Context context0, Policy policy0, String s) {
    }

    static void access$100(LicenseChecker licenseChecker0, LicenseValidator licenseValidator0) {
        licenseChecker0.handleServiceConnectionError(licenseValidator0);
    }

    static void access$200(LicenseChecker licenseChecker0, LicenseValidator licenseValidator0) {
    }

    static Set access$300(LicenseChecker licenseChecker0) {
    }

    static PublicKey access$500(LicenseChecker licenseChecker0) {
    }

    static Handler access$600(LicenseChecker licenseChecker0) {
    }

    public void checkAccess(LicenseCheckerCallback licenseCheckerCallback0) {
    }

    private void cleanupService() {
    }

    private void finishCheck(LicenseValidator licenseValidator0) {
    }

    private int generateNonce() {
        return LicenseChecker.RANDOM.nextInt();
    }

    private static PublicKey generatePublicKey(String s) {
    }

    private static String getVersionCode(Context context0, String s) {
    }

    private void handleServiceConnectionError(LicenseValidator licenseValidator0) {
        synchronized(this) {
            this.mPolicy.processServerResponse(291, null);
            if(this.mPolicy.allowAccess()) {
                licenseValidator0.getCallback().allow(291);
            }
            else {
                licenseValidator0.getCallback().dontAllow(291);
            }
        }
    }

    public void onDestroy() {
    }

    @Override  // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        synchronized(this) {
            this.mService = com.google.android.vending.licensing.ILicensingService.Stub.asInterface(iBinder0);
            this.runChecks();
        }
    }

    @Override  // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName0) {
    }

    private void runChecks() {
    }
}

