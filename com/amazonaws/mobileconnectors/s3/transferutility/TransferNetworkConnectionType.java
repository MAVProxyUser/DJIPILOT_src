package com.amazonaws.mobileconnectors.s3.transferutility;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import java.util.Map;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public abstract class TransferNetworkConnectionType extends Enum {
    private static final TransferNetworkConnectionType[] $VALUES;
    public static final enum TransferNetworkConnectionType ANY;
    private static final Log LOGGER;
    private static final Map MAP;
    public static final enum TransferNetworkConnectionType MOBILE;
    public static final enum TransferNetworkConnectionType WIFI;

    static {
    }

    private TransferNetworkConnectionType(String s, int v) {
    }

    TransferNetworkConnectionType(String s, int v, com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.1 transferNetworkConnectionType$10) {
    }

    public static TransferNetworkConnectionType getConnectionType(String s) {
    }

    boolean isConnected(ConnectivityManager connectivityManager0) {
    }

    public static TransferNetworkConnectionType valueOf(String s) {
    }

    public static TransferNetworkConnectionType[] values() {
    }

    protected abstract boolean verify(NetworkInfo arg1);

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.1 extends TransferNetworkConnectionType {
        com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.1(String s, int v) {
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.2 extends TransferNetworkConnectionType {
        com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.2(String s, int v) {
            super(s, v, null);
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo0) {
        }
    }


    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    final class com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.3 extends TransferNetworkConnectionType {
        com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.3(String s, int v) {
        }

        @Override  // com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo0) {
            return networkInfo0 != null && (networkInfo0.isConnected()) && networkInfo0.getType() == 0;
        }
    }

}

