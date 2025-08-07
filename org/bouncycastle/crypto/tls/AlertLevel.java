package org.bouncycastle.crypto.tls;

public class AlertLevel {
    public static final short fatal;
    public static final short warning;

    public static String getName(short v) {
        switch(v) {
            case 1: {
                return "warning";
            }
            case 2: {
                return "fatal";
            }
            default: {
                return "UNKNOWN";
            }
        }
    }

    public static String getText(short v) {
    }
}

